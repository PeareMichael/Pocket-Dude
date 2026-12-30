package org.worldlab.installer;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.view.Gravity;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public final class MainActivity extends Activity {
    private static final int REQUEST_UNKNOWN_SOURCES = 4107;
    private TextView status;
    private Button installButton;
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
        description.setText("Install World Lab or check for a verified update. Android will ask you to confirm every installation.");
        description.setTextColor(0xFFB8C3CC);
        description.setTextSize(16);
        description.setPadding(0, 0, 0, dp(24));
        root.addView(description);

        status = new TextView(this);
        status.setText("Ready. Check the official World Lab release feed for a signed update.");
        status.setTextColor(0xFFE4EAF0);
        status.setTextSize(14);
        status.setPadding(dp(14), dp(14), dp(14), dp(14));
        status.setBackgroundColor(0xFF202B35);
        root.addView(status);

        Button check = new Button(this);
        check.setText("Check for updates");
        check.setAllCaps(false);
        check.setOnClickListener(v -> checkForUpdate());
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, dp(56));
        params.topMargin = dp(24);
        root.addView(check, params);

        installButton = new Button(this);
        installButton.setText("Install World Lab update");
        installButton.setAllCaps(false);
        installButton.setEnabled(false);
        installButton.setOnClickListener(v -> installCandidate());
        params = new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, dp(56));
        params.topMargin = dp(12);
        root.addView(installButton, params);

        TextView note = new TextView(this);
        note.setText("Updates are checked against a signed manifest, APK digest and package identity. Existing installations must also retain their signing certificate. No silent installation is performed.");
        note.setTextColor(0xFF9BA8B4);
        note.setTextSize(12);
        note.setPadding(0, dp(18), 0, 0);
        root.addView(note);

        setContentView(root);
    }

    private void checkForUpdate() {
        candidate = null;
        installButton.setEnabled(false);
        status.setText("Checking the official World Lab release feed…");
        new Thread(() -> {
            try {
                WorldLabUpdateManifest result = WorldLabUpdateService.checkForUpdate(getApplicationContext());
                runOnUiThread(() -> {
                    candidate = result;
                    if (result == null) {
                        status.setText("No newer World Lab release is available.");
                    } else {
                        status.setText("Verified update found: " + result.versionName
                                + " (version " + result.versionCode + ").");
                        installButton.setText("Install World Lab " + result.versionName);
                        installButton.setEnabled(true);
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
        installButton.setEnabled(false);
        status.setText("Downloading and verifying the World Lab APK…");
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
                    installButton.setEnabled(candidate != null);
                });
            }
        }, "world-lab-update-install").start();
    }

    @Override protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == REQUEST_UNKNOWN_SOURCES) {
            if (Build.VERSION.SDK_INT < 26 || getPackageManager().canRequestPackageInstalls()) {
                status.setText("Install permission is ready. Tap Install to continue.");
            } else {
                status.setText("Install permission was not enabled. No changes were made.");
            }
        }
    }

    private int dp(int value) {
        return Math.round(value * getResources().getDisplayMetrics().density);
    }
}
