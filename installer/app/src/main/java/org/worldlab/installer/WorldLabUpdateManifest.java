package org.worldlab.installer;

import org.json.JSONObject;

import java.net.URI;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.Signature;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.X509EncodedKeySpec;
import java.util.Base64;
import java.util.Iterator;
import java.util.Locale;

public final class WorldLabUpdateManifest {
    public final int schemaVersion;
    public final String keyId;
    public final String channel;
    public final String packageName;
    public final long versionCode;
    public final String versionName;
    public final String apkUrl;
    public final String sha256;

    private WorldLabUpdateManifest(int schemaVersion, String keyId, String channel,
            String packageName, long versionCode, String versionName, String apkUrl, String sha256) {
        this.schemaVersion = schemaVersion;
        this.keyId = keyId;
        this.channel = channel;
        this.packageName = packageName;
        this.versionCode = versionCode;
        this.versionName = versionName;
        this.apkUrl = apkUrl;
        this.sha256 = sha256;
    }

    public static WorldLabUpdateManifest parseAndVerify(String json) throws Exception {
        return parseAndVerify(json, WorldLabUpdateConfig.PUBLISHER_PUBLIC_KEY_BASE64);
    }

    public static WorldLabUpdateManifest parseAndVerify(String json, String configuredPublicKey) throws Exception {
        String publicKeyText = configuredPublicKey == null ? "" : configuredPublicKey.trim();
        if (publicKeyText.isEmpty()) {
            throw new GeneralSecurityException("World Lab update publisher key has not been configured.");
        }
        JSONObject object = new JSONObject(json);
        String[] allowed = {"schemaVersion", "keyId", "channel", "packageName",
            "versionCode", "versionName", "apkUrl", "sha256", "signature"};
        Iterator<String> keys = object.keys();
        int count = 0;
        while (keys.hasNext()) {
            String key = keys.next();
            boolean found = false;
            for (String candidate : allowed) if (candidate.equals(key)) found = true;
            if (!found) throw new GeneralSecurityException("Update manifest contains an unsupported field.");
            count++;
        }
        if (count != allowed.length) throw new GeneralSecurityException("Update manifest is missing required fields.");

        Object schemaValue = object.get("schemaVersion");
        Object versionValue = object.get("versionCode");
        if (!(schemaValue instanceof Number) || !(versionValue instanceof Number)) {
            throw new GeneralSecurityException("Manifest version fields must be JSON integers.");
        }
        String schemaText = schemaValue.toString();
        String versionText = versionValue.toString();
        if (!schemaText.matches("[1-9][0-9]{0,2}") || !versionText.matches("[1-9][0-9]{0,18}")) {
            throw new GeneralSecurityException("Manifest version fields are invalid.");
        }
        int schemaVersion = Integer.parseInt(schemaText);
        long versionCode = Long.parseLong(versionText);
        if (schemaVersion != 1) throw new GeneralSecurityException("Unsupported update manifest schema.");

        String keyId = object.getString("keyId");
        String channel = object.getString("channel");
        String packageName = object.getString("packageName");
        String versionName = object.getString("versionName");
        String apkUrl = object.getString("apkUrl");
        String sha256 = object.getString("sha256").toLowerCase(Locale.US);
        String signatureText = object.getString("signature");

        if (!WorldLabUpdateConfig.KEY_ID.equals(keyId)
                || !WorldLabUpdateConfig.CHANNEL.equals(channel)
                || !WorldLabUpdateConfig.GAME_PACKAGE.equals(packageName)) {
            throw new GeneralSecurityException("Manifest key, channel or package identity does not match this installer.");
        }
        if (!versionName.matches("[A-Za-z0-9][A-Za-z0-9._+-]{0,63}")
                || !sha256.matches("[0-9a-f]{64}")) {
            throw new GeneralSecurityException("Manifest version name or APK digest is invalid.");
        }
        validateReleaseAssetUrl(apkUrl);

        byte[] keyBytes;
        byte[] signatureBytes;
        try {
            keyBytes = Base64.getDecoder().decode(publicKeyText);
            signatureBytes = Base64.getDecoder().decode(signatureText);
        } catch (IllegalArgumentException error) {
            throw new GeneralSecurityException("Manifest signature encoding is invalid.", error);
        }
        PublicKey key = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(keyBytes));
        if (!(key instanceof RSAPublicKey) || ((RSAPublicKey) key).getModulus().bitLength() < 2048) {
            throw new GeneralSecurityException("World Lab publisher key must be RSA 2048-bit or stronger.");
        }
        Signature verifier = Signature.getInstance("SHA256withRSA");
        verifier.initVerify(key);
        verifier.update(canonicalPayload(schemaVersion, keyId, channel, packageName,
                versionCode, versionName, apkUrl, sha256).getBytes(java.nio.charset.StandardCharsets.UTF_8));
        if (!verifier.verify(signatureBytes)) throw new GeneralSecurityException("Update manifest signature is invalid.");
        return new WorldLabUpdateManifest(schemaVersion, keyId, channel, packageName,
                versionCode, versionName, apkUrl, sha256);
    }

    public static String canonicalPayload(int schemaVersion, String keyId, String channel,
            String packageName, long versionCode, String versionName, String apkUrl, String sha256) {
        return schemaVersion + "\n" + keyId + "\n" + channel + "\n" + packageName + "\n"
                + versionCode + "\n" + versionName + "\n" + apkUrl + "\n" + sha256.toLowerCase(Locale.US);
    }

    public static void validateReleaseAssetUrl(String address) throws GeneralSecurityException {
        try {
            URI uri = new URI(address);
            String path = uri.getRawPath();
            if (!"https".equalsIgnoreCase(uri.getScheme())
                    || !"github.com".equalsIgnoreCase(uri.getHost())
                    || uri.getUserInfo() != null || uri.getQuery() != null || uri.getFragment() != null
                    || (uri.getPort() != -1 && uri.getPort() != 443)
                    || path == null
                    || !path.matches("/PeareMichael/Pocket-Dude/releases/download/[A-Za-z0-9][A-Za-z0-9._-]*/[A-Za-z0-9][A-Za-z0-9._-]*\\.apk")) {
                throw new GeneralSecurityException("APK URL is not an official World Lab GitHub release asset.");
            }
        } catch (java.net.URISyntaxException error) {
            throw new GeneralSecurityException("APK URL is malformed.", error);
        }
    }
}
