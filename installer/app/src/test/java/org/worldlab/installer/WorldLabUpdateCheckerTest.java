package org.worldlab.installer;

import static org.junit.Assert.*;

import org.junit.Test;

public final class WorldLabUpdateCheckerTest {
    private static final String PREFIX = "/PeareMichael/Pocket-Dude/releases/download/";

    private static WorldLabUpdateChecker.Config validConfig() {
        return new WorldLabUpdateChecker.Config(
            "https://api.github.com/repos/PeareMichael/Pocket-Dude/releases/latest",
            "world-lab-update.json",
            "cHVibGljLWtleS1wbGFjZWhvbGRlcg==",
            "worldlab-key-1",
            "stable",
            "org.worldlab.aisim",
            PREFIX);
    }

    @Test public void acceptsOnlyTrustedHttpsHostsAndPorts() {
        assertTrue(WorldLabUpdateChecker.isTrustedUrl(
            "https://api.github.com/repos/owner/repo/releases/latest", true));
        assertFalse(WorldLabUpdateChecker.isTrustedUrl(
            "https://github.com/owner/repo/releases/latest", true));
        assertTrue(WorldLabUpdateChecker.isTrustedUrl(
            "https://github.com/owner/repo/releases/download/v1/app.apk", false));
        assertTrue(WorldLabUpdateChecker.isTrustedUrl(
            "https://release-assets.githubusercontent.com/asset", false));
        assertTrue(WorldLabUpdateChecker.isTrustedUrl(
            "https://objects.githubusercontent.com/asset", false));
        assertFalse(WorldLabUpdateChecker.isTrustedUrl(
            "http://github.com/owner/repo/file", false));
        assertFalse(WorldLabUpdateChecker.isTrustedUrl(
            "https://github.com.evil.example/owner/repo/file", false));
        assertFalse(WorldLabUpdateChecker.isTrustedUrl(
            "https://user@github.com/owner/repo/file", false));
        assertFalse(WorldLabUpdateChecker.isTrustedUrl(
            "https://github.com:8443/owner/repo/file", false));
    }

    @Test public void validatesConfiguredLatestReleaseEndpoint() throws Exception {
        WorldLabUpdateChecker.validateConfig(validConfig());
        WorldLabUpdateChecker.Config insecure = new WorldLabUpdateChecker.Config(
            "http://api.github.com/repos/PeareMichael/Pocket-Dude/releases/latest",
            "world-lab-update.json", "cHVibGljLWtleS1wbGFjZWhvbGRlcg==",
            "worldlab-key-1", "stable", "org.worldlab.aisim", PREFIX);
        assertThrows(java.security.GeneralSecurityException.class,
            () -> WorldLabUpdateChecker.validateConfig(insecure));
        assertThrows(java.security.GeneralSecurityException.class,
            () -> WorldLabUpdateChecker.validateConfig(null));
        WorldLabUpdateChecker.Config mismatchedRepository = new WorldLabUpdateChecker.Config(
            "https://api.github.com/repos/another-owner/another-repo/releases/latest",
            "world-lab-update.json", "cHVibGljLWtleS1wbGFjZWhvbGRlcg==",
            "worldlab-key-1", "stable", "org.worldlab.aisim", PREFIX);
        assertThrows(java.security.GeneralSecurityException.class,
            () -> WorldLabUpdateChecker.validateConfig(mismatchedRepository));
    }

    @Test public void normalizesOnlyAValidSha256SignerFingerprint() {
        assertEquals("0327c16ddfe94a05f8d907cb51522edb02b112efb5480c11eeefeb0817e4d3bc",
            WorldLabUpdateInstaller.normalizeFingerprint(
                "03:27:C1:6D:DF:E9:4A:05:F8:D9:07:CB:51:52:2E:DB:02:B1:12:EF:B5:48:0C:11:EE:EF:EB:08:17:E4:D3:BC"));
        assertNull(WorldLabUpdateInstaller.normalizeFingerprint("not-a-fingerprint"));
        assertNull(WorldLabUpdateInstaller.normalizeFingerprint(null));
    }

    @Test public void validatesManifestAssetPathAndExactName() throws Exception {
        WorldLabUpdateChecker.validateManifestAssetUrl(
            "https://github.com/PeareMichael/Pocket-Dude/releases/download/v1.0/world-lab-update.json",
            PREFIX, "world-lab-update.json");
        assertThrows(java.security.GeneralSecurityException.class,
            () -> WorldLabUpdateChecker.validateManifestAssetUrl(
                "https://github.com/PeareMichael/Pocket-Dude/releases/download/v1.0/other.json",
                PREFIX, "world-lab-update.json"));
        assertThrows(java.security.GeneralSecurityException.class,
            () -> WorldLabUpdateChecker.validateManifestAssetUrl(
                "https://evil.example/PeareMichael/Pocket-Dude/releases/download/v1.0/world-lab-update.json",
                PREFIX, "world-lab-update.json"));
        assertThrows(java.security.GeneralSecurityException.class,
            () -> WorldLabUpdateChecker.validateManifestAssetUrl(
                "https://github.com/PeareMichael/Pocket-Dude/releases/download/v1.0/world-lab-update.json?next=1",
                PREFIX, "world-lab-update.json"));
    }
}
