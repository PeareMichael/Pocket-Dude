package org.worldlab.installer;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageInstaller;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.view.Gravity;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.security.MessageDigest;
import java.util.Arrays;

public final class MainActivity extends Activity {
    private static final int REQUEST_UNKNOWN_SOURCES = 4107;
    private static final String GAME_PACKAGE = WorldLabUpdateConfig.GAME_PACKAGE;
    private static final String BUNDLED_APK = "world-lab-generation-two.apk";
    private static final String BUNDLED_SHA = "world-lab-generation-two.apk.sha256";
    private TextView status;
    private Button installButton;
    private Button checkButton;
    private WorldLabUpdateManifest candidate;

    @Override protected void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().setStatusBarColor(0xFF111820);
        getWindow().setNavigationBarColor(0xFF111820);
        buildDashboard();
    }

    @Override protected void onResume() {
        super.onResume();
        if (status != null) {
            String saved = getSharedPreferences("worldlab_installer", MODE_PRIVATE)
                    .getString("status", null);
            if (saved != null) status.setText(saved);
        }
    }

    private void buildDashboard() {
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(24), dp(32), dp(24), dp(24));
        root.setBackgroundColor(0xFF111820);
        root.setGravity(Gravity.CENTER_VERTICAL);

        TextView brand = new TextView(this);
        brand.setText("WORLD LAB");
        brand.setTextColor(0xFF8ED6A2);
        brand.setTextSize(14);
        brand.setLetterSpacing(0.18f);
        root.addView(brand);

        TextView title = new TextView(this);
        title.setText("World Lab Installer");
        title.setTextColor(0xFFF2F5F7);
        title.setTextSize(28);
        title.setPadding(0, dp(12), 0, dp(8));
        root.addView(title);

        TextView description = new TextView(this);
        description.setText("Install World Lab from the bundled game, or check for a signed combined WLS + WLI update. Android will ask you to confirm installation.");
        description.setTextColor(0xFFB8C3CC);
        description.setTextSize(16);
        description.setPadding(0, 0, 0, dp(24));
        root.addView(description);

        Button backToGameButton = new Button(this);
        backToGameButton.setText("Back to World Lab");
        backToGameButton.setAllCaps(false);
        backToGameButton.setOnClickListener(v -> {
            Intent launch = getPackageManager().getLaunchIntentForPackage(GAME_PACKAGE);
            if (launch == null) {
                status.setText("World Lab is not installed yet. Install it below first.");
            } else {
                launch.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_RESET_TASK_IF_NEEDED);
                startActivity(launch);
                finish();
            }
        });
        LinearLayout.LayoutParams backParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, dp(48));
        backParams.bottomMargin = dp(12);
        root.addView(backToGameButton, backParams);

        status = new TextView(this);
        status.setText("Ready. The Generation Two game is included in this installer.");
        status.setTextColor(0xFFE4EAF0);
        status.setTextSize(14);
        status.setPadding(dp(14), dp(14), dp(14), dp(14));
        status.setBackgroundColor(0xFF202B35);
        root.addView(status);

        installButton = new Button(this);
        installButton.setText("Install World Lab Generation Two");
        installButton.setAllCaps(false);
        installButton.setOnClickListener(v -> requestInstallPermissionThenInstall());
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, dp(56));
        params.topMargin = dp(24);
        root.addView(installButton, params);

        checkButton = new Button(this);
        checkButton.setText("Check for updates");
        checkButton.setAllCaps(false);
        checkButton.setOnClickListener(v -> checkForUpdate());
        params = new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, dp(56));
        params.topMargin = dp(12);
        root.addView(checkButton, params);

        Button updateButton = new Button(this);
        updateButton.setText("Install verified WLS + WLI update");
        updateButton.setAllCaps(false);
        updateButton.setEnabled(false);
        updateButton.setOnClickListener(v -> installCandidate());
        params = new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, dp(56));
        params.topMargin = dp(12);
        root.addView(updateButton, params);
        updateInstallButton = updateButton;

        TextView note = new TextView(this);
        note.setText("Both update APKs are checked against one signed manifest, including package IDs, versions, SHA-256 checksums and the pinned World Lab signer. Android asks you to confirm each package update.");
        note.setTextColor(0xFF9BA8B4);
        note.setTextSize(12);
        note.setPadding(0, dp(18), 0, 0);
        root.addView(note);
        setContentView(root);
    }

    private Button updateInstallButton;

    private void requestInstallPermissionThenInstall() {
        if (Build.VERSION.SDK_INT >= 26 && !getPackageManager().canRequestPackageInstalls()) {
            status.setText("Allow this installer to install apps in Android settings, then return and tap Install again.");
            Intent settings = new Intent(Settings.ACTION_MANAGE_UNKNOWN_APP_SOURCES,
                    Uri.parse("package:" + getPackageName()));
            startActivityForResult(settings, REQUEST_UNKNOWN_SOURCES);
            return;
        }
        installBundledGame();
    }

    private void installBundledGame() {
        installButton.setEnabled(false);
        status.setText("Preparing and verifying the bundled Generation Two APK…");
        new Thread(() -> {
            File apk = new File(getCacheDir(), BUNDLED_APK);
            try {
                File parent = apk.getParentFile();
                if (parent == null || (!parent.exists() && !parent.mkdirs()) || !parent.isDirectory()) {
                    throw new java.io.IOException("The installer cache directory is unavailable.");
                }
                copyAsset(BUNDLED_APK, apk);
                String expected = readAssetText(BUNDLED_SHA).trim();
                String actual = sha256(apk);
                if (!expected.matches("[0-9a-fA-F]{64}") || !expected.equalsIgnoreCase(actual)) {
                    throw new SecurityException("The bundled game APK checksum does not match.");
                }
                int flags = Build.VERSION.SDK_INT >= 28
                        ? PackageManager.GET_SIGNING_CERTIFICATES : PackageManager.GET_SIGNATURES;
                PackageInfo info = getPackageManager().getPackageArchiveInfo(apk.getAbsolutePath(), flags);
                if (info == null || !GAME_PACKAGE.equals(info.packageName)) {
                    throw new SecurityException("The bundled APK is not the expected World Lab game.");
                }
                long version = Build.VERSION.SDK_INT >= 28 ? info.getLongVersionCode() : info.versionCode;
                if (version <= 0L || info.versionName == null || info.versionName.trim().isEmpty()) {
                    throw new SecurityException("The bundled game version is invalid.");
                }
                verifyInstalledSignerIfPresent(info, flags);
                PackageInstaller installer = getPackageManager().getPackageInstaller();
                PackageInstaller.SessionParams params = new PackageInstaller.SessionParams(
                        PackageInstaller.SessionParams.MODE_FULL_INSTALL);
                params.setAppPackageName(GAME_PACKAGE);
                int sessionId = installer.createSession(params);
                try (PackageInstaller.Session session = installer.openSession(sessionId)) {
                    // Android requires every write stream to be closed before Session.commit().
                    try (InputStream input = new FileInputStream(apk);
                         OutputStream output = session.openWrite("world-lab.apk", 0L, apk.length())) {
                        byte[] buffer = new byte[64 * 1024];
                        int count;
                        while ((count = input.read(buffer)) != -1) output.write(buffer, 0, count);
                        session.fsync(output);
                    }
                    Intent callback = new Intent(this, InstallStatusReceiver.class);
                    callback.putExtra("expected_version_code", version);
                    callback.putExtra("expected_version_name", info.versionName);
                    int pendingFlags = PendingIntent.FLAG_UPDATE_CURRENT;
                    if (Build.VERSION.SDK_INT >= 31) pendingFlags |= PendingIntent.FLAG_MUTABLE;
                    PendingIntent pending = PendingIntent.getBroadcast(this, sessionId, callback, pendingFlags);
                    session.commit(pending.getIntentSender());
                }
                saveStatus("Generation Two APK verified. Waiting for Android's installation confirmation.");
                runOnUiThread(() -> status.setText("APK verified. Waiting for Android's installation confirmation…"));
            } catch (Exception error) {
                String message = error.getMessage() == null
                        ? error.getClass().getSimpleName() : error.getMessage();
                saveStatus("Installation could not start: " + message);
                runOnUiThread(() -> {
                    status.setText("Installation could not start: " + message);
                    installButton.setEnabled(true);
                });
            } finally {
                //noinspection ResultOfMethodCallIgnored
                apk.delete();
            }
        }, "world-lab-bundled-install").start();
    }

    private void verifyInstalledSignerIfPresent(PackageInfo candidateInfo, int flags) throws Exception {
        try {
            PackageInfo installed = getPackageManager().getPackageInfo(GAME_PACKAGE, flags);
            android.content.pm.Signature[] a = signatures(candidateInfo);
            android.content.pm.Signature[] b = signatures(installed);
            if (a.length != b.length) throw new SecurityException("Installed World Lab has a different signing identity. This build cannot replace it.");
            byte[][] left = new byte[a.length][];
            byte[][] right = new byte[b.length][];
            for (int i = 0; i < a.length; i++) left[i] = a[i].toByteArray();
            for (int i = 0; i < b.length; i++) right[i] = b[i].toByteArray();
            java.util.Arrays.sort(left, (x, y) -> java.util.Arrays.compareUnsigned(x, y));
            java.util.Arrays.sort(right, (x, y) -> java.util.Arrays.compareUnsigned(x, y));
            for (int i = 0; i < left.length; i++) {
                if (!MessageDigest.isEqual(left[i], right[i])) {
                    throw new SecurityException("Installed World Lab has a different signing identity. It was left untouched.");
                }
            }
        } catch (PackageManager.NameNotFoundException firstInstall) {
            // First installation: the bundled APK checksum and package identity are verified above.
        }
    }

    private android.content.pm.Signature[] signatures(PackageInfo info) {
        if (Build.VERSION.SDK_INT >= 28 && info.signingInfo != null) {
            return info.signingInfo.getApkContentsSigners();
        }
        return info.signatures == null ? new android.content.pm.Signature[0] : info.signatures;
    }

    private void checkForUpdate() {
        candidate = null;
        updateInstallButton.setEnabled(false);
        status.setText("Checking the official World Lab release feed…");
        new Thread(() -> {
            try {
                WorldLabUpdateManifest result = WorldLabUpdateService.checkForUpdate(getApplicationContext());
                runOnUiThread(() -> {
                    candidate = result;
                    if (result == null) status.setText("No newer World Lab release is available.");
                    else {
                        WorldLabUpdateManifest.Artifact installer = result.find(WorldLabUpdateConfig.INSTALLER_PACKAGE);
                        status.setText("Verified combined update found: WLS " + result.versionName
                                + " (version " + result.versionCode + "), WLI " + installer.versionName
                                + " (version " + installer.versionCode + ").");
                        updateInstallButton.setEnabled(true);
                    }
                });
            } catch (Exception error) {
                String message = error.getMessage() == null
                        ? error.getClass().getSimpleName() : error.getMessage();
                runOnUiThread(() -> status.setText("Update check stopped safely: " + message));
            }
        }, "world-lab-update-check").start();
    }

    private void installCandidate() {
        if (candidate == null) return;
        if (Build.VERSION.SDK_INT >= 26 && !getPackageManager().canRequestPackageInstalls()) {
            status.setText("Allow this installer to install apps in Android settings, then return and tap Install again.");
            Intent settings = new Intent(Settings.ACTION_MANAGE_UNKNOWN_APP_SOURCES,
                    Uri.parse("package:" + getPackageName()));
            startActivityForResult(settings, REQUEST_UNKNOWN_SOURCES);
            return;
        }
        updateInstallButton.setEnabled(false);
        status.setText("Downloading and verifying both signed World Lab components…");
        WorldLabUpdateManifest selected = candidate;
        new Thread(() -> {
            try {
                String result = WorldLabUpdateService.downloadVerifyAndInstall(getApplicationContext(), selected);
                runOnUiThread(() -> status.setText(result));
            } catch (Exception error) {
                String message = error.getMessage() == null
                        ? error.getClass().getSimpleName() : error.getMessage();
                runOnUiThread(() -> {
                    status.setText("Update was not installed: " + message);
                    updateInstallButton.setEnabled(candidate != null);
                });
            }
        }, "world-lab-update-install").start();
    }

    private void copyAsset(String name, File destination) throws Exception {
        try (InputStream input = getAssets().open(name);
             FileOutputStream output = new FileOutputStream(destination)) {
            byte[] buffer = new byte[64 * 1024];
            int count;
            while ((count = input.read(buffer)) != -1) output.write(buffer, 0, count);
            output.getFD().sync();
        }
    }

    private String readAssetText(String name) throws Exception {
        try (InputStream input = getAssets().open(name)) {
            byte[] bytes = new byte[256];
            int count = input.read(bytes);
            if (count <= 0) throw new IllegalStateException("Bundled APK checksum file is empty.");
            return new String(bytes, 0, count, java.nio.charset.StandardCharsets.US_ASCII);
        }
    }

    private String sha256(File file) throws Exception {
        MessageDigest digest = MessageDigest.getInstance("SHA-256");
        try (InputStream input = new FileInputStream(file)) {
            byte[] buffer = new byte[64 * 1024];
            int count;
            while ((count = input.read(buffer)) != -1) digest.update(buffer, 0, count);
        }
        StringBuilder result = new StringBuilder();
        for (byte value : digest.digest()) result.append(String.format("%02x", value & 0xff));
        return result.toString();
    }

    private void saveStatus(String value) {
        getSharedPreferences("worldlab_installer", MODE_PRIVATE).edit().putString("status", value).apply();
    }

    @Override protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == REQUEST_UNKNOWN_SOURCES) {
            if (Build.VERSION.SDK_INT < 26 || getPackageManager().canRequestPackageInstalls()) {
                status.setText("Install permission is ready. Tap Install World Lab Generation Two to continue.");
            } else {
                status.setText("Install permission was not enabled. No changes were made.");
            }
        }
    }

    private int dp(int value) {
        return Math.round(value * getResources().getDisplayMetrics().density);
    }
}
