package org.worldlab.installer;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInstaller;

public final class InstallStatusReceiver extends BroadcastReceiver {
    @Override public void onReceive(Context context, Intent intent) {
        int status = intent.getIntExtra(PackageInstaller.EXTRA_STATUS, PackageInstaller.STATUS_FAILURE);
        if (status == PackageInstaller.STATUS_PENDING_USER_ACTION) {
            Intent confirmation = intent.getParcelableExtra(Intent.EXTRA_INTENT);
            if (confirmation != null) {
                confirmation.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                context.startActivity(confirmation);
            }
            save(context, "Android is waiting for confirmation to install the next verified World Lab component.");
            return;
        }
        if (status == PackageInstaller.STATUS_SUCCESS) {
            String packageName = intent.getStringExtra("package_name");
            long expectedVersion = intent.getLongExtra("expected_version_code", 0L);
            String expectedName = intent.getStringExtra("expected_version_name");
            int expectedIndex = intent.getIntExtra("queue_index", -1);
            try {
                if (packageName == null || expectedVersion <= 0L || expectedName == null || expectedIndex < 0)
                    throw new SecurityException("Install result is missing its expected package/version/queue position.");
                WorldLabUpdateService.onArtifactInstalled(context, packageName, expectedVersion, expectedName, expectedIndex);
                String next = context.getSharedPreferences(WorldLabUpdateService.PREFS, Context.MODE_PRIVATE)
                        .getString("status", null);
                if (next == null || next.isEmpty()) next = packageName + " update installed and version verified.";
                save(context, next);
            } catch (Exception error) {
                WorldLabUpdateService.failQueue(context, "Combined update paused safely: "
                        + (error.getMessage() == null ? error.getClass().getSimpleName() : error.getMessage()));
            }
            return;
        }
        String detail = intent.getStringExtra(PackageInstaller.EXTRA_STATUS_MESSAGE);
        WorldLabUpdateService.failQueue(context, "Android could not install the next World Lab component ("
                + status + "): " + (detail == null ? "No additional details." : detail)
                + " The other installed component was left in place.");
    }

    private static void save(Context context, String value) {
        context.getSharedPreferences(WorldLabUpdateService.PREFS, Context.MODE_PRIVATE)
                .edit().putString("status", value).apply();
    }
}
