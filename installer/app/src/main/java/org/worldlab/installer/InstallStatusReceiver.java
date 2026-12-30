package org.worldlab.installer;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.PackageInstaller;
import android.os.Build;

public final class InstallStatusReceiver extends BroadcastReceiver {
    @Override public void onReceive(Context context, Intent intent) {
        int status = intent.getIntExtra(PackageInstaller.EXTRA_STATUS,
            PackageInstaller.STATUS_FAILURE);
        String message;
        if (status == PackageInstaller.STATUS_PENDING_USER_ACTION) {
            Intent confirmation;
            if (Build.VERSION.SDK_INT >= 33) {
                confirmation = intent.getParcelableExtra(Intent.EXTRA_INTENT, Intent.class);
            } else {
                //noinspection deprecation
                confirmation = intent.getParcelableExtra(Intent.EXTRA_INTENT);
            }
            if (confirmation != null) {
                confirmation.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                context.startActivity(confirmation);
            }
            message = "Android is waiting for your installation confirmation.";
        } else if (status == PackageInstaller.STATUS_SUCCESS) {
            message = verifyInstalledPackage(context, intent);
        } else {
            String detail = intent.getStringExtra(PackageInstaller.EXTRA_STATUS_MESSAGE);
            message = "Android installation failed (" + status + "): "
                + (detail == null ? "No additional details." : detail);
        }
        context.getSharedPreferences("worldlab_installer", Context.MODE_PRIVATE)
            .edit().putString("status", message).apply();
    }

    private String verifyInstalledPackage(Context context, Intent result) {
        String packageName = result.getStringExtra("worldlab.expected.package");
        String versionName = result.getStringExtra("worldlab.expected.versionName");
        long versionCode = result.getLongExtra("worldlab.expected.versionCode", 0L);
        String expectedSigner = WorldLabUpdateInstaller.normalizeFingerprint(
            result.getStringExtra("worldlab.expected.signer"));
        if (packageName == null || packageName.trim().isEmpty()
                || versionName == null || versionCode <= 0L || expectedSigner == null) {
            return "Android reports installation success, but post-install verification data is incomplete.";
        }
        try {
            PackageInfo installed;
            int flags = Build.VERSION.SDK_INT >= 28
                ? PackageManager.GET_SIGNING_CERTIFICATES : PackageManager.GET_SIGNATURES;
            if (Build.VERSION.SDK_INT >= 33) {
                installed = context.getPackageManager().getPackageInfo(packageName,
                    PackageManager.PackageInfoFlags.of(flags));
            } else {
                //noinspection deprecation
                installed = context.getPackageManager().getPackageInfo(packageName, flags);
            }
            long installedCode = Build.VERSION.SDK_INT >= 28
                ? installed.getLongVersionCode() : installed.versionCode;
            String installedSigner = WorldLabUpdateInstaller.singleSignerFingerprint(installed);
            if (installedCode == versionCode && versionName.equals(installed.versionName)
                    && expectedSigner.equals(installedSigner)) {
                return "World Lab installed and post-install verified: " + versionName
                    + " (code " + versionCode + ").";
            }
            return "Android reports installation success, but post-install verification did not match the expected World Lab package, version or signer.";
        } catch (PackageManager.NameNotFoundException error) {
            return "Android reports installation success, but the World Lab package could not be found for verification.";
        } catch (Exception error) {
            return "Android reports installation success, but post-install verification failed: "
                + (error.getMessage() == null ? error.getClass().getSimpleName() : error.getMessage());
        }
    }
}
