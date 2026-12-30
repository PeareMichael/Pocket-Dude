package org.worldlab.installer;

import java.security.GeneralSecurityException;
import java.security.MessageDigest;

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

    public static void verifyVersionProgression(long installedVersionCode, String installedVersionName,
            WorldLabUpdateManifest.Artifact expected) throws GeneralSecurityException {
        if (expected == null) throw new GeneralSecurityException("Signed World Lab artifact metadata is missing.");
        if (expected.versionCode < installedVersionCode)
            throw new GeneralSecurityException("Release manifest would downgrade " + expected.packageName + ".");
        if (expected.versionCode == installedVersionCode && installedVersionCode > 0L
                && !expected.versionName.equals(installedVersionName))
            throw new GeneralSecurityException("Installed version name conflicts with the signed release at the same version code.");
    }

    /** Returns false for an exact-version companion so it is verified but never reinstalled. */
    public static boolean shouldInstall(long installedVersionCode, String installedVersionName,
            WorldLabUpdateManifest.Artifact expected) throws GeneralSecurityException {
        verifyVersionProgression(installedVersionCode, installedVersionName, expected);
        return expected.versionCode > installedVersionCode;
    }

    public static void verifyChecksum(String actualSha256, WorldLabUpdateManifest.Artifact expected)
            throws GeneralSecurityException {
        if (expected == null || actualSha256 == null || !expected.sha256.matches("[0-9a-f]{64}")
                || !actualSha256.matches("[0-9a-f]{64}")
                || !MessageDigest.isEqual(expected.sha256.getBytes(java.nio.charset.StandardCharsets.US_ASCII),
                        actualSha256.getBytes(java.nio.charset.StandardCharsets.US_ASCII)))
            throw new GeneralSecurityException("Downloaded APK checksum does not match signed manifest.");
    }

    public static void verifySigner(byte[][] signerCertificates, WorldLabUpdateManifest.Artifact expected)
            throws GeneralSecurityException {
        if (expected == null) throw new GeneralSecurityException("Signed World Lab artifact metadata is missing.");
        WorldLabSignerVerifier.verify(signerCertificates, expected.signerSha256);
    }
}
