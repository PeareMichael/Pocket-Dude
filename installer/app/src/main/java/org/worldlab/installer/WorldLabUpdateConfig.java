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

    // Owner-approved reuse of the existing SYNTAX RSA update-manifest signing identity.
    public static final String PUBLISHER_PUBLIC_KEY_BASE64 = "MIIBojANBgkqhkiG9w0BAQEFAAOCAY8AMIIBigKCAYEAtQiDrcS4/jYnMAZNhUIK6e1jEVlVAQzcOWkOUP3/M/EkgrDl77Xgb5l+QKgI5EOcheCWJiK6j+opciziS32JmgRMkfQW0riLEV+74hIYNqjyu9qMnJvN6syNflux7EQ+q/F7Tm83EnPS2mHS7VTSNtfb1KubYt1qcSI0+wKjWcnKMdA1LG5AVhAht366wOJAIe/WeqkVQb6asUYmetIPiRXismUB6b2dfHV/398zal6vM/pgaYQL+0W6qQFjf+G7S7IH4JjWdDs6nxVeAmRjaakQ9GQp6ufMn7au4bi86WPAf8FHWZMv6b3kJsg6J9Fz6oQ0kSsMD5+lFEamA36mZkpj2rbJ8dno2/ek8tK3NMQfMRpbnpqB66zXes6NybLnx52hUGklETclSpW+Z1RXn4GA2MbCuyjR5JLIH7NOP4nDxn1W4xZKHPGoCZL4U/9BdDRNjNgGZYKEYbfcJefNsH43Y22VyVEdhuSHBePdLg1rY6ylIkl50cNF99KqjbD9AgMBAAE=";

    // Owner-approved reuse of the existing SYNTAX Android signing certificate.
    public static final String APK_SIGNER_SHA256 = "0327c16ddfe94a05f8d907cb51522edb02b112efb5480c11eeefeb0817e4d3bc";
}
