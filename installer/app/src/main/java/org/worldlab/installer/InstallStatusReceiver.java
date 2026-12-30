package org.worldlab.installer;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageInstaller;
import android.content.pm.PackageManager;
import android.os.Build;

public final class InstallStatusReceiver extends BroadcastReceiver {
    @Override public void onReceive(Context context, Intent intent) {
        int status = intent.getIntExtra(PackageInstaller.EXTRA_STATUS,
                PackageInstaller.STATUS_FAILURE);
        String message;
        if (status == PackageInstaller.STATUS_PENDING_USER_ACTION) {
            Intent confirmation = intent.getParcelableExtra(Intent.EXTRA_INTENT);
            if (confirmation != null) {
                confirmation.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                context.startActivity(confirmation);
            }
            message = "Android is waiting for your installation confirmation.";
        } else if (status == PackageInstaller.STATUS_SUCCESS) {
            long expectedVersion = intent.getLongExtra("expected_version_code", 0L);
            String expectedName = intent.getStringExtra("expected_version_name");
            try {
                PackageInfo installed = context.getPackageManager()
                        .getPackageInfo(WorldLabUpdateConfig.GAME_PACKAGE, 0);
                long actualVersion = Build.VERSION.SDK_INT >= 28
                        ? installed.getLongVersionCode() : installed.versionCode;
                if (expectedVersion > 0L && actualVersion >= expectedVersion
                        && (expectedName == null || expectedName.equals(installed.versionName))) {
                    message = "World Lab " + installed.versionName + " installed and verified.";
                } else {
                    message = "Android reported installation success, but the installed World Lab version did not match.";
                }
            } catch (PackageManager.NameNotFoundException error) {
                message = "Android reported installation success, but World Lab could not be found for verification.";
            }
        } else {
            String detail = intent.getStringExtra(PackageInstaller.EXTRA_STATUS_MESSAGE);
            message = "Android installation failed (" + status + "): "
                    + (detail == null ? "No additional details." : detail);
        }
        context.getSharedPreferences("worldlab_installer", Context.MODE_PRIVATE)
                .edit().putString("status", message).apply();
    }
}
