package org.worldlab.installer;

/** World Lab release trust configuration. Public values only; never store private keys. */
public final class WorldLabUpdateConfig {
    private WorldLabUpdateConfig() { }

    public static final String GAME_PACKAGE = "org.worldlab.aisim";
    public static final String RELEASE_API =
        "https://api.github.com/repos/PeareMichael/Pocket-Dude/releases/latest";
    public static final String MANIFEST_ASSET = "world-lab-update.json";
    public static final String KEY_ID = "worldlab-update-publisher-v1";
    public static final String CHANNEL = "stable";

    // Public key derived from the owner's existing WorldLab Ed25519 update-signing key.
    public static final String PUBLISHER_PUBLIC_KEY_BASE64 = "MCowBQYDK2VwAyEAGooRyl2RT5prZOR95MdW3lmXbr8USZ4GMf4IrbZzrCo=";

    // SHA-256 fingerprint of the owner's existing WorldLab Android release certificate.
    public static final String APK_SIGNER_SHA256 = "fffd658983c2149b881b69cd065324ef263664794d33c356ab1f56536876dfad";
}
