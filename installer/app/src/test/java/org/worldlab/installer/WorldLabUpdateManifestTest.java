package org.worldlab.installer;

import static org.junit.Assert.*;

import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.Signature;
import java.util.Base64;

import org.json.JSONObject;
import org.junit.BeforeClass;
import org.junit.Test;

public final class WorldLabUpdateManifestTest {
    private static KeyPair publisher;
    private static final String PACKAGE = "org.worldlab.aisim";
    private static final String KEY_ID = "worldlab-test-1";
    private static final String CHANNEL = "stable";
    private static final String PREFIX = "/PeareMichael/Pocket-Dude/releases/download/";

    @BeforeClass public static void makeTestKey() throws Exception {
        KeyPairGenerator generator = KeyPairGenerator.getInstance("RSA");
        generator.initialize(2048);
        publisher = generator.generateKeyPair();
    }

    private static String publicKey() {
        return Base64.getEncoder().encodeToString(publisher.getPublic().getEncoded());
    }

    private static String signedManifest(String packageName, Object versionCode, String url,
            String digest) throws Exception {
        String canonical = WorldLabUpdateManifest.canonicalPayload(1, KEY_ID, CHANNEL,
            packageName, ((Number) versionCode).longValue(), "1.0.1",
            url, digest);
        Signature signer = Signature.getInstance("SHA256withRSA");
        signer.initSign(publisher.getPrivate());
        signer.update(canonical.getBytes(StandardCharsets.UTF_8));
        String signature = Base64.getEncoder().encodeToString(signer.sign());
        return new JSONObject()
            .put("schemaVersion", 1)
            .put("keyId", KEY_ID)
            .put("channel", CHANNEL)
            .put("packageName", packageName)
            .put("versionCode", versionCode)
            .put("versionName", "1.0.1")
            .put("apkUrl", url)
            .put("sha256", digest)
            .put("signature", signature)
            .toString();
    }

    private static String validJson() throws Exception {
        return signedManifest(PACKAGE, 2,
            "https://github.com/PeareMichael/Pocket-Dude/releases/download/v1.0.1/world-lab.apk",
            "a".repeat(64));
    }

    private static WorldLabUpdateManifest parse(String json) throws Exception {
        return WorldLabUpdateManifest.parseAndVerify(json, publicKey(), KEY_ID, CHANNEL, PACKAGE, PREFIX);
    }

    @Test public void acceptsValidSignedManifest() throws Exception {
        WorldLabUpdateManifest value = parse(validJson());
        assertEquals(PACKAGE, value.packageName);
        assertEquals(2L, value.versionCode);
        assertTrue(value.isNewerThan(1L));
        assertFalse(value.isNewerThan(2L));
    }

    @Test public void rejectsMissingOrUnconfiguredTrustInputs() throws Exception {
        assertThrows(java.security.GeneralSecurityException.class,
            () -> WorldLabUpdateManifest.parseAndVerify(validJson(), "", KEY_ID, CHANNEL, PACKAGE, PREFIX));
        JSONObject missing = new JSONObject(validJson());
        missing.remove("keyId");
        assertThrows(Exception.class, () -> parse(missing.toString()));
    }

    @Test public void rejectsUnknownFieldsAndWrongIdentity() throws Exception {
        JSONObject extra = new JSONObject(validJson()).put("extra", true);
        assertThrows(java.security.GeneralSecurityException.class, () -> parse(extra.toString()));
        assertThrows(java.security.GeneralSecurityException.class,
            () -> parse(signedManifest("com.other.app", 2,
                "https://github.com/PeareMichael/Pocket-Dude/releases/download/v1.0.1/world-lab.apk",
                "a".repeat(64))));
    }

    @Test public void rejectsWrongChannelAndKeyId() throws Exception {
        JSONObject wrongChannel = new JSONObject(validJson()).put("channel", "beta");
        assertThrows(java.security.GeneralSecurityException.class, () -> parse(wrongChannel.toString()));
        JSONObject wrongKey = new JSONObject(validJson()).put("keyId", "other-key");
        assertThrows(java.security.GeneralSecurityException.class, () -> parse(wrongKey.toString()));
    }

    @Test public void rejectsTamperedSignatureAndUntrustedUrl() throws Exception {
        JSONObject tampered = new JSONObject(validJson()).put("versionName", "1.0.2");
        assertThrows(java.security.GeneralSecurityException.class, () -> parse(tampered.toString()));
        String wrongUrl = signedManifest(PACKAGE, 2, "https://example.com/world-lab.apk", "a".repeat(64));
        assertThrows(java.security.GeneralSecurityException.class, () -> parse(wrongUrl));
    }

    @Test public void rejectsNonIntegerVersionAndWeakPublisherKey() throws Exception {
        String fractional = signedManifest(PACKAGE, 2.5,
            "https://github.com/PeareMichael/Pocket-Dude/releases/download/v1.0.1/world-lab.apk",
            "a".repeat(64));
        assertThrows(java.security.GeneralSecurityException.class, () -> parse(fractional));
        KeyPairGenerator weak = KeyPairGenerator.getInstance("RSA");
        weak.initialize(1024);
        String weakKey = Base64.getEncoder().encodeToString(weak.generateKeyPair().getPublic().getEncoded());
        assertThrows(java.security.GeneralSecurityException.class,
            () -> WorldLabUpdateManifest.parseAndVerify(validJson(), weakKey, KEY_ID, CHANNEL, PACKAGE, PREFIX));
    }

    @Test public void verifiesApkDigest() throws Exception {
        byte[] bytes = "apk bytes".getBytes(StandardCharsets.UTF_8);
        java.security.MessageDigest digest = java.security.MessageDigest.getInstance("SHA-256");
        StringBuilder hex = new StringBuilder();
        for (byte value : digest.digest(bytes)) hex.append(String.format("%02x", value & 0xff));
        String json = signedManifest(PACKAGE, 2,
            "https://github.com/PeareMichael/Pocket-Dude/releases/download/v1.0.1/world-lab.apk",
            hex.toString());
        assertTrue(parse(json).verifyApkDigest(new ByteArrayInputStream(bytes)));
    }
}
