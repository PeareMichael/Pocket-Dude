#!/usr/bin/env bash
set -euo pipefail

usage() {
  echo "Usage: $0 WLS_APK WLI_APK RELEASE_TAG KEYSTORE_PATH OUTPUT_JSON" >&2
  exit 2
}
[[ $# -eq 5 ]] || usage
WLS_APK="$1"
WLI_APK="$2"
RELEASE_TAG="$3"
KEYSTORE_PATH="$4"
OUTPUT_JSON="$5"
REPO="PeareMichael/Pocket-Dude"
KEY_ID="worldlab-android-keystore-v1"
CHANNEL="stable"
SCHEMA_VERSION=2
EXPECTED_CERT="fffd658983c2149b881b69cd065324ef263664794d33c356ab1f56536876dfad"
WLS_PACKAGE="org.worldlab.aisim"
WLI_PACKAGE="org.worldlab.aisim.installer"

for file in "$WLS_APK" "$WLI_APK" "$KEYSTORE_PATH"; do
  [[ -s "$file" ]] || { echo "Required APK or World Lab keystore is missing or empty: $file" >&2; exit 1; }
done
[[ "$RELEASE_TAG" =~ ^[A-Za-z0-9][A-Za-z0-9._-]*$ ]] || { echo "Release tag contains unsupported characters." >&2; exit 1; }
command -v sha256sum >/dev/null
command -v jq >/dev/null
command -v java >/dev/null
command -v aapt >/dev/null
command -v apksigner >/dev/null
: "${SIGNER_CLASSES:?SIGNER_CLASSES must point to compiled WorldLabManifestSigner classes}"
: "${KEYSTORE_PASSWORD:?KEYSTORE_PASSWORD is required}"
: "${KEY_PASSWORD:?KEY_PASSWORD is required}"
: "${KEY_ALIAS:?KEY_ALIAS is required}"
: "${KEYSTORE_TYPE:?KEYSTORE_TYPE is required}"

metadata() {
  local apk expected name
  apk="$1"
  expected="$2"
  name="$3"
  python3 - "$apk" "$expected" "$name" <<'PYMETA'
import re, subprocess, sys
apk, expected, label = sys.argv[1:]
try:
    output = subprocess.check_output(["aapt", "dump", "badging", apk], text=True, stderr=subprocess.STDOUT)
except subprocess.CalledProcessError as error:
    sys.exit(f"{label}: aapt could not read APK metadata: {error.output}")
line = next((row for row in output.splitlines() if row.startswith("package:")), "")
match = re.match(r"^package: name='([^']+)' versionCode='([0-9]+)' versionName='([^']+)'", line)
if not match:
    sys.exit(f"{label}: APK package metadata is missing or malformed: {line}")
package, code, version = match.groups()
if package != expected:
    sys.exit(f"{label} package ID mismatch: expected {expected}, got {package}")
if not re.fullmatch(r"[1-9][0-9]{0,9}", code):
    sys.exit(f"{label} version code is invalid: {code}")
if not re.fullmatch(r"[A-Za-z0-9][A-Za-z0-9._+-]{0,63}", version):
    sys.exit(f"{label} version name is invalid: {version}")
print(code)
print(version)
PYMETA
}

TEMP_DIR="$(mktemp -d)"
trap 'rm -rf "$TEMP_DIR"' EXIT
WLS_META_TEXT="$(metadata "$WLS_APK" "$WLS_PACKAGE" wls)"
WLI_META_TEXT="$(metadata "$WLI_APK" "$WLI_PACKAGE" wli)"
mapfile -t WLS_META <<<"$WLS_META_TEXT"
mapfile -t WLI_META <<<"$WLI_META_TEXT"
WLS_CODE="${WLS_META[0]}"; WLS_VERSION="${WLS_META[1]}"
WLI_CODE="${WLI_META[0]}"; WLI_VERSION="${WLI_META[1]}"
WLS_URL="https://github.com/$REPO/releases/download/$RELEASE_TAG/world-lab-generation-two.apk"
WLI_URL="https://github.com/$REPO/releases/download/$RELEASE_TAG/world-lab-generation-two-installer.apk"
WLS_SHA="$(sha256sum "$WLS_APK" | awk '{print $1}')"
WLI_SHA="$(sha256sum "$WLI_APK" | awk '{print $1}')"

verify_signer() {
  local apk label
  apk="$1"
  label="$2"
  local report="$TEMP_DIR/$label.signature"
  apksigner verify --verbose --print-certs "$apk" > "$report"
  local cert
  cert="$(sed -n 's/^[[:space:]]*Signer #1 certificate SHA-256 digest: //p' "$report" | head -n 1 | tr -d '[:space:]:' | tr '[:upper:]' '[:lower:]')"
  [[ "$cert" == "$EXPECTED_CERT" ]] || { echo "$label signer fingerprint does not match the pinned World Lab certificate." >&2; exit 1; }
  printf '%s' "$cert"
}
WLS_CERT="$(verify_signer "$WLS_APK" wls)"
WLI_CERT="$(verify_signer "$WLI_APK" wli)"
[[ "$WLS_CERT" == "$WLI_CERT" ]] || { echo "WLS and WLI are not signed by the same World Lab identity." >&2; exit 1; }

PAYLOAD="$TEMP_DIR/payload.txt"
printf '%s\n%s\n%s\n' "$SCHEMA_VERSION" "$KEY_ID" "$CHANNEL" > "$PAYLOAD"
printf '%s\n%s\n%s\n%s\n%s\n%s\n' "$WLS_PACKAGE" "$WLS_CODE" "$WLS_VERSION" "$WLS_URL" "$WLS_SHA" "$WLS_CERT" >> "$PAYLOAD"
printf '%s\n%s\n%s\n%s\n%s\n%s' "$WLI_PACKAGE" "$WLI_CODE" "$WLI_VERSION" "$WLI_URL" "$WLI_SHA" "$WLI_CERT" >> "$PAYLOAD"
java -cp "$SIGNER_CLASSES" WorldLabManifestSigner "$KEYSTORE_PATH" "$PAYLOAD" > "$TEMP_DIR/signature.b64"
SIGNATURE="$(cat "$TEMP_DIR/signature.b64")"
[[ "$SIGNATURE" =~ ^[A-Za-z0-9+/]+=*$ ]] || { echo "Combined manifest signing failed." >&2; exit 1; }

ARTIFACTS="$(jq -n \
  --arg wlsPackage "$WLS_PACKAGE" --argjson wlsCode "$WLS_CODE" --arg wlsVersion "$WLS_VERSION" --arg wlsUrl "$WLS_URL" --arg wlsSha "$WLS_SHA" --arg wlsCert "$WLS_CERT" \
  --arg wliPackage "$WLI_PACKAGE" --argjson wliCode "$WLI_CODE" --arg wliVersion "$WLI_VERSION" --arg wliUrl "$WLI_URL" --arg wliSha "$WLI_SHA" --arg wliCert "$WLI_CERT" \
  '[{packageName:$wlsPackage,versionCode:$wlsCode,versionName:$wlsVersion,apkUrl:$wlsUrl,sha256:$wlsSha,signerSha256:$wlsCert},{packageName:$wliPackage,versionCode:$wliCode,versionName:$wliVersion,apkUrl:$wliUrl,sha256:$wliSha,signerSha256:$wliCert}]')"
mkdir -p "$(dirname "$OUTPUT_JSON")"
jq -n --argjson schemaVersion "$SCHEMA_VERSION" --arg keyId "$KEY_ID" --arg channel "$CHANNEL" \
  --argjson artifacts "$ARTIFACTS" --arg signature "$SIGNATURE" \
  '{schemaVersion:$schemaVersion,keyId:$keyId,channel:$channel,artifacts:$artifacts,signature:$signature}' > "$OUTPUT_JSON"
echo "Signed WLU-001 manifest created with WLS $WLS_VERSION (code $WLS_CODE) and WLI $WLI_VERSION (code $WLI_CODE)."
