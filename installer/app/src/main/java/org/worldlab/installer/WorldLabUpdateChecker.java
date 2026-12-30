package org.worldlab.installer;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;

/** Discovers and authenticates a World Lab release manifest from the configured GitHub repository. */
public final class WorldLabUpdateChecker {
    private static final int MAX_RELEASE_BYTES = 256 * 1024;
    private static final int MAX_MANIFEST_BYTES = 64 * 1024;
    private static final int MAX_REDIRECTS = 5;

    private WorldLabUpdateChecker() { }

    /** Explicit trust/configuration inputs; unset identity or trust values fail closed. */
    public static final class Config {
        public final String releaseApiUrl;
        public final String manifestAssetName;
        public final String pinnedPublicKeyBase64;
        public final String expectedKeyId;
        public final String expectedChannel;
        public final String expectedPackageName;
        public final String allowedReleasePathPrefix;

        public Config(String releaseApiUrl, String manifestAssetName, String pinnedPublicKeyBase64,
                String expectedKeyId, String expectedChannel, String expectedPackageName,
                String allowedReleasePathPrefix) {
            this.releaseApiUrl = releaseApiUrl;
            this.manifestAssetName = manifestAssetName;
            this.pinnedPublicKeyBase64 = pinnedPublicKeyBase64;
            this.expectedKeyId = expectedKeyId;
            this.expectedChannel = expectedChannel;
            this.expectedPackageName = expectedPackageName;
            this.allowedReleasePathPrefix = allowedReleasePathPrefix;
        }
    }

    /** Returns a verified newer update, or null when no newer release exists. */
    public static WorldLabUpdateManifest checkForUpdate(Context context, Config config)
            throws IOException, GeneralSecurityException, org.json.JSONException {
        if (context == null) throw new IllegalArgumentException("Application context is required.");
        validateConfig(config);
        JSONObject release = new JSONObject(readUrl(config.releaseApiUrl, MAX_RELEASE_BYTES, true));
        JSONArray assets = release.getJSONArray("assets");
        String manifestUrl = null;
        for (int i = 0; i < assets.length(); i++) {
            JSONObject asset = assets.getJSONObject(i);
            if (config.manifestAssetName.equals(asset.optString("name"))) {
                manifestUrl = asset.getString("browser_download_url");
                break;
            }
        }
        if (manifestUrl == null) {
            throw new IOException("The latest World Lab release has no signed update manifest.");
        }
        validateManifestAssetUrl(manifestUrl, config.allowedReleasePathPrefix, config.manifestAssetName);
        String json = readUrl(manifestUrl, MAX_MANIFEST_BYTES, false);
        WorldLabUpdateManifest manifest = WorldLabUpdateManifest.parseAndVerify(json,
            config.pinnedPublicKeyBase64, config.expectedKeyId, config.expectedChannel,
            config.expectedPackageName, config.allowedReleasePathPrefix);
        long installedVersion = getInstalledVersionCode(context, config.expectedPackageName);
        if (!manifest.isNewerThan(installedVersion)) return null;
        return manifest;
    }

    private static long getInstalledVersionCode(Context context, String packageName)
            throws IOException {
        try {
            PackageInfo info;
            if (Build.VERSION.SDK_INT >= 33) {
                info = context.getPackageManager().getPackageInfo(packageName,
                    PackageManager.PackageInfoFlags.of(0));
            } else {
                //noinspection deprecation
                info = context.getPackageManager().getPackageInfo(packageName, 0);
            }
            return Build.VERSION.SDK_INT >= 28 ? info.getLongVersionCode() : info.versionCode;
        } catch (PackageManager.NameNotFoundException notInstalled) {
            return 0L;
        } catch (RuntimeException error) {
            throw new IOException("Installed World Lab version could not be read.", error);
        }
    }

    static void validateConfig(Config config) throws GeneralSecurityException {
        if (config == null) throw new GeneralSecurityException("World Lab update configuration is missing.");
        require(config.releaseApiUrl, "Release API URL");
        require(config.manifestAssetName, "Manifest asset name");
        require(config.pinnedPublicKeyBase64, "Pinned publisher public key");
        require(config.expectedKeyId, "Publisher key ID");
        require(config.expectedChannel, "Release channel");
        require(config.expectedPackageName, "World Lab package ID");
        require(config.allowedReleasePathPrefix, "Official release path");
        try {
            URI uri = new URI(config.releaseApiUrl);
            String path = uri.getRawPath();
            java.util.regex.Matcher repository = path == null ? java.util.regex.Pattern.compile("$").matcher("")
                : java.util.regex.Pattern.compile("^/repos/([A-Za-z0-9_.-]+)/([A-Za-z0-9_.-]+)/releases/latest$")
                    .matcher(path);
            if (!"https".equalsIgnoreCase(uri.getScheme())
                    || !"api.github.com".equalsIgnoreCase(uri.getHost())
                    || uri.getUserInfo() != null || (uri.getPort() != -1 && uri.getPort() != 443)
                    || uri.getQuery() != null || uri.getFragment() != null
                    || !repository.matches()) {
                throw new GeneralSecurityException("Release API URL is not an official GitHub latest-release endpoint.");
            }
            String expectedPrefix = "/" + repository.group(1) + "/" + repository.group(2) + "/releases/download/";
            String configuredPrefix = config.allowedReleasePathPrefix.endsWith("/")
                ? config.allowedReleasePathPrefix : config.allowedReleasePathPrefix + "/";
            if (!expectedPrefix.equals(configuredPrefix)) {
                throw new GeneralSecurityException("Release API repository and APK release path do not match.");
            }
        } catch (java.net.URISyntaxException error) {
            throw new GeneralSecurityException("Release API URL is malformed.", error);
        }
        if (!config.manifestAssetName.matches("[A-Za-z0-9][A-Za-z0-9._-]{0,80}\\.json")) {
            throw new GeneralSecurityException("Manifest asset name is invalid.");
        }
    }

    static void validateManifestAssetUrl(String input, String allowedPathPrefix, String expectedAssetName)
            throws GeneralSecurityException {
        try {
            URI uri = new URI(input);
            String path = uri.getRawPath();
            String prefix = allowedPathPrefix.endsWith("/") ? allowedPathPrefix : allowedPathPrefix + "/";
            if (!"https".equalsIgnoreCase(uri.getScheme())
                    || !"github.com".equalsIgnoreCase(uri.getHost())
                    || uri.getUserInfo() != null || (uri.getPort() != -1 && uri.getPort() != 443)
                    || uri.getQuery() != null || uri.getFragment() != null
                    || path == null || !path.startsWith(prefix)
                    || !path.endsWith("/" + expectedAssetName)) {
                throw new GeneralSecurityException("Manifest URL is outside the configured World Lab release path.");
            }
        } catch (java.net.URISyntaxException error) {
            throw new GeneralSecurityException("Manifest URL is malformed.", error);
        }
    }

    private static String readUrl(String address, int maximumBytes, boolean apiRequest)
            throws IOException {
        URL current = new URL(address);
        for (int redirects = 0; redirects <= MAX_REDIRECTS; redirects++) {
            if (!isTrustedUrl(current.toExternalForm(), apiRequest)) {
                throw new IOException("World Lab update request uses an untrusted HTTPS endpoint.");
            }
            HttpURLConnection connection = (HttpURLConnection) current.openConnection();
            connection.setConnectTimeout(10000);
            connection.setReadTimeout(15000);
            connection.setInstanceFollowRedirects(false);
            connection.setRequestMethod("GET");
            connection.setRequestProperty("User-Agent", "World-Lab-Android-Installer");
            connection.setRequestProperty("Accept",
                apiRequest ? "application/vnd.github+json" : "application/json");
            if (apiRequest) connection.setRequestProperty("X-GitHub-Api-Version", "2022-11-28");
            try {
                int status = connection.getResponseCode();
                if (status == HttpURLConnection.HTTP_MOVED_PERM
                        || status == HttpURLConnection.HTTP_MOVED_TEMP
                        || status == HttpURLConnection.HTTP_SEE_OTHER
                        || status == 307 || status == 308) {
                    String location = connection.getHeaderField("Location");
                    if (location == null || redirects == MAX_REDIRECTS) {
                        throw new IOException("GitHub update redirect is missing or exceeds the limit.");
                    }
                    URL next = new URL(current, location);
                    if (!isTrustedUrl(next.toExternalForm(), apiRequest)) {
                        throw new IOException("GitHub update request redirected to an untrusted endpoint.");
                    }
                    current = next;
                    continue;
                }
                if (status == HttpURLConnection.HTTP_NOT_FOUND && apiRequest) {
                    throw new IOException("No published World Lab release was found.");
                }
                if (status < 200 || status >= 300) {
                    throw new IOException("GitHub update request failed with HTTP " + status + ".");
                }
                try (InputStream input = connection.getInputStream();
                     ByteArrayOutputStream output = new ByteArrayOutputStream()) {
                    byte[] buffer = new byte[8192];
                    int count;
                    int total = 0;
                    while ((count = input.read(buffer)) != -1) {
                        total += count;
                        if (total > maximumBytes) throw new IOException("World Lab update response is too large.");
                        output.write(buffer, 0, count);
                    }
                    return output.toString(StandardCharsets.UTF_8.name());
                }
            } finally {
                connection.disconnect();
            }
        }
        throw new IOException("World Lab update redirect limit was exceeded.");
    }

    static boolean isTrustedUrl(String address, boolean apiRequest) {
        try {
            URI uri = new URI(address);
            String host = uri.getHost();
            if (!"https".equalsIgnoreCase(uri.getScheme()) || host == null
                    || uri.getRawAuthority() == null || uri.getRawAuthority().endsWith(":")
                    || uri.getUserInfo() != null || (uri.getPort() != -1 && uri.getPort() != 443)) {
                return false;
            }
            if (apiRequest) return "api.github.com".equalsIgnoreCase(host);
            return "github.com".equalsIgnoreCase(host)
                || "release-assets.githubusercontent.com".equalsIgnoreCase(host)
                || "objects.githubusercontent.com".equalsIgnoreCase(host);
        } catch (java.net.URISyntaxException ignored) {
            return false;
        }
    }

    private static void require(String value, String label) throws GeneralSecurityException {
        if (value == null || value.trim().isEmpty()) {
            throw new GeneralSecurityException(label + " is not configured.");
        }
    }
}
