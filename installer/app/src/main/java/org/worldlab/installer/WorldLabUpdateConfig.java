package org.worldlab.installer;

/** World Lab release trust configuration. Public values only; never store private keys. */
public final class WorldLabUpdateConfig {
    private WorldLabUpdateConfig() { }

    public static final String GAME_PACKAGE = "org.worldlab.aisim";
    public static final String RELEASE_API =
        "https://api.github.com/repos/PeareMichael/Pocket-Dude/releases?per_page=20";
    public static final String MANIFEST_ASSET = "world-lab-update.json";
    public static final String KEY_ID = "worldlab-android-keystore-v1";
    public static final String CHANNEL = "stable";

    // SHA-256 fingerprint of the existing World Lab Android release certificate.
    // The same pinned certificate authenticates both the installed APK and update manifest.
    public static final String APK_SIGNER_SHA256 = "fffd658983c2149b881b69cd065324ef263664794d33c356ab1f56536876dfad";
}
