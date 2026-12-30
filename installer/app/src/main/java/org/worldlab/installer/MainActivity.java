package org.worldlab.installer;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageInstaller;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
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

public final class MainActivity extends Activity {
    private static final int REQUEST_UNKNOWN_SOURCES = 4107;
    private static final String GAME_PACKAGE = "org.worldlab.aisim";
    private TextView status;

    @Override protected void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().setStatusBarColor(0xFF111820);
        getWindow().setNavigationBarColor(0xFF111820);
        buildDashboard();
    }

    @Override protected void onResume() {
        super.onResume();
        showSavedStatus();
    }

    private void buildDashboard() {
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(24), dp(32), dp(24), dp(24));
        root.setBackgroundColor(0xFF111820);
        root.setGravity(Gravity.CENTER_VERTICAL);

        TextView heading = new TextView(this);
        heading.setText("WORLD LAB");
        heading.setTextColor(0xFF8ED6A2);
        heading.setTextSize(14);
        heading.setLetterSpacing(0.18f);
        root.addView(heading);

        TextView title = new TextView(this);
        title.setText("World Lab Installer");
        title.setTextColor(0xFFF2F5F7);
        title.setTextSize(28);
        title.setPadding(0, dp(12), 0, dp(8));
        root.addView(title);

        TextView description = new TextView(this);
        description.setText("Install WorldLab Generation Two on this Android device. The game is bundled inside this single installer APK. Android will ask you to confirm the installation.");
        description.setTextColor(0xFFB8C3CC);
        description.setTextSize(16);
        description.setPadding(0, 0, 0, dp(24));
        root.addView(description);

        status = new TextView(this);
        status.setTextColor(0xFFE4EAF0);
        status.setTextSize(14);
        status.setPadding(dp(14), dp(14), dp(14), dp(14));
        status.setBackgroundColor(0xFF202B35);
        root.addView(status);

        Button install = new Button(this);
        install.setText("Install World Lab");
        install.setAllCaps(false);
        install.setTextSize(16);
        install.setOnClickListener(v -> beginInstall());
        LinearLayout.LayoutParams buttonParams = new LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT, dp(56));
        buttonParams.topMargin = dp(24);
        root.addView(install, buttonParams);

        TextView note = new TextView(this);
        note.setText("The installer verifies the bundled APK before handing it to Android Package Installer. It does not install silently or replace Android's confirmation screen.");
        note.setTextColor(0xFF9BA8B4);
        note.setTextSize(12);
        note.setPadding(0, dp(18), 0, 0);
        root.addView(note);

        setContentView(root);
        showSavedStatus();
    }

    private void beginInstall() {
        if (Build.VERSION.SDK_INT >= 26 && !getPackageManager().canRequestPackageInstalls()) {
            status.setText("Allow this installer to install apps in Android settings, then return here.");
            Intent settings = new Intent(android.provider.Settings.ACTION_MANAGE_UNKNOWN_APP_SOURCES,
                Uri.parse("package:" + getPackageName()));
            startActivityForResult(settings, REQUEST_UNKNOWN_SOURCES);
            return;
        }
        new Thread(this::verifyAndSubmit, "world-lab-install").start();
        status.setText("Checking the bundled World Lab APK…");
    }

    @Override protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == REQUEST_UNKNOWN_SOURCES) {
            if (Build.VERSION.SDK_INT < 26 || getPackageManager().canRequestPackageInstalls()) {
                status.setText("Permission ready. Tap Install World Lab to continue.");
            } else {
                status.setText("Install permission was not enabled. No changes were made.");
            }
        }
    }

    private void verifyAndSubmit() {
        File apk = new File(getCacheDir(), "world-lab-generation-two.apk");
        try {
            copyAsset("world-lab.apk", apk);
            String expected = readAssetText("world-lab.apk.sha256").trim().split("\\s+")[0];
            String actual = sha256(apk);
            if (expected.length() != 64 || !expected.equalsIgnoreCase(actual)) {
                throw new SecurityException("The bundled APK checksum does not match.");
            }

            PackageInfo info = getPackageManager().getPackageArchiveInfo(
                apk.getAbsolutePath(), PackageManagerFlags.signingCertificates());
            if (info == null || !GAME_PACKAGE.equals(info.packageName)) {
                throw new SecurityException("The APK is not the expected World Lab package.");
            }
            if (Build.VERSION.SDK_INT >= 28 && (info.signingInfo == null
                    || info.signingInfo.getApkContentsSigners().length == 0)) {
                throw new SecurityException("The APK has no verifiable signing certificate.");
            }

            PackageInstaller installer = getPackageManager().getPackageInstaller();
            PackageInstaller.SessionParams params = new PackageInstaller.SessionParams(
                PackageInstaller.SessionParams.MODE_FULL_INSTALL);
            params.setAppPackageName(GAME_PACKAGE);
            int sessionId = installer.createSession(params);
            try (PackageInstaller.Session session = installer.openSession(sessionId);
                 InputStream input = new FileInputStream(apk);
                 OutputStream output = session.openWrite("world-lab.apk", 0, apk.length())) {
                byte[] buffer = new byte[64 * 1024];
                int count;
                while ((count = input.read(buffer)) != -1) output.write(buffer, 0, count);
                session.fsync(output);
                Intent callback = new Intent(this, InstallStatusReceiver.class);
                PendingIntent pending = PendingIntent.getBroadcast(this, sessionId, callback,
                    PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_MUTABLE);
                session.commit(pending.getIntentSender());
            }
            saveStatus("Generation Two game verified. Android's installation confirmation should appear.");
            runOnUiThread(() -> status.setText("APK verified. Waiting for Android's installation confirmation…"));
        } catch (Exception error) {
            String message = error.getMessage() == null ? error.getClass().getSimpleName() : error.getMessage();
            saveStatus("Installation could not start: " + message);
            runOnUiThread(() -> status.setText("Installation could not start: " + message));
        } finally {
            //noinspection ResultOfMethodCallIgnored
            apk.delete();
        }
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
            if (count <= 0) throw new IllegalStateException("APK checksum file is empty.");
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

    private void showSavedStatus() {
        if (status != null) status.setText(getSharedPreferences("worldlab_installer", MODE_PRIVATE)
            .getString("status", "Ready. The embedded Generation Two game is checked before installation."));
    }

    private int dp(int value) { return Math.round(value * getResources().getDisplayMetrics().density); }

    private static final class PackageManagerFlags {
        static int signingCertificates() {
            return Build.VERSION.SDK_INT >= 28 ? android.content.pm.PackageManager.GET_SIGNING_CERTIFICATES
                : android.content.pm.PackageManager.GET_SIGNATURES;
        }
    }
}
