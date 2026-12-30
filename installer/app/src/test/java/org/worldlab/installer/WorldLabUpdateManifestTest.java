package org.worldlab.installer;

import static org.junit.Assert.*;

import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.Signature;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;
import org.junit.Test;

public final class WorldLabUpdateManifestTest {
    private static final String WLS_URL =
            "https://github.com/PeareMichael/Pocket-Dude/releases/download/v0.2.1/world-lab-generation-two.apk";
    private static final String WLI_URL =
            "https://github.com/PeareMichael/Pocket-Dude/releases/download/v0.2.1/world-lab-generation-two-installer.apk";
    private static final String DIGEST = "a".repeat(64);
    private static final String PIN = WorldLabUpdateConfig.APK_SIGNER_SHA256;

    @Test public void acceptsSignedManifestContainingExactlyWlsAndWli() throws Exception {
        KeyPair pair = keyPair();
        WorldLabUpdateManifest manifest = WorldLabUpdateManifest.parseAndVerify(signedManifest(pair), pair.getPublic());
        assertEquals(2, manifest.artifacts.size());
        assertEquals(3L, manifest.find(WorldLabUpdateConfig.GAME_PACKAGE).versionCode);
        assertEquals("0.2.1", manifest.find(WorldLabUpdateConfig.GAME_PACKAGE).versionName);
        assertEquals(3L, manifest.find(WorldLabUpdateConfig.INSTALLER_PACKAGE).versionCode);
        assertEquals(WLI_URL, manifest.find(WorldLabUpdateConfig.INSTALLER_PACKAGE).apkUrl);
    }

    @Test public void rejectsTamperedArtifactVersion() throws Exception {
        KeyPair pair = keyPair();
        String json = signedManifest(pair).replace("\"versionName\":\"0.2.1\"", "\"versionName\":\"0.2.2\"");
        assertRejected(json, pair.getPublic(), "signature");
    }

    @Test public void rejectsManifestSignedByDifferentKey() throws Exception {
        KeyPair signer = keyPair();
        assertRejected(signedManifest(signer), keyPair().getPublic(), "signature");
    }

    @Test public void rejectsMissingWliArtifact() throws Exception {
        KeyPair pair = keyPair();
        JSONObject root = new JSONObject(signedManifest(pair));
        root.put("artifacts", new JSONArray().put(root.getJSONArray("artifacts").getJSONObject(0)));
        assertRejected(root.toString(), pair.getPublic(), "exactly WLS and WLI");
    }

    @Test public void rejectsDuplicatePackageAndUnknownPackage() throws Exception {
        KeyPair pair = keyPair();
        JSONObject duplicate = new JSONObject(signedManifest(pair));
        JSONObject first = duplicate.getJSONArray("artifacts").getJSONObject(0);
        JSONObject second = duplicate.getJSONArray("artifacts").getJSONObject(1);
        second.put("packageName", first.getString("packageName"));
        assertRejected(duplicate.toString(), pair.getPublic(), "duplicate package");

        JSONObject unknown = new JSONObject(signedManifest(pair));
        unknown.getJSONArray("artifacts").getJSONObject(0).put("packageName", "com.example.other");
        assertRejected(unknown.toString(), pair.getPublic(), "unknown package");
    }

    @Test public void rejectsSignerFingerprintThatIsNotPinned() throws Exception {
        KeyPair pair = keyPair();
        JSONObject root = new JSONObject(signedManifest(pair));
        root.getJSONArray("artifacts").getJSONObject(1).put("signerSha256", "0".repeat(64));
        assertRejected(root.toString(), pair.getPublic(), "pinned World Lab identity");
    }

    @Test public void rejectsUntrustedReleaseAssetUrl() throws Exception {
        KeyPair pair = keyPair();
        JSONObject root = new JSONObject(signedManifest(pair));
        root.getJSONArray("artifacts").getJSONObject(0).put("apkUrl", "https://example.com/world-lab.apk");
        assertRejected(root.toString(), pair.getPublic(), "official World Lab");
    }

    @Test public void rejectsReleaseAssetNameAssignedToWrongPackage() throws Exception {
        KeyPair pair = keyPair();
        JSONObject root = new JSONObject(signedManifest(pair));
        root.getJSONArray("artifacts").getJSONObject(0).put("apkUrl", WLI_URL);
        assertRejected(root.toString(), pair.getPublic(), "does not match package identity");
    }

    @Test public void rejectsUnsupportedSchemaAndExtraFields() throws Exception {
        KeyPair pair = keyPair();
        JSONObject wrongSchema = new JSONObject(signedManifest(pair));
        wrongSchema.put("schemaVersion", 1);
        assertRejected(wrongSchema.toString(), pair.getPublic(), "schema");
        JSONObject extra = new JSONObject(signedManifest(pair));
        extra.put("unexpected", true);
        assertRejected(extra.toString(), pair.getPublic(), "unsupported field");
    }

    @Test public void verifiesBothPackageIdsAndExactVersionsAgainstApkMetadata() throws Exception {
        WorldLabUpdateManifest.Artifact expected = new WorldLabUpdateManifest.Artifact(
                WorldLabUpdateConfig.GAME_PACKAGE, 3L, "0.2.1", WLS_URL, DIGEST, PIN);
        WorldLabArtifactVerifier.verifyMetadata(WorldLabUpdateConfig.GAME_PACKAGE, 3L, "0.2.1", expected);
        try {
            WorldLabArtifactVerifier.verifyMetadata(WorldLabUpdateConfig.INSTALLER_PACKAGE, 3L, "0.2.1", expected);
            fail("Mismatched package ID must be rejected.");
        } catch (java.security.GeneralSecurityException expectedFailure) {
            assertTrue(expectedFailure.getMessage().contains("package ID"));
        }
        try {
            WorldLabArtifactVerifier.verifyMetadata(WorldLabUpdateConfig.GAME_PACKAGE, 4L, "0.2.1", expected);
            fail("Mismatched version code must be rejected.");
        } catch (java.security.GeneralSecurityException expectedFailure) {
            assertTrue(expectedFailure.getMessage().contains("version"));
        }
        try {
            WorldLabArtifactVerifier.verifyMetadata(WorldLabUpdateConfig.GAME_PACKAGE, 3L, "0.2.2", expected);
            fail("Mismatched version name must be rejected.");
        } catch (java.security.GeneralSecurityException expectedFailure) {
            assertTrue(expectedFailure.getMessage().contains("version"));
        }
    }

    @Test public void rejectsDowngradesAndSameCodeVersionNameConflicts() throws Exception {
        WorldLabUpdateManifest.Artifact expected = new WorldLabUpdateManifest.Artifact(
                WorldLabUpdateConfig.GAME_PACKAGE, 3L, "0.2.1", WLS_URL, DIGEST, PIN);
        WorldLabArtifactVerifier.verifyVersionProgression(2L, "0.2.0", expected);
        WorldLabArtifactVerifier.verifyVersionProgression(3L, "0.2.1", expected);
        try {
            WorldLabArtifactVerifier.verifyVersionProgression(4L, "0.2.2", expected);
            fail("A lower version code must be rejected.");
        } catch (java.security.GeneralSecurityException expectedFailure) {
            assertTrue(expectedFailure.getMessage().contains("downgrade"));
        }
        try {
            WorldLabArtifactVerifier.verifyVersionProgression(3L, "0.2.0", expected);
            fail("Same version code with a different version name must be rejected.");
        } catch (java.security.GeneralSecurityException expectedFailure) {
            assertTrue(expectedFailure.getMessage().contains("version name"));
        }
    }

    @Test public void acceptsSameVersionNoOpCompanionWithoutVersionBump() throws Exception {
        // A paired release may carry an unchanged companion at its exact installed version.
        // The installer verifies its signed artifact, then skips reinstalling it.
        WorldLabUpdateManifest.Artifact unchangedWli = new WorldLabUpdateManifest.Artifact(
                WorldLabUpdateConfig.INSTALLER_PACKAGE, 6L, "0.2.4", WLI_URL, DIGEST, PIN);
        assertFalse(WorldLabArtifactVerifier.shouldInstall(6L, "0.2.4", unchangedWli));
        assertEquals(6L, unchangedWli.versionCode);
        assertEquals("0.2.4", unchangedWli.versionName);
        WorldLabUpdateManifest.Artifact updatedWls = new WorldLabUpdateManifest.Artifact(
                WorldLabUpdateConfig.GAME_PACKAGE, 7L, "0.2.5", WLS_URL, DIGEST, PIN);
        assertTrue(WorldLabArtifactVerifier.shouldInstall(6L, "0.2.4", updatedWls));
        try {
            WorldLabArtifactVerifier.shouldInstall(7L, "0.2.5", updatedWls);
            fail("A lower candidate must never be installed over a newer component.");
        } catch (java.security.GeneralSecurityException expectedFailure) {
            assertTrue(expectedFailure.getMessage().contains("version name"));
        }
    }

    @Test public void verifiesSha256ForEachSignedApk() throws Exception {
        WorldLabUpdateManifest.Artifact expected = new WorldLabUpdateManifest.Artifact(
                WorldLabUpdateConfig.GAME_PACKAGE, 3L, "0.2.1", WLS_URL, DIGEST, PIN);
        WorldLabArtifactVerifier.verifyChecksum(DIGEST, expected);
        try {
            WorldLabArtifactVerifier.verifyChecksum("b".repeat(64), expected);
            fail("Checksum mismatch must be rejected.");
        } catch (java.security.GeneralSecurityException expectedFailure) {
            assertTrue(expectedFailure.getMessage().contains("checksum"));
        }
    }

    @Test public void verifiesSignerCertificateAgainstEachArtifactPin() throws Exception {
        byte[] certificate = "world-lab-certificate-fixture".getBytes(java.nio.charset.StandardCharsets.UTF_8);
        String fingerprint = fingerprint(certificate);
        WorldLabUpdateManifest.Artifact expected = new WorldLabUpdateManifest.Artifact(
                WorldLabUpdateConfig.GAME_PACKAGE, 3L, "0.2.1", WLS_URL, DIGEST, fingerprint);
        WorldLabArtifactVerifier.verifySigner(new byte[][]{certificate}, expected);
        try {
            WorldLabArtifactVerifier.verifySigner(new byte[][]{"other".getBytes(java.nio.charset.StandardCharsets.UTF_8)}, expected);
            fail("Mismatched signer must be rejected.");
        } catch (java.security.GeneralSecurityException expectedFailure) {
            assertTrue(expectedFailure.getMessage().contains("does not match"));
        }
    }

    private static String fingerprint(byte[] certificate) throws Exception {
        byte[] digest = java.security.MessageDigest.getInstance("SHA-256").digest(certificate);
        StringBuilder value = new StringBuilder();
        for (byte b : digest) value.append(String.format(java.util.Locale.US, "%02x", b & 255));
        return value.toString();
    }

    private static void assertRejected(String json, java.security.PublicKey key, String message) throws Exception {
        try {
            WorldLabUpdateManifest.parseAndVerify(json, key);
            fail("Invalid combined manifest must be rejected.");
        } catch (java.security.GeneralSecurityException expected) {
            assertTrue("Expected diagnostic containing " + message + " but got: " + expected.getMessage(),
                    expected.getMessage().toLowerCase(java.util.Locale.US).contains(message.toLowerCase(java.util.Locale.US)));
        }
    }

    private static KeyPair keyPair() throws Exception {
        KeyPairGenerator generator = KeyPairGenerator.getInstance("RSA");
        generator.initialize(2048);
        return generator.generateKeyPair();
    }

    private static String signedManifest(KeyPair pair) throws Exception {
        List<WorldLabUpdateManifest.Artifact> artifacts = new ArrayList<>();
        artifacts.add(new WorldLabUpdateManifest.Artifact(WorldLabUpdateConfig.GAME_PACKAGE,
                3L, "0.2.1", WLS_URL, DIGEST, PIN));
        artifacts.add(new WorldLabUpdateManifest.Artifact(WorldLabUpdateConfig.INSTALLER_PACKAGE,
                3L, "0.2.1", WLI_URL, DIGEST, PIN));
        String payload = WorldLabUpdateManifest.canonicalPayload(2,
                WorldLabUpdateConfig.KEY_ID, WorldLabUpdateConfig.CHANNEL, artifacts);
        Signature signer = Signature.getInstance("SHA256withRSA");
        signer.initSign(pair.getPrivate());
        signer.update(payload.getBytes(java.nio.charset.StandardCharsets.UTF_8));
        JSONArray array = new JSONArray();
        for (WorldLabUpdateManifest.Artifact artifact : artifacts) {
            JSONObject item = new JSONObject();
            item.put("packageName", artifact.packageName);
            item.put("versionCode", artifact.versionCode);
            item.put("versionName", artifact.versionName);
            item.put("apkUrl", artifact.apkUrl);
            item.put("sha256", artifact.sha256);
            item.put("signerSha256", artifact.signerSha256);
            array.put(item);
        }
        JSONObject root = new JSONObject();
        root.put("schemaVersion", 2);
        root.put("keyId", WorldLabUpdateConfig.KEY_ID);
        root.put("channel", WorldLabUpdateConfig.CHANNEL);
        root.put("artifacts", array);
        root.put("signature", Base64.getEncoder().encodeToString(signer.sign()));
        return root.toString();
    }
}
