#!/usr/bin/env bash
set -euo pipefail

usage() {
  echo "Usage: $0 APK_PATH RELEASE_TAG VERSION_CODE VERSION_NAME PRIVATE_KEY_PEM OUTPUT_JSON" >&2
  exit 2
}

[[ $# -eq 6 ]] || usage
APK_PATH="$1"
RELEASE_TAG="$2"
VERSION_CODE="$3"
VERSION_NAME="$4"
PRIVATE_KEY_PEM="$5"
OUTPUT_JSON="$6"

REPO="PeareMichael/Pocket-Dude"
PACKAGE_NAME="org.worldlab.aisim"
KEY_ID="worldlab-update-publisher-v1"
CHANNEL="stable"
SCHEMA_VERSION="1"
APK_ASSET_NAME="world-lab-generation-two.apk"

[[ -s "$APK_PATH" ]] || { echo "APK file is missing or empty." >&2; exit 1; }
[[ -s "$PRIVATE_KEY_PEM" ]] || { echo "Publisher private key file is missing or empty." >&2; exit 1; }
[[ "$RELEASE_TAG" =~ ^[A-Za-z0-9][A-Za-z0-9._-]*$ ]] || { echo "Release tag contains unsupported characters." >&2; exit 1; }
[[ "$VERSION_CODE" =~ ^[1-9][0-9]{0,9}$ ]] && (( VERSION_CODE <= 2100000000 )) || { echo "Version code must be between 1 and 2100000000." >&2; exit 1; }
[[ "$VERSION_NAME" =~ ^[A-Za-z0-9][A-Za-z0-9._+-]{0,63}$ ]] || { echo "Version name contains unsupported characters." >&2; exit 1; }
command -v openssl >/dev/null
command -v jq >/dev/null
command -v sha256sum >/dev/null

APK_URL="https://github.com/$REPO/releases/download/$RELEASE_TAG/$APK_ASSET_NAME"
SHA256="$(sha256sum "$APK_PATH" | awk '{print $1}')"
[[ "$SHA256" =~ ^[0-9a-f]{64}$ ]] || { echo "Could not calculate APK SHA-256." >&2; exit 1; }

TEMP_DIR="$(mktemp -d)"
trap 'rm -rf "$TEMP_DIR"' EXIT
PAYLOAD="$TEMP_DIR/payload.txt"
SIGNATURE="$TEMP_DIR/signature.bin"

printf '%s\n' "$SCHEMA_VERSION" "$KEY_ID" "$CHANNEL" "$PACKAGE_NAME" \
  "$VERSION_CODE" "$VERSION_NAME" "$APK_URL" "$SHA256" > "$PAYLOAD"
truncate -s -1 "$PAYLOAD"
openssl pkeyutl -sign -rawin -inkey "$PRIVATE_KEY_PEM" -out "$SIGNATURE" -in "$PAYLOAD"
SIGNATURE_B64="$(base64 -w0 "$SIGNATURE")"

mkdir -p "$(dirname "$OUTPUT_JSON")"
jq -n \
  --argjson schemaVersion "$SCHEMA_VERSION" \
  --arg keyId "$KEY_ID" \
  --arg channel "$CHANNEL" \
  --arg packageName "$PACKAGE_NAME" \
  --argjson versionCode "$VERSION_CODE" \
  --arg versionName "$VERSION_NAME" \
  --arg apkUrl "$APK_URL" \
  --arg sha256 "$SHA256" \
  --arg signature "$SIGNATURE_B64" \
  '{schemaVersion:$schemaVersion,keyId:$keyId,channel:$channel,packageName:$packageName,versionCode:$versionCode,versionName:$versionName,apkUrl:$apkUrl,sha256:$sha256,signature:$signature}' \
  > "$OUTPUT_JSON"

echo "Signed World Lab update manifest created at: $OUTPUT_JSON"
