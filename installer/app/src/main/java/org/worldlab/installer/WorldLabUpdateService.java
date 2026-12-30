package org.worldlab.installer;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageInstaller;
import android.content.pm.PackageManager;
import android.net.Uri;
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
    private static final int MAX_MANIFEST_BYTES = 64 * 1024;
    private static final int MAX_RELEASES_BYTES = 256 * 1024;
    private static final long MAX_APK_BYTES = 250L * 1024L * 1024L;

    private WorldLabUpdateService() { }

    public static WorldLabUpdateManifest checkForUpdate(Context context) throws Exception {
        // Installer-only releases must not hide the latest game update. Search published
        // releases newest-first and select the first one that actually carries a signed manifest.
        JSONArray releases = new JSONArray(readUrl(
                WorldLabUpdateConfig.RELEASE_API, MAX_RELEASES_BYTES, true));
        String manifestUrl = null;
        for (int releaseIndex = 0; releaseIndex < releases.length() && manifestUrl == null; releaseIndex++) {
            JSONObject release = releases.getJSONObject(releaseIndex);
            if (release.optBoolean("draft", false) || release.optBoolean("prerelease", false)) continue;
            JSONArray assets = release.optJSONArray("assets");
            if (assets == null) continue;
            for (int assetIndex = 0; assetIndex < assets.length(); assetIndex++) {
                JSONObject asset = assets.getJSONObject(assetIndex);
                if (WorldLabUpdateConfig.MANIFEST_ASSET.equals(asset.optString("name"))) {
                    manifestUrl = asset.getString("browser_download_url");
                    break;
                }
            }
        }
        if (manifestUrl == null) throw new java.io.IOException("No published World Lab release contains a signed update manifest.");
        validateManifestUrl(manifestUrl);
        java.security.PublicKey installedSigner = getInstalledWorldLabPublicKey(context);
        WorldLabUpdateManifest manifest = WorldLabUpdateManifest.parseAndVerify(
                readUrl(manifestUrl, MAX_MANIFEST_BYTES, false), installedSigner);
        long installedVersion = getInstalledVersionCode(context);
        if (manifest.versionCode <= installedVersion) return null;
        return manifest;
    }

    public static String downloadVerifyAndInstall(Context context, WorldLabUpdateManifest manifest)
            throws Exception {
        if (manifest == null || !WorldLabUpdateConfig.GAME_PACKAGE.equals(manifest.packageName)) {
            throw new SecurityException("A verified World Lab update manifest is required.");
        }
        File apk = new File(context.getCacheDir(), "world-lab-update-" + manifest.versionCode + ".apk");
        try {
            downloadToFile(manifest.apkUrl, apk);
            if (apk.length() <= 0L || apk.length() > MAX_APK_BYTES) {
                throw new SecurityException("Downloaded APK size is invalid.");
            }
            String actualDigest = sha256(apk);
            if (!MessageDigest.isEqual(manifest.sha256.getBytes(java.nio.charset.StandardCharsets.US_ASCII),
                    actualDigest.getBytes(java.nio.charset.StandardCharsets.US_ASCII))) {
                throw new SecurityException("Downloaded APK digest does not match the signed manifest.");
            }
            verifyPackageAndSigner(context, apk, manifest);

            PackageInstaller installer = context.getPackageManager().getPackageInstaller();
            PackageInstaller.SessionParams params = new PackageInstaller.SessionParams(
                    PackageInstaller.SessionParams.MODE_FULL_INSTALL);
            params.setAppPackageName(WorldLabUpdateConfig.GAME_PACKAGE);
            int sessionId = installer.createSession(params);
            try (PackageInstaller.Session session = installer.openSession(sessionId);
                 InputStream input = new FileInputStream(apk);
                 java.io.OutputStream output = session.openWrite("world-lab.apk", 0L, apk.length())) {
                byte[] buffer = new byte[64 * 1024];
                int count;
                while ((count = input.read(buffer)) != -1) output.write(buffer, 0, count);
                session.fsync(output);
                Intent callback = new Intent(context, InstallStatusReceiver.class);
                callback.putExtra("expected_version_code", manifest.versionCode);
                callback.putExtra("expected_version_name", manifest.versionName);
                int flags = PendingIntent.FLAG_UPDATE_CURRENT;
                if (Build.VERSION.SDK_INT >= 31) flags |= PendingIntent.FLAG_MUTABLE;
                PendingIntent pending = PendingIntent.getBroadcast(context, sessionId, callback, flags);
                session.commit(pending.getIntentSender());
            }
            return "APK verified. Android is waiting for your installation confirmation.";
        } finally {
            //noinspection ResultOfMethodCallIgnored
            apk.delete();
        }
    }

    private static java.security.PublicKey getInstalledWorldLabPublicKey(Context context) throws Exception {
        PackageManager manager = context.getPackageManager();
        int flags = Build.VERSION.SDK_INT >= 28
                ? PackageManager.GET_SIGNING_CERTIFICATES : PackageManager.GET_SIGNATURES;
        PackageInfo worldLab;
        try {
            // Prefer the installed app's certificate so update verification is tied to the
            // currently installed World Lab identity.
            worldLab = manager.getPackageInfo(WorldLabUpdateConfig.GAME_PACKAGE, flags);
        } catch (PackageManager.NameNotFoundException notInstalled) {
            // First-install path: the installer already bundles the official game APK.
            // Extract its certificate instead of asking PackageManager for a package that
            // does not exist yet.
            File bundledApk = new File(context.getCacheDir(), "world-lab-generation-two.apk");
            try (InputStream input = context.getAssets().open("world-lab-generation-two.apk");
                 FileOutputStream output = new FileOutputStream(bundledApk)) {
                byte[] buffer = new byte[64 * 1024];
                int count;
                while ((count = input.read(buffer)) != -1) output.write(buffer, 0, count);
                output.getFD().sync();
            }
            try {
                worldLab = manager.getPackageArchiveInfo(bundledApk.getAbsolutePath(), flags);
            } finally {
                //noinspection ResultOfMethodCallIgnored
                bundledApk.delete();
            }
            if (worldLab == null || !WorldLabUpdateConfig.GAME_PACKAGE.equals(worldLab.packageName)) {
                throw new SecurityException("Bundled World Lab APK package identity is invalid.");
            }
        }
        byte[][] signers = signerBytes(worldLab);
        WorldLabSignerVerifier.verify(signers, WorldLabUpdateConfig.APK_SIGNER_SHA256);
        if (signers.length != 1) throw new SecurityException("World Lab must have exactly one signing certificate.");
        java.security.cert.Certificate certificate = java.security.cert.CertificateFactory
                .getInstance("X.509")
                .generateCertificate(new java.io.ByteArrayInputStream(signers[0]));
        return certificate.getPublicKey();
    }

    private static long getInstalledVersionCode(Context context) {
        try {
            PackageInfo info = context.getPackageManager().getPackageInfo(WorldLabUpdateConfig.GAME_PACKAGE, 0);
            return Build.VERSION.SDK_INT >= 28 ? info.getLongVersionCode() : info.versionCode;
        } catch (PackageManager.NameNotFoundException notInstalled) {
            return 0L;
        }
    }

    private static void verifyPackageAndSigner(Context context, File apk, WorldLabUpdateManifest manifest)
            throws Exception {
        PackageManager manager = context.getPackageManager();
        int flags = Build.VERSION.SDK_INT >= 28
                ? PackageManager.GET_SIGNING_CERTIFICATES : PackageManager.GET_SIGNATURES;
        PackageInfo candidate = manager.getPackageArchiveInfo(apk.getAbsolutePath(), flags);
        if (candidate == null || !WorldLabUpdateConfig.GAME_PACKAGE.equals(candidate.packageName)) {
            throw new SecurityException("Downloaded APK package identity is not World Lab.");
        }
        long candidateVersion = Build.VERSION.SDK_INT >= 28
                ? candidate.getLongVersionCode() : candidate.versionCode;
        if (candidateVersion != manifest.versionCode || !manifest.versionName.equals(candidate.versionName)) {
            throw new SecurityException("Downloaded APK version does not match the signed manifest.");
        }
        byte[][] candidateSigners = signerBytes(candidate);
        WorldLabSignerVerifier.verify(candidateSigners, WorldLabUpdateConfig.APK_SIGNER_SHA256);
        try {
            PackageInfo installed = manager.getPackageInfo(WorldLabUpdateConfig.GAME_PACKAGE, flags);
            long installedVersion = Build.VERSION.SDK_INT >= 28
                    ? installed.getLongVersionCode() : installed.versionCode;
            if (candidateVersion <= installedVersion) {
                throw new SecurityException("Candidate is not newer than the installed World Lab version.");
            }
            if (!sameSigners(candidateSigners, signerBytes(installed))) {
                throw new SecurityException("APK signing certificate does not match the installed World Lab app.");
            }
        } catch (PackageManager.NameNotFoundException firstInstall) {
            // The pinned APK signer plus the signed manifest and APK digest authenticate first installation.
        }
    }

    private static byte[][] signerBytes(PackageInfo info) throws Exception {
        android.content.pm.Signature[] signatures;
        if (Build.VERSION.SDK_INT >= 28 && info.signingInfo != null) {
            signatures = info.signingInfo.getApkContentsSigners();
        } else {
            signatures = info.signatures;
        }
        if (signatures == null || signatures.length == 0) throw new SecurityException("APK signer is missing.");
        byte[][] values = new byte[signatures.length][];
        for (int i = 0; i < signatures.length; i++) values[i] = signatures[i].toByteArray();
        Arrays.sort(values, (a, b) -> {
            int length = Math.min(a.length, b.length);
            for (int i = 0; i < length; i++) {
                int difference = (a[i] & 0xff) - (b[i] & 0xff);
                if (difference != 0) return difference;
            }
            return a.length - b.length;
        });
        return values;
    }

    private static String hex(byte[] bytes) {
        StringBuilder result = new StringBuilder(bytes.length * 2);
        for (byte value : bytes) result.append(String.format(Locale.US, "%02x", value & 0xff));
        return result.toString();
    }

    private static boolean sameSigners(byte[][] a, byte[][] b) {
        if (a.length != b.length) return false;
        for (int i = 0; i < a.length; i++) if (!Arrays.equals(a[i], b[i])) return false;
        return true;
    }

    private static String sha256(File file) throws Exception {
        MessageDigest digest = MessageDigest.getInstance("SHA-256");
        try (InputStream input = new FileInputStream(file)) {
            byte[] buffer = new byte[64 * 1024];
            int count;
            while ((count = input.read(buffer)) != -1) digest.update(buffer, 0, count);
        }
        StringBuilder result = new StringBuilder(64);
        for (byte value : digest.digest()) result.append(String.format(Locale.US, "%02x", value & 0xff));
        return result.toString();
    }

    private static void downloadToFile(String address, File destination) throws Exception {
        URL current = new URL(address);
        for (int redirect = 0; redirect <= 5; redirect++) {
            if (!isTrustedAssetHost(current.toURI())) throw new SecurityException("APK download endpoint is not trusted.");
            HttpURLConnection connection = (HttpURLConnection) current.openConnection();
            connection.setConnectTimeout(15000);
            connection.setReadTimeout(30000);
            connection.setInstanceFollowRedirects(false);
            connection.setRequestMethod("GET");
            try {
                int status = connection.getResponseCode();
                if (status == 301 || status == 302 || status == 303 || status == 307 || status == 308) {
                    String location = connection.getHeaderField("Location");
                    if (location == null || redirect == 5) throw new java.io.IOException("APK redirect is invalid.");
                    current = new URL(current, location);
                    continue;
                }
                if (status < 200 || status >= 300) throw new java.io.IOException("APK download failed with HTTP " + status + ".");
                try (InputStream input = connection.getInputStream();
                     FileOutputStream output = new FileOutputStream(destination)) {
                    byte[] buffer = new byte[64 * 1024];
                    int count;
                    long total = 0L;
                    while ((count = input.read(buffer)) != -1) {
                        total += count;
                        if (total > MAX_APK_BYTES) throw new SecurityException("APK exceeds the permitted size.");
                        output.write(buffer, 0, count);
                    }
                    output.getFD().sync();
                }
                return;
            } finally {
                connection.disconnect();
            }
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
            connection.setConnectTimeout(10000);
            connection.setReadTimeout(15000);
            connection.setInstanceFollowRedirects(false);
            connection.setRequestProperty("User-Agent", "World-Lab-Android-Installer");
            connection.setRequestProperty("Accept", apiRequest ? "application/vnd.github+json" : "application/json");
            try {
                int status = connection.getResponseCode();
                if (status == 301 || status == 302 || status == 303 || status == 307 || status == 308) {
                    String location = connection.getHeaderField("Location");
                    if (location == null || redirect == 5) throw new java.io.IOException("Update metadata redirect is invalid.");
                    current = new URL(current, location);
                    continue;
                }
                if (status < 200 || status >= 300) throw new java.io.IOException("Update metadata failed with HTTP " + status + ".");
                try (InputStream input = connection.getInputStream(); ByteArrayOutputStream output = new ByteArrayOutputStream()) {
                    byte[] buffer = new byte[8192];
                    int count;
                    int total = 0;
                    while ((count = input.read(buffer)) != -1) {
                        total += count;
                        if (total > maximumBytes) throw new java.io.IOException("Update metadata is too large.");
                        output.write(buffer, 0, count);
                    }
                    return output.toString(java.nio.charset.StandardCharsets.UTF_8.name());
                }
            } finally {
                connection.disconnect();
            }
        }
        throw new java.io.IOException("Update metadata redirect limit exceeded.");
    }

    private static boolean isTrustedAssetHost(URI uri) {
        String scheme = uri.getScheme();
        String host = uri.getHost();
        int port = uri.getPort();
        if (!"https".equalsIgnoreCase(scheme) || host == null || uri.getUserInfo() != null
                || (port != -1 && port != 443) || uri.getFragment() != null) return false;
        if ("github.com".equalsIgnoreCase(host)) return uri.getQuery() == null;
        return "release-assets.githubusercontent.com".equalsIgnoreCase(host)
                || "objects.githubusercontent.com".equalsIgnoreCase(host);
    }

    private static void validateManifestUrl(String address) throws Exception {
        URI uri = new URI(address);
        String path = uri.getRawPath();
        if (!"https".equalsIgnoreCase(uri.getScheme()) || !"github.com".equalsIgnoreCase(uri.getHost())
                || uri.getUserInfo() != null || uri.getQuery() != null || uri.getFragment() != null
                || (uri.getPort() != -1 && uri.getPort() != 443) || path == null
                || !path.matches("/PeareMichael/Pocket-Dude/releases/download/[A-Za-z0-9][A-Za-z0-9._-]*/world-lab-update\\.json")) {
            throw new SecurityException("Update manifest is not an official World Lab release asset.");
        }
    }
}
