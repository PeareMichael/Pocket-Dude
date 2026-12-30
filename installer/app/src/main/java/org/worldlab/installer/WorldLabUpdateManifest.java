package org.worldlab.installer;

import org.json.JSONArray;
import org.json.JSONObject;

import java.net.URI;
import java.security.GeneralSecurityException;
import java.security.PublicKey;
import java.security.Signature;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/** Strict schema-v2 manifest: exactly one WLS artifact and one WLI artifact. */
public final class WorldLabUpdateManifest {
    public static final class Artifact {
        public final String packageName;
        public final long versionCode;
        public final String versionName;
        public final String apkUrl;
        public final String sha256;
        public final String signerSha256;

        Artifact(String packageName, long versionCode, String versionName,
                String apkUrl, String sha256, String signerSha256) {
            this.packageName = packageName;
            this.versionCode = versionCode;
            this.versionName = versionName;
            this.apkUrl = apkUrl;
            this.sha256 = sha256;
            this.signerSha256 = signerSha256;
        }
    }

    public final int schemaVersion;
    public final String keyId;
    public final String channel;
    public final List<Artifact> artifacts;
    // Kept as convenient display fields for the installer dashboard.
    public final long versionCode;
    public final String versionName;

    private WorldLabUpdateManifest(int schemaVersion, String keyId, String channel, List<Artifact> artifacts) {
        this.schemaVersion = schemaVersion;
        this.keyId = keyId;
        this.channel = channel;
        this.artifacts = Collections.unmodifiableList(new ArrayList<>(artifacts));
        Artifact game = find(WorldLabUpdateConfig.GAME_PACKAGE);
        this.versionCode = game.versionCode;
        this.versionName = game.versionName;
    }

    public Artifact find(String packageName) {
        for (Artifact artifact : artifacts) if (artifact.packageName.equals(packageName)) return artifact;
        return null;
    }

    public static WorldLabUpdateManifest parseAndVerify(String json, PublicKey trustedKey) throws Exception {
        if (trustedKey == null) throw new GeneralSecurityException("Installed World Lab signing certificate is unavailable.");
        JSONObject root = new JSONObject(json);
        requireExactKeys(root, new String[]{"schemaVersion", "keyId", "channel", "artifacts", "signature"});
        int schema = exactInt(root.get("schemaVersion"), "schemaVersion");
        if (schema != WorldLabUpdateConfig.MANIFEST_SCHEMA_VERSION)
            throw new GeneralSecurityException("Unsupported combined update manifest schema.");
        String keyId = root.getString("keyId");
        String channel = root.getString("channel");
        if (!WorldLabUpdateConfig.KEY_ID.equals(keyId) || !WorldLabUpdateConfig.CHANNEL.equals(channel))
            throw new GeneralSecurityException("Manifest key or channel does not match this installer.");

        JSONArray array = root.getJSONArray("artifacts");
        if (array.length() != 2) throw new GeneralSecurityException("Combined update must contain exactly WLS and WLI artifacts.");
        List<Artifact> artifacts = new ArrayList<>();
        for (int i = 0; i < array.length(); i++) {
            JSONObject item = array.getJSONObject(i);
            requireExactKeys(item, new String[]{"packageName", "versionCode", "versionName", "apkUrl", "sha256", "signerSha256"});
            String pkg = item.getString("packageName");
            if (!WorldLabUpdateConfig.GAME_PACKAGE.equals(pkg) && !WorldLabUpdateConfig.INSTALLER_PACKAGE.equals(pkg))
                throw new GeneralSecurityException("Combined update contains an unknown package identity.");
            for (Artifact existing : artifacts)
                if (existing.packageName.equals(pkg)) throw new GeneralSecurityException("Combined update contains a duplicate package.");
            long version = exactLong(item.get("versionCode"), "versionCode");
            String name = item.getString("versionName");
            String url = item.getString("apkUrl");
            String digest = item.getString("sha256").toLowerCase(Locale.US);
            String signer = item.getString("signerSha256").toLowerCase(Locale.US);
            if (!name.matches("[A-Za-z0-9][A-Za-z0-9._+-]{0,63}")
                    || !digest.matches("[0-9a-f]{64}") || !signer.matches("[0-9a-f]{64}"))
                throw new GeneralSecurityException("Artifact version, checksum or signer fingerprint is invalid.");
            if (!WorldLabUpdateConfig.APK_SIGNER_SHA256.equals(signer))
                throw new GeneralSecurityException("Artifact signer fingerprint is not the pinned World Lab identity.");
            validateReleaseAssetUrl(url);
            String expectedAsset = WorldLabUpdateConfig.GAME_PACKAGE.equals(pkg)
                    ? "world-lab-generation-two.apk" : "world-lab-generation-two-installer.apk";
            if (!url.endsWith("/" + expectedAsset))
                throw new GeneralSecurityException("Artifact URL does not match package identity.");
            artifacts.add(new Artifact(pkg, version, name, url, digest, signer));
        }
        if (findIn(artifacts, WorldLabUpdateConfig.GAME_PACKAGE) == null
                || findIn(artifacts, WorldLabUpdateConfig.INSTALLER_PACKAGE) == null)
            throw new GeneralSecurityException("Combined update is missing WLS or WLI.");

        String signatureText = root.getString("signature");
        byte[] signatureBytes;
        try { signatureBytes = java.util.Base64.getDecoder().decode(signatureText); }
        catch (IllegalArgumentException error) { throw new GeneralSecurityException("Manifest signature encoding is invalid.", error); }
        String algorithm;
        switch (trustedKey.getAlgorithm().toUpperCase(Locale.US)) {
            case "RSA": algorithm = "SHA256withRSA"; break;
            case "EC": algorithm = "SHA256withECDSA"; break;
            default: throw new GeneralSecurityException("Installed World Lab signing-key algorithm is unsupported.");
        }
        Signature verifier = Signature.getInstance(algorithm);
        verifier.initVerify(trustedKey);
        verifier.update(canonicalPayload(schema, keyId, channel, artifacts).getBytes(java.nio.charset.StandardCharsets.UTF_8));
        if (!verifier.verify(signatureBytes)) throw new GeneralSecurityException("Combined update manifest signature is invalid.");
        return new WorldLabUpdateManifest(schema, keyId, channel, artifacts);
    }

    private static Artifact findIn(List<Artifact> list, String pkg) {
        for (Artifact item : list) if (item.packageName.equals(pkg)) return item;
        return null;
    }

    private static void requireExactKeys(JSONObject object, String[] expected) throws GeneralSecurityException {
        Iterator<String> keys = object.keys();
        int count = 0;
        while (keys.hasNext()) {
            String key = keys.next();
            boolean found = false;
            for (String candidate : expected) if (candidate.equals(key)) found = true;
            if (!found) throw new GeneralSecurityException("Manifest contains an unsupported field.");
            count++;
        }
        if (count != expected.length) throw new GeneralSecurityException("Manifest is missing required fields.");
    }

    private static int exactInt(Object value, String field) throws GeneralSecurityException {
        long number = exactLong(value, field);
        if (number > Integer.MAX_VALUE) throw new GeneralSecurityException(field + " is out of range.");
        return (int) number;
    }

    private static long exactLong(Object value, String field) throws GeneralSecurityException {
        if (!(value instanceof Number)) throw new GeneralSecurityException(field + " must be a JSON integer.");
        String text = value.toString();
        if (!text.matches("[1-9][0-9]{0,18}")) throw new GeneralSecurityException(field + " is invalid.");
        try { return Long.parseLong(text); }
        catch (NumberFormatException error) { throw new GeneralSecurityException(field + " is out of range.", error); }
    }

    /** Canonical signed representation; artifact order is fixed WLS then WLI. */
    public static String canonicalPayload(int schema, String keyId, String channel, List<Artifact> artifacts) {
        Artifact game = findIn(artifacts, WorldLabUpdateConfig.GAME_PACKAGE);
        Artifact installer = findIn(artifacts, WorldLabUpdateConfig.INSTALLER_PACKAGE);
        if (game == null || installer == null) throw new IllegalArgumentException("Both World Lab artifacts are required.");
        return schema + "\n" + keyId + "\n" + channel + "\n"
                + canonicalArtifact(game) + "\n" + canonicalArtifact(installer);
    }

    private static String canonicalArtifact(Artifact a) {
        return a.packageName + "\n" + a.versionCode + "\n" + a.versionName + "\n"
                + a.apkUrl + "\n" + a.sha256.toLowerCase(Locale.US) + "\n"
                + a.signerSha256.toLowerCase(Locale.US);
    }

    public static void validateReleaseAssetUrl(String address) throws GeneralSecurityException {
        try {
            URI uri = new URI(address);
            String path = uri.getRawPath();
            if (!"https".equalsIgnoreCase(uri.getScheme()) || !"github.com".equalsIgnoreCase(uri.getHost())
                    || uri.getUserInfo() != null || uri.getQuery() != null || uri.getFragment() != null
                    || (uri.getPort() != -1 && uri.getPort() != 443) || path == null
                    || !path.matches("/PeareMichael/Pocket-Dude/releases/download/[A-Za-z0-9][A-Za-z0-9._-]*/[A-Za-z0-9][A-Za-z0-9._-]*\\.apk"))
                throw new GeneralSecurityException("APK URL is not an official World Lab GitHub release asset.");
        } catch (java.net.URISyntaxException error) {
            throw new GeneralSecurityException("APK URL is malformed.", error);
        }
    }
}
