package org.worldlab.installer;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageInstaller;
import android.content.pm.PackageManager;
import android.os.Build;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Locale;

public final class WorldLabUpdateService {
    static final String PREFS = "worldlab_installer";
    static final String QUEUE_KEY = "wlu001_install_queue";
    static final String INDEX_KEY = "wlu001_install_index";
    static final String FAILED_KEY = "wlu001_install_failed";
    private static final int MAX_MANIFEST_BYTES = 64 * 1024;
    private static final long MAX_APK_BYTES = 250L * 1024L * 1024L;

    private WorldLabUpdateService() { }

    public static WorldLabUpdateManifest checkForUpdate(Context context) throws Exception {
        JSONObject release = new JSONObject(readUrl(WorldLabUpdateConfig.RELEASE_API, MAX_MANIFEST_BYTES, true));
        JSONArray assets = release.getJSONArray("assets");
        String manifestUrl = null;
        for (int i = 0; i < assets.length(); i++) {
            JSONObject asset = assets.getJSONObject(i);
            if (WorldLabUpdateConfig.MANIFEST_ASSET.equals(asset.optString("name"))) {
                manifestUrl = asset.getString("browser_download_url");
                break;
            }
        }
        if (manifestUrl == null) throw new java.io.IOException("Latest World Lab release has no combined signed update manifest.");
        validateManifestUrl(manifestUrl);
        WorldLabUpdateManifest manifest = WorldLabUpdateManifest.parseAndVerify(
                readUrl(manifestUrl, MAX_MANIFEST_BYTES, false), getInstalledWorldLabPublicKey(context));
        boolean newer = false;
        for (WorldLabUpdateManifest.Artifact artifact : manifest.artifacts) {
            long installed = getInstalledVersionCode(context, artifact.packageName);
            if (WorldLabArtifactVerifier.shouldInstall(installed,
                    getInstalledVersionName(context, artifact.packageName), artifact)) newer = true;
        }
        return newer ? manifest : null;
    }

    public static synchronized String downloadVerifyAndInstall(Context context, WorldLabUpdateManifest manifest)
            throws Exception {
        if (manifest == null || manifest.artifacts.size() != 2)
            throw new SecurityException("A verified WLS + WLI combined update manifest is required.");
        android.content.SharedPreferences existing = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
        String pendingQueue = existing.getString(QUEUE_KEY, null);
        if (pendingQueue != null) {
            JSONArray recovery = new JSONArray(pendingQueue);
            int recoveryIndex = existing.getInt(INDEX_KEY, 0);
            if (recoveryIndex < 0 || recoveryIndex > recovery.length())
                throw new SecurityException("Saved WLU-001 recovery position is invalid.");

            // Reconcile the durable queue against PackageManager before retrying. This
            // covers process death after Android installed an APK but before our receiver
            // advanced the queue.
            if (recoveryIndex < recovery.length()) {
                JSONObject current = recovery.getJSONObject(recoveryIndex);
                String packageName = current.getString("packageName");
                long expectedCode = current.getLong("versionCode");
                String expectedName = current.getString("versionName");
                if (getInstalledVersionCode(context, packageName) == expectedCode
                        && expectedName.equals(getInstalledVersionName(context, packageName))) {
                    recoveryIndex++;
                    if (!existing.edit().putInt(INDEX_KEY, recoveryIndex).commit())
                        throw new java.io.IOException("Could not save the recovered WLU-001 install position.");
                }
            }

            if (recoveryIndex >= recovery.length()) {
                clearQueue(context, recovery);
                String complete = "All required WLU-001 components are installed and their versions have been verified.";
                existing.edit().putString("status", complete).commit();
                return complete;
            }

            // A prior commit can leave a persisted queue even when Android never showed
            // its confirmation UI. This action is reached only after the user explicitly
            // taps Install in the installer. Abandon any orphaned session owned by this
            // installer for the current package, then submit the same already-verified
            // staged APK in a fresh PackageInstaller session so Android issues a new prompt.
            JSONObject current = recovery.getJSONObject(recoveryIndex);
            String packageName = current.getString("packageName");
            PackageInstaller installer = context.getPackageManager().getPackageInstaller();
            for (PackageInstaller.SessionInfo session : installer.getMySessions()) {
                if (packageName.equals(session.getAppPackageName())) {
                    installer.abandonSession(session.getSessionId());
                }
            }
            if (!existing.edit().putInt(INDEX_KEY, recoveryIndex).remove(FAILED_KEY).commit())
                throw new java.io.IOException("Could not save WLU-001 recovery state.");
            commitNextStaged(context);
            return "Recovered the verified combined update. Android has been asked to show a fresh installation confirmation.";
        }
        File staging = new File(context.getFilesDir(), "wlu001-staging");
        // No durable queue exists at this point, so leftovers can only be incomplete
        // downloads from an earlier interrupted preparation attempt.
        if (staging.exists()) deleteTree(staging);
        if (!staging.mkdirs()) throw new java.io.IOException("Could not create secure update staging directory.");
        JSONArray queue = new JSONArray();
        // WLI first, then WLS. The upgraded installer can safely retry WLS if its later install fails.
        for (String packageName : new String[]{WorldLabUpdateConfig.INSTALLER_PACKAGE, WorldLabUpdateConfig.GAME_PACKAGE}) {
            WorldLabUpdateManifest.Artifact artifact = manifest.find(packageName);
            if (artifact == null) throw new SecurityException("Combined manifest is missing a required package.");
            File apk = new File(staging, packageName.replace('.', '_') + "-" + artifact.versionCode + ".apk");
            downloadToFile(artifact.apkUrl, apk);
            if (apk.length() <= 0L || apk.length() > MAX_APK_BYTES)
                throw new SecurityException("Downloaded APK size is invalid for " + packageName + ".");
            WorldLabArtifactVerifier.verifyChecksum(sha256(apk), artifact);
            verifyPackageAndSigner(context, apk, artifact);
            long installed = getInstalledVersionCode(context, packageName);
            if (WorldLabArtifactVerifier.shouldInstall(installed,
                    getInstalledVersionName(context, packageName), artifact)) {
                JSONObject entry = new JSONObject();
                entry.put("packageName", packageName);
                entry.put("versionCode", artifact.versionCode);
                entry.put("versionName", artifact.versionName);
                entry.put("path", apk.getAbsolutePath());
                queue.put(entry);
            } else {
                // The artifact is still fully downloaded and cryptographically verified.
                // It simply does not need reinstalling on this device.
                //noinspection ResultOfMethodCallIgnored
                apk.delete();
            }
        }
        if (queue.length() == 0) return "Both WLS and WLI are already at the versions in this signed release.";
        boolean persisted = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).edit()
                .putString(QUEUE_KEY, queue.toString()).putInt(INDEX_KEY, 0).commit();
        if (!persisted) throw new java.io.IOException("Could not durably save the verified WLU-001 install queue.");
        commitNextStaged(context);
        return "Both APKs passed package, version, checksum and World Lab signer verification. Android will request confirmation for each app update.";
    }

    /** Called by the install-status receiver after each package has been confirmed by Android. */
    static synchronized void commitNextStaged(Context context) throws Exception {
        android.content.SharedPreferences prefs = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
        String raw = prefs.getString(QUEUE_KEY, null);
        if (raw == null) return;
        JSONArray queue = new JSONArray(raw);
        int index = prefs.getInt(INDEX_KEY, 0);
        if (index >= queue.length()) {
            clearQueue(context, queue);
            prefs.edit().putString("status", "All required WLU-001 components are installed and their versions have been verified.").apply();
            return;
        }
        JSONObject item = queue.getJSONObject(index);
        String packageName = item.getString("packageName");
        File apk = new File(item.getString("path"));
        if (!apk.isFile() || apk.length() == 0L) throw new java.io.IOException("A verified staged APK is no longer available.");
        PackageInstaller installer = context.getPackageManager().getPackageInstaller();
        PackageInstaller.SessionParams params = new PackageInstaller.SessionParams(PackageInstaller.SessionParams.MODE_FULL_INSTALL);
        params.setAppPackageName(packageName);
        int sessionId = installer.createSession(params);
        try (PackageInstaller.Session session = installer.openSession(sessionId)) {
            // PackageInstaller requires every session write stream to be closed before commit().
            // Keep the session open, but finish and close both file streams first.
            try (InputStream input = new FileInputStream(apk);
                 java.io.OutputStream output = session.openWrite("world-lab-update.apk", 0L, apk.length())) {
                byte[] buffer = new byte[64 * 1024];
                int count;
                while ((count = input.read(buffer)) != -1) output.write(buffer, 0, count);
                session.fsync(output);
            }
            Intent callback = new Intent(context, InstallStatusReceiver.class);
            callback.putExtra("package_name", packageName);
            callback.putExtra("expected_version_code", item.getLong("versionCode"));
            callback.putExtra("expected_version_name", item.getString("versionName"));
            callback.putExtra("queue_index", index);
            int flags = PendingIntent.FLAG_UPDATE_CURRENT;
            if (Build.VERSION.SDK_INT >= 31) flags |= PendingIntent.FLAG_MUTABLE;
            PendingIntent pending = PendingIntent.getBroadcast(context, sessionId, callback, flags);
            session.commit(pending.getIntentSender());
        } catch (Exception error) {
            installer.abandonSession(sessionId);
            throw error;
        }
    }

    static void onArtifactInstalled(Context context, String packageName, long expectedVersion,
            String expectedName, int expectedIndex) throws Exception {
        android.content.SharedPreferences prefs = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
        String raw = prefs.getString(QUEUE_KEY, null);
        if (raw == null) throw new SecurityException("Install callback has no active WLU-001 queue.");
        JSONArray queue = new JSONArray(raw);
        int index = prefs.getInt(INDEX_KEY, 0);
        if (expectedIndex != index || index < 0 || index >= queue.length())
            throw new SecurityException("Stale or out-of-order WLU-001 install callback was rejected.");
        JSONObject expected = queue.getJSONObject(index);
        if (!packageName.equals(expected.getString("packageName"))
                || expectedVersion != expected.getLong("versionCode")
                || !expectedName.equals(expected.getString("versionName")))
            throw new SecurityException("Install callback does not match the current verified queue entry.");
        long installed = getInstalledVersionCode(context, packageName);
        PackageInfo info = context.getPackageManager().getPackageInfo(packageName, 0);
        if (installed != expectedVersion || !expectedName.equals(info.versionName))
            throw new SecurityException("Android reported success, but installed version verification failed for " + packageName + ".");
        if (!prefs.edit().putInt(INDEX_KEY, index + 1).remove(FAILED_KEY).commit())
            throw new java.io.IOException("Could not durably advance the WLU-001 install queue.");
        commitNextStaged(context);
    }

    static void failQueue(Context context, String message) {
        // Preserve the durable queue and verified staged APKs after a failed component.
        // A later check can rebuild the queue from installed package versions without
        // losing evidence or deleting files that may still be referenced by recovery.
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).edit()
                .putString("status", message).putBoolean(FAILED_KEY, true).commit();
    }

    private static void clearQueue(Context context, JSONArray queue) {
        for (int i = 0; i < queue.length(); i++) {
            File file = new File(queue.optJSONObject(i).optString("path"));
            //noinspection ResultOfMethodCallIgnored
            file.delete();
        }
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).edit().remove(QUEUE_KEY).remove(INDEX_KEY).remove(FAILED_KEY).apply();
    }

    private static void deleteTree(File file) {
        if (file.isDirectory()) {
            File[] children = file.listFiles();
            if (children != null) for (File child : children) deleteTree(child);
        }
        //noinspection ResultOfMethodCallIgnored
        file.delete();
    }

    private static java.security.PublicKey getInstalledWorldLabPublicKey(Context context) throws Exception {
        PackageManager manager = context.getPackageManager();
        int flags = Build.VERSION.SDK_INT >= 28 ? PackageManager.GET_SIGNING_CERTIFICATES : PackageManager.GET_SIGNATURES;
        PackageInfo installed;
        try {
            // Prefer the installed simulation's release certificate, which also authenticates
            // the original installer bootstrap on devices where the installer APK was sideloaded.
            installed = manager.getPackageInfo(WorldLabUpdateConfig.GAME_PACKAGE, flags);
        } catch (PackageManager.NameNotFoundException noGameInstalled) {
            installed = manager.getPackageInfo(context.getPackageName(), flags);
        }
        byte[][] signers = signerBytes(installed);
        WorldLabSignerVerifier.verify(signers, WorldLabUpdateConfig.APK_SIGNER_SHA256);
        if (signers.length != 1) throw new SecurityException("Installed World Lab app must have exactly one signing certificate.");
        java.security.cert.Certificate certificate = java.security.cert.CertificateFactory.getInstance("X.509")
                .generateCertificate(new java.io.ByteArrayInputStream(signers[0]));
        return certificate.getPublicKey();
    }

    private static long getInstalledVersionCode(Context context, String packageName) throws Exception {
        try {
            PackageInfo info = context.getPackageManager().getPackageInfo(packageName, 0);
            return Build.VERSION.SDK_INT >= 28 ? info.getLongVersionCode() : info.versionCode;
        } catch (PackageManager.NameNotFoundException notInstalled) { return 0L; }
    }

    private static String getInstalledVersionName(Context context, String packageName) throws Exception {
        try {
            return context.getPackageManager().getPackageInfo(packageName, 0).versionName;
        } catch (PackageManager.NameNotFoundException notInstalled) {
            return null;
        }
    }

    private static void verifyPackageAndSigner(Context context, File apk, WorldLabUpdateManifest.Artifact artifact)
            throws Exception {
        PackageManager manager = context.getPackageManager();
        int flags = Build.VERSION.SDK_INT >= 28 ? PackageManager.GET_SIGNING_CERTIFICATES : PackageManager.GET_SIGNATURES;
        PackageInfo candidate = manager.getPackageArchiveInfo(apk.getAbsolutePath(), flags);
        if (candidate == null) throw new SecurityException("Downloaded APK metadata could not be read.");
        long version = Build.VERSION.SDK_INT >= 28 ? candidate.getLongVersionCode() : candidate.versionCode;
        WorldLabArtifactVerifier.verifyMetadata(candidate.packageName, version, candidate.versionName, artifact);
        byte[][] candidateSigners = signerBytes(candidate);
        WorldLabArtifactVerifier.verifySigner(candidateSigners, artifact);
        try {
            PackageInfo installed = manager.getPackageInfo(artifact.packageName, flags);
            byte[][] installedSigners = signerBytes(installed);
            WorldLabSignerVerifier.verify(installedSigners, artifact.signerSha256);
            if (!sameSigners(candidateSigners, installedSigners))
                throw new SecurityException("APK signer differs from installed " + artifact.packageName + "; app was not touched.");
        } catch (PackageManager.NameNotFoundException firstInstall) {
            // A first install is authenticated by the pinned signer, signed manifest and exact APK digest.
        }
    }

    private static byte[][] signerBytes(PackageInfo info) throws Exception {
        android.content.pm.Signature[] signatures = Build.VERSION.SDK_INT >= 28 && info.signingInfo != null
                ? info.signingInfo.getApkContentsSigners() : info.signatures;
        if (signatures == null || signatures.length == 0) throw new SecurityException("APK signer is missing.");
        byte[][] values = new byte[signatures.length][];
        for (int i = 0; i < signatures.length; i++) values[i] = signatures[i].toByteArray();
        Arrays.sort(values, (a, b) -> {
            int length = Math.min(a.length, b.length);
            for (int i = 0; i < length; i++) { int d = (a[i] & 255) - (b[i] & 255); if (d != 0) return d; }
            return a.length - b.length;
        });
        return values;
    }

    private static boolean sameSigners(byte[][] a, byte[][] b) {
        if (a.length != b.length) return false;
        for (int i = 0; i < a.length; i++) if (!Arrays.equals(a[i], b[i])) return false;
        return true;
    }

    private static boolean constantTimeEquals(String a, String b) {
        return MessageDigest.isEqual(a.getBytes(java.nio.charset.StandardCharsets.US_ASCII),
                b.getBytes(java.nio.charset.StandardCharsets.US_ASCII));
    }

    private static String sha256(File file) throws Exception {
        MessageDigest digest = MessageDigest.getInstance("SHA-256");
        try (InputStream input = new FileInputStream(file)) {
            byte[] buffer = new byte[64 * 1024]; int count;
            while ((count = input.read(buffer)) != -1) digest.update(buffer, 0, count);
        }
        StringBuilder result = new StringBuilder(64);
        for (byte value : digest.digest()) result.append(String.format(Locale.US, "%02x", value & 255));
        return result.toString();
    }

    private static void downloadToFile(String address, File destination) throws Exception {
        URL current = new URL(address);
        for (int redirect = 0; redirect <= 5; redirect++) {
            if (!isTrustedAssetHost(current.toURI())) throw new SecurityException("APK download endpoint is not trusted.");
            HttpURLConnection connection = (HttpURLConnection) current.openConnection();
            connection.setConnectTimeout(15000); connection.setReadTimeout(30000);
            connection.setInstanceFollowRedirects(false); connection.setRequestMethod("GET");
            try {
                int status = connection.getResponseCode();
                if (status == 301 || status == 302 || status == 303 || status == 307 || status == 308) {
                    String location = connection.getHeaderField("Location");
                    if (location == null || redirect == 5) throw new java.io.IOException("APK redirect is invalid.");
                    current = new URL(current, location); continue;
                }
                if (status < 200 || status >= 300) throw new java.io.IOException("APK download failed with HTTP " + status + ".");
                try (InputStream input = connection.getInputStream(); FileOutputStream output = new FileOutputStream(destination)) {
                    byte[] buffer = new byte[64 * 1024]; int count; long total = 0L;
                    while ((count = input.read(buffer)) != -1) {
                        total += count; if (total > MAX_APK_BYTES) throw new SecurityException("APK exceeds permitted size.");
                        output.write(buffer, 0, count);
                    }
                    output.getFD().sync();
                }
                return;
            } finally { connection.disconnect(); }
        }
        throw new java.io.IOException("APK redirect limit exceeded.");
    }

    private static String readUrl(String address, int maximumBytes, boolean apiRequest) throws Exception {
        URL current = new URL(address);
        for (int redirect = 0; redirect <= 5; redirect++) {
            URI uri = current.toURI();
            boolean trusted = apiRequest
                    ? "https".equalsIgnoreCase(uri.getScheme()) && "api.github.com".equalsIgnoreCase(uri.getHost())
                    : isTrustedAssetHost(uri);
            if (!trusted) throw new SecurityException("Update metadata endpoint is not trusted.");
            HttpURLConnection connection = (HttpURLConnection) current.openConnection();
            connection.setConnectTimeout(10000); connection.setReadTimeout(15000);
            connection.setInstanceFollowRedirects(false);
            connection.setRequestProperty("User-Agent", "World-Lab-Android-Installer");
            connection.setRequestProperty("Accept", apiRequest ? "application/vnd.github+json" : "application/json");
            try {
                int status = connection.getResponseCode();
                if (status == 301 || status == 302 || status == 303 || status == 307 || status == 308) {
                    String location = connection.getHeaderField("Location");
                    if (location == null || redirect == 5) throw new java.io.IOException("Update metadata redirect is invalid.");
                    current = new URL(current, location); continue;
                }
                if (status < 200 || status >= 300) throw new java.io.IOException("Update metadata failed with HTTP " + status + ".");
                try (InputStream input = connection.getInputStream(); ByteArrayOutputStream output = new ByteArrayOutputStream()) {
                    byte[] buffer = new byte[8192]; int count; int total = 0;
                    while ((count = input.read(buffer)) != -1) {
                        total += count; if (total > maximumBytes) throw new java.io.IOException("Update metadata is too large.");
                        output.write(buffer, 0, count);
                    }
                    return output.toString(java.nio.charset.StandardCharsets.UTF_8.name());
                }
            } finally { connection.disconnect(); }
        }
        throw new java.io.IOException("Update metadata redirect limit exceeded.");
    }

    private static boolean isTrustedAssetHost(URI uri) {
        String scheme = uri.getScheme(), host = uri.getHost(); int port = uri.getPort();
        if (!"https".equalsIgnoreCase(scheme) || host == null || uri.getUserInfo() != null
                || (port != -1 && port != 443) || uri.getFragment() != null) return false;
        if ("github.com".equalsIgnoreCase(host)) return uri.getQuery() == null;
        return "release-assets.githubusercontent.com".equalsIgnoreCase(host)
                || "objects.githubusercontent.com".equalsIgnoreCase(host);
    }

    private static void validateManifestUrl(String address) throws Exception {
        URI uri = new URI(address); String path = uri.getRawPath();
        if (!"https".equalsIgnoreCase(uri.getScheme()) || !"github.com".equalsIgnoreCase(uri.getHost())
                || uri.getUserInfo() != null || uri.getQuery() != null || uri.getFragment() != null
                || (uri.getPort() != -1 && uri.getPort() != 443) || path == null
                || !path.matches("/PeareMichael/Pocket-Dude/releases/download/[A-Za-z0-9][A-Za-z0-9._-]*/world-lab-update\\.json"))
            throw new SecurityException("Update manifest is not an official World Lab release asset.");
    }
}
