package org.worldlab.installer;

import static org.junit.Assert.*;

import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.Signature;
import java.util.Base64;

import org.json.JSONObject;
import org.junit.Test;

public final class WorldLabUpdateManifestTest {
    private static final String APK_URL =
            "https://github.com/PeareMichael/Pocket-Dude/releases/download/v0.2.1/world-lab.apk";
    private static final String DIGEST = "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa";

    @Test public void acceptsValidSignedWorldLabManifest() throws Exception {
        KeyPair pair = keyPair();
        String json = signedManifest(pair, APK_URL, DIGEST);
        WorldLabUpdateManifest manifest = WorldLabUpdateManifest.parseAndVerify(
                json, Base64.getEncoder().encodeToString(pair.getPublic().getEncoded()));
        assertEquals(WorldLabUpdateConfig.GAME_PACKAGE, manifest.packageName);
        assertEquals(2L, manifest.versionCode);
        assertEquals("0.2.1", manifest.versionName);
    }

    @Test public void rejectsTamperedManifestSignature() throws Exception {
        KeyPair pair = keyPair();
        String json = signedManifest(pair, APK_URL, DIGEST).replace("0.2.1", "0.2.2");
        try {
            WorldLabUpdateManifest.parseAndVerify(json,
                    Base64.getEncoder().encodeToString(pair.getPublic().getEncoded()));
            fail("Tampered manifest must be rejected");
        } catch (java.security.GeneralSecurityException expected) {
            assertTrue(expected.getMessage().contains("signature"));
        }
    }

    @Test public void rejectsUntrustedReleaseHost() throws Exception {
        try {
            WorldLabUpdateManifest.validateReleaseAssetUrl(
                    "https://example.com/PeareMichael/Pocket-Dude/releases/download/v0.2.1/world-lab.apk");
            fail("Untrusted release host must be rejected");
        } catch (java.security.GeneralSecurityException expected) {
            assertTrue(expected.getMessage().contains("official World Lab"));
        }
    }

package org.worldlab.installer;

import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.util.Locale;

/** Verifies the APK signer independently from the release-manifest publisher key. */
public final class WorldLabSignerVerifier {
    private WorldLabSignerVerifier() { }

    public static void verify(byte[][] signers, String expectedFingerprint) throws GeneralSecurityException {
        if (signers == null || signers.length != 1 || signers[0] == null || signers[0].length == 0) {
            throw new GeneralSecurityException("World Lab APK must have exactly one signing certificate.");
        }
        String expected = expectedFingerprint == null ? "" : expectedFingerprint.trim().toLowerCase(Locale.US);
        if (!expected.matches("[0-9a-f]{64}")) {
            throw new GeneralSecurityException("World Lab APK signing-certificate fingerprint has not been configured.");
        }
        byte[] digest = MessageDigest.getInstance("SHA-256").digest(signers[0]);
        StringBuilder actual = new StringBuilder(64);
        for (byte value : digest) actual.append(String.format(Locale.US, "%02x", value & 0xff));
        if (!expected.contentEquals(actual)) {
            throw new GeneralSecurityException("Downloaded APK signing certificate does not match the pinned World Lab signer.");
        }
    }
}
    private static KeyPair keyPair() throws Exception {
        KeyPairGenerator generator = KeyPairGenerator.getInstance("RSA");
        generator.initialize(2048);
        return generator.generateKeyPair();
    }

    private static String signedManifest(KeyPair pair, String apkUrl, String digest) throws Exception {
        String payload = WorldLabUpdateManifest.canonicalPayload(1,
                WorldLabUpdateConfig.KEY_ID, WorldLabUpdateConfig.CHANNEL,
                WorldLabUpdateConfig.GAME_PACKAGE, 2L, "0.2.1", apkUrl, digest);
        Signature signer = Signature.getInstance("SHA256withRSA");
        signer.initSign(pair.getPrivate());
        signer.update(payload.getBytes(java.nio.charset.StandardCharsets.UTF_8));
        JSONObject object = new JSONObject();
        object.put("schemaVersion", 1);
        object.put("keyId", WorldLabUpdateConfig.KEY_ID);
        object.put("channel", WorldLabUpdateConfig.CHANNEL);
        object.put("packageName", WorldLabUpdateConfig.GAME_PACKAGE);
        object.put("versionCode", 2);
        object.put("versionName", "0.2.1");
        object.put("apkUrl", apkUrl);
        object.put("sha256", digest);
        object.put("signature", Base64.getEncoder().encodeToString(signer.sign()));
        return object.toString();
    }
}
