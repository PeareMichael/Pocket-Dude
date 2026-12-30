package org.worldlab.installer;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInstaller;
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
            message = "World Lab installed successfully.";
        } else {
            String detail = intent.getStringExtra(PackageInstaller.EXTRA_STATUS_MESSAGE);
            message = "Android installation failed (" + status + "): "
                + (detail == null ? "No additional details." : detail);
        }
        context.getSharedPreferences("worldlab_installer", Context.MODE_PRIVATE)
            .edit().putString("status", message).apply();
    }
}
