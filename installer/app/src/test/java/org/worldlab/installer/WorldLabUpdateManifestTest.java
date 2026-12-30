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
            "https://github.com/PeareMichael/Pocket-Dude/releases/download/v0.2.1/world-lab-generation-two.apk";
    private static final String DIGEST = "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa";

    @Test public void acceptsValidRsaSignedWorldLabManifest() throws Exception {
        KeyPair pair = keyPair();
        String json = signedManifest(pair, APK_URL, DIGEST);
        WorldLabUpdateManifest manifest = WorldLabUpdateManifest.parseAndVerify(json, pair.getPublic());
        assertEquals(WorldLabUpdateConfig.GAME_PACKAGE, manifest.packageName);
        assertEquals(2L, manifest.versionCode);
        assertEquals("0.2.1", manifest.versionName);
    }

    @Test public void rejectsTamperedManifestSignature() throws Exception {
        KeyPair pair = keyPair();
        String json = signedManifest(pair, APK_URL, DIGEST).replace("0.2.1", "0.2.2");
        try {
            WorldLabUpdateManifest.parseAndVerify(json, pair.getPublic());
            fail("Tampered manifest must be rejected");
        } catch (java.security.GeneralSecurityException expected) {
            assertTrue(expected.getMessage().contains("signature"));
        }
    }

    @Test public void rejectsManifestSignedByDifferentCertificateKey() throws Exception {
        KeyPair signer = keyPair();
        KeyPair trusted = keyPair();
        try {
            WorldLabUpdateManifest.parseAndVerify(signedManifest(signer, APK_URL, DIGEST), trusted.getPublic());
            fail("Manifest signed by an untrusted key must be rejected");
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

    @Test public void acceptsPinnedSingleApkSigner() throws Exception {
        byte[] certificate = "world-lab-test-certificate".getBytes(java.nio.charset.StandardCharsets.UTF_8);
        java.security.MessageDigest digest = java.security.MessageDigest.getInstance("SHA-256");
        StringBuilder fingerprint = new StringBuilder(64);
        for (byte value : digest.digest(certificate)) {
            fingerprint.append(String.format(java.util.Locale.US, "%02x", value & 0xff));
        }
        WorldLabSignerVerifier.verify(new byte[][] {certificate}, fingerprint.toString());
    }

    @Test public void rejectsMissingOrMismatchedApkSignerPin() throws Exception {
        byte[][] certificate = new byte[][] {
                "test".getBytes(java.nio.charset.StandardCharsets.UTF_8)
        };
        try {
            WorldLabSignerVerifier.verify(certificate, "");
            fail("Missing signer pin must fail closed");
        } catch (java.security.GeneralSecurityException expected) {
            assertTrue(expected.getMessage().contains("not been configured"));
        }
        try {
            WorldLabSignerVerifier.verify(certificate, "0".repeat(64));
            fail("Mismatched signer pin must be rejected");
        } catch (java.security.GeneralSecurityException expected) {
            assertTrue(expected.getMessage().contains("does not match"));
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
