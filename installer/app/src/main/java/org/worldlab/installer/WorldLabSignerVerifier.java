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
