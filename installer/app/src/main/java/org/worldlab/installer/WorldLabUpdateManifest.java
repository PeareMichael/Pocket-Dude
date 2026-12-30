package org.worldlab.installer;

import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.URISyntaxException;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.PublicKey;
import java.security.Signature;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.X509EncodedKeySpec;
import java.util.Base64;
import java.util.Iterator;
import java.util.Locale;

/** Strict, fail-closed parser for the engine-independent World Lab signed update contract. */
public final class WorldLabUpdateManifest {
    public static final int SUPPORTED_SCHEMA_VERSION = 1;
    public static final long MAX_APK_BYTES = 250L * 1024L * 1024L;
    private static final String[] FIELDS = {
        "schemaVersion", "keyId", "channel", "packageName", "versionCode",
        "versionName", "apkUrl", "sha256", "signature"
    };

    public final int schemaVersion;
    public final String keyId;
    public final String channel;
    public final String packageName;
    public final long versionCode;
    public final String versionName;
    public final String apkUrl;
    public final String sha256;

    private WorldLabUpdateManifest(int schemaVersion, String keyId, String channel,
            String packageName, long versionCode, String versionName,
            String apkUrl, String sha256) {
        this.schemaVersion = schemaVersion;
        this.keyId = keyId;
        this.channel = channel;
        this.packageName = packageName;
        this.versionCode = versionCode;
        this.versionName = versionName;
        this.apkUrl = apkUrl;
        this.sha256 = sha256;
    }

    /**
     * The caller supplies all release identity/trust configuration. Empty or placeholder
     * configuration fails closed; this class does not choose a production package ID or key.
     */
    public static WorldLabUpdateManifest parseAndVerify(String json, String pinnedPublicKeyBase64,
            String expectedKeyId, String expectedChannel, String expectedPackageName,
            String allowedApkPathPrefix) throws JSONException, GeneralSecurityException {
        requireConfigured(pinnedPublicKeyBase64, "Publisher public key");
        requireConfigured(expectedKeyId, "Publisher key ID");
        requireConfigured(expectedChannel, "Release channel");
        requireConfigured(expectedPackageName, "World Lab package ID");
        requireConfigured(allowedApkPathPrefix, "Official APK path prefix");

        JSONObject object = new JSONObject(json);
        Iterator<String> keys = object.keys();
        int count = 0;
        while (keys.hasNext()) {
            String key = keys.next();
            count++;
            if (!contains(FIELDS, key)) {
                throw new GeneralSecurityException("Update manifest contains an unsupported field.");
            }
        }
        if (count != FIELDS.length) {
            throw new GeneralSecurityException("Update manifest is missing a required field.");
        }

        int schemaVersion = readPositiveInt(object, "schemaVersion");
        if (schemaVersion != SUPPORTED_SCHEMA_VERSION) {
            throw new GeneralSecurityException("Update manifest schema version is not supported.");
        }
        String keyId = object.getString("keyId");
        String channel = object.getString("channel");
        String packageName = object.getString("packageName");
        long versionCode = readPositiveLong(object, "versionCode");
        String versionName = object.getString("versionName");
        String apkUrl = object.getString("apkUrl");
        String sha256 = object.getString("sha256").toLowerCase(Locale.US);
        String signatureText = object.getString("signature");

        if (!expectedKeyId.equals(keyId) || !keyId.matches("[A-Za-z0-9][A-Za-z0-9._-]{0,63}")) {
            throw new GeneralSecurityException("Update manifest publisher key ID is not trusted.");
        }
        if (!expectedChannel.equals(channel) || !channel.matches("[a-z][a-z0-9-]{0,31}")) {
            throw new GeneralSecurityException("Update manifest release channel is not configured.");
        }
        if (!expectedPackageName.equals(packageName)) {
            throw new GeneralSecurityException("Update manifest package ID does not match World Lab.");
        }
        if (!versionName.matches("[A-Za-z0-9][A-Za-z0-9._+-]{0,63}")) {
            throw new GeneralSecurityException("Update manifest version name is invalid.");
        }
        if (!sha256.matches("[0-9a-f]{64}")) {
            throw new GeneralSecurityException("Update manifest SHA-256 digest is invalid.");
        }
        validateApkUrl(apkUrl, allowedApkPathPrefix);

        final byte[] encodedKey;
        final byte[] signatureBytes;
        try {
            encodedKey = Base64.getDecoder().decode(pinnedPublicKeyBase64.trim());
            signatureBytes = Base64.getDecoder().decode(signatureText);
        } catch (IllegalArgumentException error) {
            throw new GeneralSecurityException("Publisher key or signature encoding is invalid.", error);
        }
        PublicKey publicKey = KeyFactory.getInstance("RSA")
            .generatePublic(new X509EncodedKeySpec(encodedKey));
        if (!(publicKey instanceof RSAPublicKey)
                || ((RSAPublicKey) publicKey).getModulus().bitLength() < 2048) {
            throw new GeneralSecurityException("Publisher RSA key must be at least 2048 bits.");
        }

        Signature verifier = Signature.getInstance("SHA256withRSA");
        verifier.initVerify(publicKey);
        verifier.update(canonicalPayload(schemaVersion, keyId, channel, packageName,
            versionCode, versionName, apkUrl, sha256).getBytes(java.nio.charset.StandardCharsets.UTF_8));
        if (!verifier.verify(signatureBytes)) {
            throw new GeneralSecurityException("Update manifest publisher signature is invalid.");
        }
        return new WorldLabUpdateManifest(schemaVersion, keyId, channel, packageName,
            versionCode, versionName, apkUrl, sha256);
    }

    public boolean isNewerThan(long installedVersionCode) {
        return installedVersionCode >= 0L && versionCode > installedVersionCode;
    }

    public boolean verifyApkDigest(InputStream input) throws GeneralSecurityException, IOException {
        if (input == null) return false;
        MessageDigest digest = MessageDigest.getInstance("SHA-256");
        byte[] buffer = new byte[32 * 1024];
        long total = 0L;
        int count;
        while ((count = input.read(buffer)) != -1) {
            total += count;
            if (total > MAX_APK_BYTES) return false;
            digest.update(buffer, 0, count);
        }
        StringBuilder actual = new StringBuilder(64);
        for (byte value : digest.digest()) {
            actual.append(String.format(Locale.US, "%02x", value & 0xff));
        }
        return MessageDigest.isEqual(
            sha256.getBytes(java.nio.charset.StandardCharsets.US_ASCII),
            actual.toString().getBytes(java.nio.charset.StandardCharsets.US_ASCII));
    }

    public static String canonicalPayload(int schemaVersion, String keyId, String channel,
            String packageName, long versionCode, String versionName, String apkUrl, String sha256) {
        return schemaVersion + "\n" + keyId + "\n" + channel + "\n" + packageName + "\n"
            + versionCode + "\n" + versionName + "\n" + apkUrl + "\n"
            + sha256.toLowerCase(Locale.US);
    }

    private static long readPositiveLong(JSONObject object, String field)
            throws JSONException, GeneralSecurityException {
        Object value = object.get(field);
        if (!(value instanceof Number) || !value.toString().matches("[1-9][0-9]{0,18}")) {
            throw new GeneralSecurityException("Update manifest " + field + " must be a positive integer.");
        }
        try {
            return Long.parseLong(value.toString());
        } catch (NumberFormatException error) {
            throw new GeneralSecurityException("Update manifest " + field + " is out of range.", error);
        }
    }

    private static int readPositiveInt(JSONObject object, String field)
            throws JSONException, GeneralSecurityException {
        long value = readPositiveLong(object, field);
        if (value > Integer.MAX_VALUE) {
            throw new GeneralSecurityException("Update manifest " + field + " is out of range.");
        }
        return (int) value;
    }

    private static void validateApkUrl(String input, String allowedPathPrefix)
            throws GeneralSecurityException {
        try {
            URI uri = new URI(input);
            String path = uri.getRawPath();
            String prefix = allowedPathPrefix.endsWith("/") ? allowedPathPrefix : allowedPathPrefix + "/";
            if (!"https".equalsIgnoreCase(uri.getScheme())
                    || !"github.com".equalsIgnoreCase(uri.getHost())
                    || uri.getRawAuthority() == null || uri.getRawAuthority().endsWith(":")
                    || (uri.getPort() != -1 && uri.getPort() != 443)
                    || uri.getUserInfo() != null || uri.getQuery() != null || uri.getFragment() != null
                    || path == null || !path.startsWith(prefix)
                    || !path.matches(".*/[A-Za-z0-9][A-Za-z0-9._+-]*\\.apk")) {
                throw new GeneralSecurityException("APK URL is outside the configured World Lab HTTPS release path.");
            }
        } catch (URISyntaxException error) {
            throw new GeneralSecurityException("Update manifest APK URL is malformed.", error);
        }
    }

    private static void requireConfigured(String value, String label) throws GeneralSecurityException {
        if (value == null || value.trim().isEmpty()) {
            throw new GeneralSecurityException(label + " is not configured.");
        }
    }

    private static boolean contains(String[] values, String value) {
        for (String candidate : values) if (candidate.equals(value)) return true;
        return false;
    }
}
