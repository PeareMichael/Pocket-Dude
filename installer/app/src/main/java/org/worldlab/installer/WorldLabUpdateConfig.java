package org.worldlab.installer;

/** World Lab release trust configuration. Public values only; never store private keys here. */
public final class WorldLabUpdateConfig {
    private WorldLabUpdateConfig() { }

    public static final String GAME_PACKAGE = "org.worldlab.aisim";
    public static final String RELEASE_API =
        "https://api.github.com/repos/PeareMichael/Pocket-Dude/releases/latest";
    public static final String MANIFEST_ASSET = "world-lab-update.json";
    public static final String KEY_ID = "worldlab-update-publisher-v1";
    public static final String CHANNEL = "stable";

    // Deliberately empty until the dedicated World Lab publisher public key is provisioned.
    // The verifier fails closed while this value is unset.
    public static final String PUBLISHER_PUBLIC_KEY_BASE64 = "";

    // SHA-256 of the dedicated World Lab APK signing certificate; set before a real install/update.
    public static final String APK_SIGNER_SHA256 = "";
}
