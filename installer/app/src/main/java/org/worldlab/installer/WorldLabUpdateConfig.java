package org.worldlab.installer;

/** Public trust configuration for signed World Lab combined updates. */
public final class WorldLabUpdateConfig {
    private WorldLabUpdateConfig() { }
    public static final String GAME_PACKAGE = "org.worldlab.aisim";
    public static final String INSTALLER_PACKAGE = "org.worldlab.aisim.installer";
    public static final String RELEASE_API =
        "https://api.github.com/repos/PeareMichael/Pocket-Dude/releases/latest";
    public static final String MANIFEST_ASSET = "world-lab-update.json";
    public static final String KEY_ID = "worldlab-android-keystore-v1";
    public static final String CHANNEL = "stable";
    public static final int MANIFEST_SCHEMA_VERSION = 2;
    // SHA-256 of the existing World Lab release certificate. Never rotate this implicitly.
    public static final String APK_SIGNER_SHA256 = "fffd658983c2149b881b69cd065324ef263664794d33c356ab1f56536876dfad";
}
