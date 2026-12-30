package org.worldlab.installer;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.pm.PackageInstaller;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.security.MessageDigest;

/** World Lab installer dashboard with a bundled first-install path and authenticated update path. */
public final class MainActivity extends Activity {
    private static final int REQUEST_UNKNOWN_SOURCES = 4107;
    private static final String PREFS = "worldlab_installer";
    private TextView status;
    private TextView installedVersion;
    private Button updateButton;
    private Button downloadButton;
    private WorldLabUpdateManifest availableUpdate;
    private volatile boolean busy;

    @Override protected void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().setStatusBarColor(0xFF111820);
        getWindow().setNavigationBarColor(0xFF111820);
        buildDashboard();
    }

    @Override protected void onResume() {
        super.onResume();
        showSavedStatus();
        refreshInstalledVersion();
    }

    private void buildDashboard() {
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(0xFF111820);

        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);
        LinearLayout content = new LinearLayout(this);
        content.setOrientation(LinearLayout.VERTICAL);
        content.setPadding(dp(22), dp(28), dp(22), dp(24));
        scroll.addView(content);
        root.addView(scroll, new LinearLayout.LayoutParams(-1, 0, 1f));

        TextView eyebrow = text("WORLD LAB", 13, 0xFF8ED6A2, true);
        content.addView(eyebrow);

        TextView title = text("Installer & Updates", 27, 0xFFF2F5F7, true);
        title.setPadding(0, dp(10), 0, dp(6));
        content.addView(title);

        TextView description = text(
            "Install World Lab or check for an authenticated update. Android always controls the final installation confirmation.",
            14, 0xFFB8C3CC, false);
        description.setPadding(0, 0, 0, dp(18));
        content.addView(description);

        card(content, "INSTALLED VERSION", "");
        installedVersion = (TextView) ((LinearLayout) content.getChildAt(content.getChildCount() - 1)).getChildAt(1);
        refreshInstalledVersion();

        LinearLayout statusCard = new LinearLayout(this);
        statusCard.setOrientation(LinearLayout.VERTICAL);
        statusCard.setPadding(dp(14), dp(14), dp(14), dp(14));
        statusCard.setBackgroundColor(0xFF202B35);
        TextView statusLabel = text("INSTALLER STATUS", 10, 0xFF9BA8B4, true);
        statusCard.addView(statusLabel);
        status = text("Ready. Verification is required before Android receives any APK.", 14, 0xFFE4EAF0, false);
        status.setPadding(0, dp(8), 0, 0);
        statusCard.addView(status);
        LinearLayout.LayoutParams statusParams = new LinearLayout.LayoutParams(-1, -2);
        statusParams.bottomMargin = dp(14);
        content.addView(statusCard, statusParams);

        Button install = button("Install bundled Generation One build", true);
        install.setOnClickListener(v -> beginBundledInstall());
        addButton(content, install);

        updateButton = button("Check for signed updates", false);
        updateButton.setOnClickListener(v -> checkForUpdates());
        boolean updateConfigured = !getString(R.string.world_lab_update_game_package).trim().isEmpty();
        updateButton.setEnabled(updateConfigured);
        addButton(content, updateButton);

        downloadButton = button("Download and install verified update", false);
        downloadButton.setEnabled(false);
        downloadButton.setOnClickListener(v -> downloadAndInstallUpdate());
        addButton(content, downloadButton);

        TextView security = text(
            "Security: signed manifest, APK digest, package/version and signer continuity are checked before the Android installer hand-off. No silent installation.",
            12, 0xFF9BA8B4, false);
        security.setPadding(0, dp(14), 0, 0);
        content.addView(security);

        if (!updateConfigured) {
            setStatus("First-install path is available once a release-signed game APK is bundled. Remote updates remain disabled until the production game application ID is approved and configured.");
        }
        setContentView(root);
        showSavedStatus();
    }

    private void beginBundledInstall() {
        if (busy) return;
        if (Build.VERSION.SDK_INT >= 26 && !getPackageManager().canRequestPackageInstalls()) {
            requestInstallPermission();
            return;
        }
        busy = true;
        setStatus("Checking the bundled World Lab APK and its trusted signing identity…");
        new Thread(this::verifyAndSubmitBundledApk, "world-lab-bundled-install").start();
    }

    private void verifyAndSubmitBundledApk() {
        File apk = new File(getCacheDir(), "world-lab-generation-one.apk");
        try {
            String gamePackage = getString(R.string.world_lab_game_package).trim();
            if (gamePackage.isEmpty()) throw new SecurityException("World Lab game package ID is not configured.");
            copyAsset("world-lab.apk", apk);
            String expectedDigest = readAssetText("world-lab.apk.sha256").trim().split("\\s+")[0];
            String actualDigest = sha256(apk);
            if (expectedDigest.length() != 64 || !expectedDigest.equalsIgnoreCase(actualDigest)) {
                throw new SecurityException("The bundled APK checksum does not match.");
            }
            WorldLabUpdateInstaller.verifyBundledApkSigner(this, apk, gamePackage,
                getString(R.string.world_lab_apk_signer_sha256));

            PackageInstaller installer = getPackageManager().getPackageInstaller();
            PackageInstaller.SessionParams params = new PackageInstaller.SessionParams(
                PackageInstaller.SessionParams.MODE_FULL_INSTALL);
            params.setAppPackageName(gamePackage);
            int sessionId = installer.createSession(params);
            try (PackageInstaller.Session session = installer.openSession(sessionId);
                 InputStream input = new FileInputStream(apk);
                 OutputStream output = session.openWrite("world-lab.apk", 0, apk.length())) {
                byte[] buffer = new byte[64 * 1024];
                int count;
                while ((count = input.read(buffer)) != -1) output.write(buffer, 0, count);
                session.fsync(output);
                android.content.pm.PackageInfo archiveInfo = getPackageManager().getPackageArchiveInfo(
                    apk.getAbsolutePath(), Build.VERSION.SDK_INT >= 28
                        ? android.content.pm.PackageManager.GET_SIGNING_CERTIFICATES
                        : android.content.pm.PackageManager.GET_SIGNATURES);
                if (archiveInfo == null) throw new SecurityException("Bundled APK metadata could not be read.");
                long archiveVersion = Build.VERSION.SDK_INT >= 28
                    ? archiveInfo.getLongVersionCode() : archiveInfo.versionCode;
                Intent callback = new Intent(this, InstallStatusReceiver.class);
                callback.setAction(getPackageName() + ".WORLD_LAB_INSTALL_STATUS");
                callback.putExtra("worldlab.expected.package", gamePackage);
                callback.putExtra("worldlab.expected.versionCode", archiveVersion);
                callback.putExtra("worldlab.expected.versionName", archiveInfo.versionName);
                callback.putExtra("worldlab.expected.signer",
                    WorldLabUpdateInstaller.normalizeFingerprint(getString(R.string.world_lab_apk_signer_sha256)));
                int flags = PendingIntent.FLAG_UPDATE_CURRENT;
                if (Build.VERSION.SDK_INT >= 31) flags |= PendingIntent.FLAG_MUTABLE;
                PendingIntent pending = PendingIntent.getBroadcast(this, sessionId, callback, flags);
                session.commit(pending.getIntentSender());
            }
            setStatus("APK verified and submitted. Complete Android's installation confirmation.");
        } catch (Exception error) {
            setStatus("Installation could not start: " + safeMessage(error));
        } finally {
            busy = false;
            //noinspection ResultOfMethodCallIgnored
            apk.delete();
        }
    }

    private void checkForUpdates() {
        if (busy) return;
        busy = true;
        setStatus("Checking the official World Lab release and verifying its publisher signature…");
        new Thread(() -> {
            WorldLabUpdateManifest result = null;
            Exception failure = null;
            try {
                result = WorldLabUpdateChecker.checkForUpdate(getApplicationContext(), updateConfig());
            } catch (Exception error) {
                failure = error;
            }
            WorldLabUpdateManifest update = result;
            Exception problem = failure;
            runOnUiThread(() -> {
                busy = false;
                if (problem != null) {
                    availableUpdate = null;
                    if (downloadButton != null) downloadButton.setEnabled(false);
                    setStatus("Update check failed: " + safeMessage(problem));
                } else if (update == null) {
                    availableUpdate = null;
                    if (downloadButton != null) downloadButton.setEnabled(false);
                    setStatus("World Lab is up to date. No newer signed release is available.");
                } else {
                    availableUpdate = update;
                    if (downloadButton != null) downloadButton.setEnabled(true);
                    setStatus("Verified update " + update.versionName + " is available. Download and verify it before installation.");
                }
            });
        }, "world-lab-update-check").start();
    }

    private void downloadAndInstallUpdate() {
        if (busy || availableUpdate == null) return;
        if (Build.VERSION.SDK_INT >= 26 && !getPackageManager().canRequestPackageInstalls()) {
            requestInstallPermission();
            return;
        }
        WorldLabUpdateManifest update = availableUpdate;
        busy = true;
        if (downloadButton != null) downloadButton.setEnabled(false);
        setStatus("Downloading the signed World Lab update…");
        new Thread(() -> {
            File staged = null;
            try {
                staged = WorldLabUpdateInstaller.downloadAndVerify(getApplicationContext(), update,
                    getString(R.string.world_lab_apk_signer_sha256),
                    new WorldLabUpdateInstaller.ProgressListener() {
                        @Override public void onProgress(String stage, int percent, long completed, long total) {
                            runOnUiThread(() -> setStatus(percent >= 0
                                ? stage + ": " + percent + "% (" + completed + " / " + total + " bytes)"
                                : stage + "…"));
                        }
                    });
                WorldLabUpdateInstaller.submitVerifiedUpdate(getApplicationContext(), staged, update,
                    getString(R.string.world_lab_apk_signer_sha256));
                runOnUiThread(() -> setStatus("Verified update submitted. Complete Android's installation confirmation."));
            } catch (Exception error) {
                runOnUiThread(() -> setStatus("Update download or installation failed: " + safeMessage(error)));
            } finally {
                if (staged != null && staged.exists()) {
                    //noinspection ResultOfMethodCallIgnored
                    staged.delete();
                }
                runOnUiThread(() -> {
                    busy = false;
                    if (downloadButton != null) downloadButton.setEnabled(availableUpdate != null);
                });
            }
        }, "world-lab-update-download").start();
    }

    private WorldLabUpdateChecker.Config updateConfig() {
        return new WorldLabUpdateChecker.Config(
            getString(R.string.world_lab_release_api_url),
            getString(R.string.world_lab_manifest_asset_name),
            getString(R.string.world_lab_manifest_public_key),
            getString(R.string.world_lab_manifest_key_id),
            getString(R.string.world_lab_update_channel),
            getString(R.string.world_lab_update_game_package),
            getString(R.string.world_lab_release_path_prefix));
    }

    private void requestInstallPermission() {
        setStatus("Android requires permission for this installer to request package installation. Enable it in settings, return here, then tap the action again.");
        Intent settings = new Intent(android.provider.Settings.ACTION_MANAGE_UNKNOWN_APP_SOURCES,
            Uri.parse("package:" + getPackageName()));
        startActivityForResult(settings, REQUEST_UNKNOWN_SOURCES);
    }

    @Override protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == REQUEST_UNKNOWN_SOURCES) {
            if (Build.VERSION.SDK_INT < 26 || getPackageManager().canRequestPackageInstalls()) {
                setStatus("Android install permission is available. Tap the required install action to continue.");
            } else {
                setStatus("Install permission was not enabled. No package was installed.");
            }
        }
    }

    private void refreshInstalledVersion() {
        if (installedVersion == null) return;
        String packageName = getString(R.string.world_lab_game_package).trim();
        if (packageName.isEmpty()) {
            installedVersion.setText("Production package ID not configured.");
            return;
        }
        try {
            android.content.pm.PackageInfo info;
            if (Build.VERSION.SDK_INT >= 33) {
                info = getPackageManager().getPackageInfo(packageName,
                    android.content.pm.PackageManager.PackageInfoFlags.of(0));
            } else {
                //noinspection deprecation
                info = getPackageManager().getPackageInfo(packageName, 0);
            }
            long code = Build.VERSION.SDK_INT >= 28 ? info.getLongVersionCode() : info.versionCode;
            installedVersion.setText(info.versionName + " (code " + code + ")");
        } catch (android.content.pm.PackageManager.NameNotFoundException notInstalled) {
            installedVersion.setText("Not installed");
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

    private void card(LinearLayout parent, String heading, String value) {
        LinearLayout panel = new LinearLayout(this);
        panel.setOrientation(LinearLayout.VERTICAL);
        panel.setPadding(dp(14), dp(12), dp(14), dp(12));
        panel.setBackgroundColor(0xFF202B35);
        TextView label = text(heading, 10, 0xFF9BA8B4, true);
        TextView body = text(value, 14, 0xFFE4EAF0, false);
        body.setPadding(0, dp(7), 0, 0);
        panel.addView(label);
        panel.addView(body);
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(-1, -2);
        params.bottomMargin = dp(12);
        parent.addView(panel, params);
    }

    private void addButton(LinearLayout parent, Button button) {
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(-1, dp(54));
        params.bottomMargin = dp(8);
        parent.addView(button, params);
    }

    private Button button(String label, boolean primary) {
        Button button = new Button(this);
        button.setText(label);
        button.setAllCaps(false);
        button.setTextSize(15);
        button.setTextColor(primary ? 0xFF111820 : 0xFF8ED6A2);
        button.setBackgroundTintList(android.content.res.ColorStateList.valueOf(
            primary ? 0xFF8ED6A2 : 0xFF26343F));
        button.setMinHeight(dp(48));
        return button;
    }

    private TextView text(String value, int size, int color, boolean bold) {
        TextView view = new TextView(this);
        view.setText(value);
        view.setTextSize(size);
        view.setTextColor(color);
        if (bold) view.setTypeface(android.graphics.Typeface.create("sans-serif-medium",
            android.graphics.Typeface.BOLD));
        return view;
    }

    private void setStatus(String value) {
        saveStatus(value);
        runOnUiThread(() -> {
            if (status != null) status.setText(value);
        });
    }

    private void saveStatus(String value) {
        getSharedPreferences(PREFS, MODE_PRIVATE).edit().putString("status", value).apply();
    }

    private void showSavedStatus() {
        if (status == null) return;
        String fallback = getString(R.string.world_lab_update_game_package).trim().isEmpty()
            ? "Bundled installer ready. Remote updates remain disabled until the production game package ID is approved and configured."
            : "Ready. APK identity and integrity checks run before installation.";
        status.setText(getSharedPreferences(PREFS, MODE_PRIVATE).getString("status", fallback));
    }

    private String safeMessage(Exception error) {
        return error.getMessage() == null ? error.getClass().getSimpleName() : error.getMessage();
    }

    private int dp(int value) {
        return Math.round(value * getResources().getDisplayMetrics().density);
    }
}
