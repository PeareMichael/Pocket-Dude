package org.worldlab.installer;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageInstaller;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.security.MessageDigest;
import java.util.Locale;

/** Downloads, verifies and submits a World Lab APK through Android's user-confirmed installer. */
public final class WorldLabUpdateInstaller {
    private static final long DOWNLOAD_TIMEOUT_MS = 15L * 60L * 1000L;

    private WorldLabUpdateInstaller() { }

    public interface ProgressListener {
        void onProgress(String stage, int percent, long completedBytes, long totalBytes);
        default boolean isCancelled() { return false; }
    }

    /** Downloads to app-private staging and verifies digest, package, version and signer continuity. */
    public static File downloadAndVerify(Context context, WorldLabUpdateManifest manifest,
            String expectedSignerSha256, ProgressListener listener) throws Exception {
        if (context == null || manifest == null) {
            throw new IllegalArgumentException("Application context and verified manifest are required.");
        }
        String expectedSigner = normalizeFingerprint(expectedSignerSha256);
        if (expectedSigner == null) {
            throw new SecurityException("World Lab APK signing certificate fingerprint is not configured.");
        }

        File directory = new File(context.getCacheDir(), "world-lab-verified-updates");
        if (!directory.exists() && !directory.mkdirs()) {
            throw new IOException("Private World Lab update cache could not be created.");
        }
        File staged = File.createTempFile("world-lab-" + manifest.versionCode + "-", ".apk", directory);
        boolean verified = false;
        try {
            download(manifest, staged, listener);
            if (listener != null) listener.onProgress("Verifying APK digest", -1, staged.length(), staged.length());
            try (InputStream stagedInput = new java.io.FileInputStream(staged)) {
                if (!manifest.verifyApkDigest(stagedInput)) {
                    throw new SecurityException("Downloaded World Lab APK SHA-256 does not match the signed manifest.");
                }
            }
            verifyPackageAndSigner(context, staged, manifest, expectedSigner);
            verified = true;
            if (listener != null) listener.onProgress("APK verified", 100, staged.length(), staged.length());
            return staged;
        } finally {
            if (!verified) {
                //noinspection ResultOfMethodCallIgnored
                staged.delete();
            }
        }
    }

    /** Verifies the bundled first-install APK against the owner-approved World Lab signer pin. */
    public static void verifyBundledApkSigner(Context context, File apk, String expectedPackage,
            String expectedSignerSha256) throws Exception {
        if (context == null || apk == null || !apk.isFile() || expectedPackage == null
                || expectedPackage.trim().isEmpty()) {
            throw new IllegalArgumentException("A readable APK and configured World Lab package ID are required.");
        }
        String expectedSigner = normalizeFingerprint(expectedSignerSha256);
        if (expectedSigner == null) {
            throw new SecurityException("World Lab APK signing certificate fingerprint is not configured.");
        }
        PackageManager manager = context.getPackageManager();
        PackageInfo candidate = getArchiveInfo(manager, apk, signingFlags());
        if (candidate == null || !expectedPackage.equals(candidate.packageName)) {
            throw new SecurityException("Bundled APK package ID does not match World Lab.");
        }
        String candidateSigner = singleSignerFingerprint(candidate);
        if (!expectedSigner.equals(candidateSigner)) {
            throw new SecurityException("Bundled APK signing certificate does not match the configured World Lab signer.");
        }
        try {
            PackageInfo installed = getInstalledInfo(manager, expectedPackage, signingFlags());
            if (!candidateSigner.equals(singleSignerFingerprint(installed))) {
                throw new SecurityException("Bundled APK signer does not match the installed World Lab app.");
            }
        } catch (PackageManager.NameNotFoundException firstInstall) {
            // First installation is anchored by the configured signer fingerprint above.
        }
    }

    /** Re-verifies the staged file immediately before submitting it to Android PackageInstaller. */
    public static int submitVerifiedUpdate(Context context, File stagedApk,
            WorldLabUpdateManifest manifest, String expectedSignerSha256) throws Exception {
        if (context == null || stagedApk == null || manifest == null || !stagedApk.isFile()
                || !stagedApk.canRead()) {
            throw new IllegalArgumentException("A readable staged APK and verified manifest are required.");
        }
        String expectedSigner = normalizeFingerprint(expectedSignerSha256);
        if (expectedSigner == null) {
            throw new SecurityException("World Lab APK signing certificate fingerprint is not configured.");
        }
        try (InputStream stagedInput = new java.io.FileInputStream(stagedApk)) {
            if (!manifest.verifyApkDigest(stagedInput)) {
                throw new SecurityException("Staged World Lab APK changed after verification.");
            }
        }
        verifyPackageAndSigner(context, stagedApk, manifest, expectedSigner);

        PackageInstaller installer = context.getPackageManager().getPackageInstaller();
        PackageInstaller.SessionParams params = new PackageInstaller.SessionParams(
            PackageInstaller.SessionParams.MODE_FULL_INSTALL);
        params.setAppPackageName(manifest.packageName);
        int sessionId = installer.createSession(params);
        boolean committed = false;
        try (PackageInstaller.Session session = installer.openSession(sessionId);
             InputStream input = new java.io.FileInputStream(stagedApk);
             OutputStream output = session.openWrite("world-lab.apk", 0, stagedApk.length())) {
            byte[] buffer = new byte[64 * 1024];
            int count;
            while ((count = input.read(buffer)) != -1) output.write(buffer, 0, count);
            session.fsync(output);

            Intent callback = new Intent(context, InstallStatusReceiver.class);
            callback.setAction(context.getPackageName() + ".WORLD_LAB_INSTALL_STATUS");
            callback.putExtra("worldlab.expected.package", manifest.packageName);
            callback.putExtra("worldlab.expected.versionCode", manifest.versionCode);
            callback.putExtra("worldlab.expected.versionName", manifest.versionName);
            callback.putExtra("worldlab.expected.signer", expectedSigner);
            int pendingFlags = PendingIntent.FLAG_UPDATE_CURRENT;
            if (Build.VERSION.SDK_INT >= 31) pendingFlags |= PendingIntent.FLAG_MUTABLE;
            PendingIntent pending = PendingIntent.getBroadcast(context, sessionId, callback, pendingFlags);
            session.commit(pending.getIntentSender());
            committed = true;
        } finally {
            if (!committed) {
                try (PackageInstaller.Session session = installer.openSession(sessionId)) {
                    session.abandon();
                } catch (Exception ignored) {
                    // Preserve the original failure; Android owns any already-closed session.
                }
            }
        }
        // PackageInstaller has accepted the complete session payload; the private staging copy is no longer needed.
        //noinspection ResultOfMethodCallIgnored
        stagedApk.delete();
        return sessionId;
    }

    private static void download(WorldLabUpdateManifest manifest, File destination,
            ProgressListener listener) throws Exception {
        URL current = new URL(manifest.apkUrl);
        long deadline = SystemClock.elapsedRealtime() + DOWNLOAD_TIMEOUT_MS;
        for (int redirects = 0; redirects <= 5; redirects++) {
            if (!WorldLabUpdateChecker.isTrustedUrl(current.toExternalForm(), false)) {
                throw new SecurityException("World Lab APK download uses an untrusted HTTPS endpoint.");
            }
            HttpURLConnection connection = (HttpURLConnection) current.openConnection();
            connection.setConnectTimeout(10000);
            connection.setReadTimeout(30000);
            connection.setInstanceFollowRedirects(false);
            connection.setRequestMethod("GET");
            connection.setRequestProperty("User-Agent", "World-Lab-Android-Installer");
            connection.setRequestProperty("Accept", "application/vnd.android.package-archive");
            try {
                int status = connection.getResponseCode();
                if (status == HttpURLConnection.HTTP_MOVED_PERM
                        || status == HttpURLConnection.HTTP_MOVED_TEMP
                        || status == HttpURLConnection.HTTP_SEE_OTHER
                        || status == 307 || status == 308) {
                    String location = connection.getHeaderField("Location");
                    if (location == null || redirects == 5) {
                        throw new IOException("World Lab APK redirect is missing or exceeds the limit.");
                    }
                    URL next = new URL(current, location);
                    if (!WorldLabUpdateChecker.isTrustedUrl(next.toExternalForm(), false)) {
                        throw new SecurityException("World Lab APK redirected to an untrusted HTTPS endpoint.");
                    }
                    current = next;
                    continue;
                }
                if (status < 200 || status >= 300) {
                    throw new IOException("World Lab APK download failed with HTTP " + status + ".");
                }
                long expectedLength = connection.getContentLengthLong();
                if (expectedLength > WorldLabUpdateManifest.MAX_APK_BYTES) {
                    throw new IOException("World Lab APK exceeds the permitted download size.");
                }
                try (InputStream input = connection.getInputStream();
                     FileOutputStream output = new FileOutputStream(destination)) {
                    byte[] buffer = new byte[64 * 1024];
                    long total = 0L;
                    int count;
                    while ((count = input.read(buffer)) != -1) {
                        if (SystemClock.elapsedRealtime() > deadline) {
                            throw new IOException("World Lab APK download timed out.");
                        }
                        if (listener != null && listener.isCancelled()) {
                            throw new InterruptedException("World Lab APK download cancelled.");
                        }
                        total += count;
                        if (total > WorldLabUpdateManifest.MAX_APK_BYTES) {
                            throw new IOException("World Lab APK exceeds the permitted download size.");
                        }
                        output.write(buffer, 0, count);
                        if (listener != null) {
                            int percent = expectedLength > 0
                                ? (int) Math.min(100L, (total * 100L) / expectedLength) : -1;
                            listener.onProgress("Downloading World Lab update", percent, total, expectedLength);
                        }
                    }
                    output.getFD().sync();
                    if (expectedLength >= 0L && total != expectedLength) {
                        throw new IOException("World Lab APK download is incomplete.");
                    }
                }
                return;
            } finally {
                connection.disconnect();
            }
        }
        throw new IOException("World Lab APK redirect limit was exceeded.");
    }

    private static void verifyPackageAndSigner(Context context, File apk,
            WorldLabUpdateManifest manifest, String expectedSigner) throws Exception {
        PackageManager manager = context.getPackageManager();
        int flags = signingFlags();
        PackageInfo candidate = getArchiveInfo(manager, apk, flags);
        if (candidate == null || !manifest.packageName.equals(candidate.packageName)) {
            throw new SecurityException("Downloaded APK package ID does not match the signed manifest.");
        }
        long candidateCode = Build.VERSION.SDK_INT >= 28
            ? candidate.getLongVersionCode() : candidate.versionCode;
        if (candidateCode != manifest.versionCode
                || candidate.versionName == null || !candidate.versionName.equals(manifest.versionName)) {
            throw new SecurityException("Downloaded APK version does not match the signed manifest.");
        }
        String candidateSigner = singleSignerFingerprint(candidate);
        if (!expectedSigner.equals(candidateSigner)) {
            throw new SecurityException("Downloaded APK signing certificate does not match the configured World Lab signer.");
        }

        PackageInfo installed;
        try {
            installed = getInstalledInfo(manager, manifest.packageName, flags);
        } catch (PackageManager.NameNotFoundException firstInstall) {
            return;
        }
        String installedSigner = singleSignerFingerprint(installed);
        if (!expectedSigner.equals(installedSigner) || !candidateSigner.equals(installedSigner)) {
            throw new SecurityException("World Lab update signer does not match the installed application's signing identity.");
        }
        long installedCode = Build.VERSION.SDK_INT >= 28
            ? installed.getLongVersionCode() : installed.versionCode;
        if (manifest.versionCode <= installedCode) {
            throw new SecurityException("World Lab update is not newer than the installed version.");
        }
    }

    private static PackageInfo getArchiveInfo(PackageManager manager, File apk, int flags) {
        if (Build.VERSION.SDK_INT >= 33) {
            return manager.getPackageArchiveInfo(apk.getAbsolutePath(),
                PackageManager.PackageInfoFlags.of(flags));
        }
        //noinspection deprecation
        return manager.getPackageArchiveInfo(apk.getAbsolutePath(), flags);
    }

    private static PackageInfo getInstalledInfo(PackageManager manager, String packageName, int flags)
            throws PackageManager.NameNotFoundException {
        if (Build.VERSION.SDK_INT >= 33) {
            return manager.getPackageInfo(packageName, PackageManager.PackageInfoFlags.of(flags));
        }
        //noinspection deprecation
        return manager.getPackageInfo(packageName, flags);
    }

    private static int signingFlags() {
        return Build.VERSION.SDK_INT >= 28
            ? PackageManager.GET_SIGNING_CERTIFICATES : PackageManager.GET_SIGNATURES;
    }

    static String singleSignerFingerprint(PackageInfo info) throws Exception {
        Signature[] signatures;
        if (Build.VERSION.SDK_INT >= 28) {
            if (info.signingInfo == null) throw new SecurityException("APK signing information is unavailable.");
            signatures = info.signingInfo.getApkContentsSigners();
        } else {
            signatures = info.signatures;
        }
        if (signatures == null || signatures.length != 1) {
            throw new SecurityException("World Lab APK must have exactly one current signing certificate.");
        }
        byte[] digest = MessageDigest.getInstance("SHA-256").digest(signatures[0].toByteArray());
        StringBuilder result = new StringBuilder(64);
        for (byte value : digest) result.append(String.format(Locale.US, "%02x", value & 0xff));
        return result.toString();
    }

    static String normalizeFingerprint(String value) {
        if (value == null) return null;
        String normalized = value.replace(":", "").replaceAll("\\s", "").toLowerCase(Locale.US);
        return normalized.matches("[0-9a-f]{64}") ? normalized : null;
    }
}
