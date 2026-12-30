package org.worldlab.installer;

import java.security.GeneralSecurityException;

/** Pure validation for signed manifest metadata versus parsed APK package metadata. */
public final class WorldLabArtifactVerifier {
    private WorldLabArtifactVerifier() { }

    public static void verifyMetadata(String actualPackage, long actualVersionCode,
            String actualVersionName, WorldLabUpdateManifest.Artifact expected)
            throws GeneralSecurityException {
        if (expected == null) throw new GeneralSecurityException("Signed World Lab artifact metadata is missing.");
        if (!expected.packageName.equals(actualPackage))
            throw new GeneralSecurityException("Downloaded APK package ID does not match signed manifest.");
        if (actualVersionCode != expected.versionCode || actualVersionName == null
                || !expected.versionName.equals(actualVersionName))
            throw new GeneralSecurityException("Downloaded APK version does not match signed manifest.");
    }

    public static void verifySigner(byte[][] signerCertificates, WorldLabUpdateManifest.Artifact expected)
            throws GeneralSecurityException {
        if (expected == null) throw new GeneralSecurityException("Signed World Lab artifact metadata is missing.");
        WorldLabSignerVerifier.verify(signerCertificates, expected.signerSha256);
    }
}
