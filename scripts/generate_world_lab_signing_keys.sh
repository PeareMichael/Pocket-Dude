#!/usr/bin/env bash
# TEST-ONLY utility: creates disposable keys for isolated CI validation.
# These generated identities are NOT the approved World Lab release identities.
# Production signing must use the existing owner-approved Syntax signing keys.
# Never upload or use this script's generated secrets for a production release.
set -euo pipefail
umask 077

REPO="PeareMichael/Pocket-Dude"
OUT="${1:-./worldlab-signing}"
mkdir -p "$OUT"
OUT="$(cd "$OUT" && pwd)"

for tool in openssl keytool base64 sha256sum; do
  command -v "$tool" >/dev/null || { echo "Missing required tool: $tool" >&2; exit 1; }
done

if [[ -e "$OUT/worldlab-release.p12" || -e "$OUT/worldlab-update-private.pem" ]]; then
  echo "Signing files already exist in $OUT; refusing to overwrite them." >&2
  exit 1
fi

STORE_PASS="$(openssl rand -hex 32)"
KEY_ALIAS="worldlab-release-v1"
openssl genpkey -algorithm RSA -pkeyopt rsa_keygen_bits:3072 -out "$OUT/worldlab-update-private.pem"
chmod 600 "$OUT/worldlab-update-private.pem"
openssl pkey -in "$OUT/worldlab-update-private.pem" -pubout -out "$OUT/worldlab-update-public.pem"

keytool -genkeypair -noprompt -alias "$KEY_ALIAS" -keyalg RSA -keysize 3072 -validity 10000 \
  -dname "CN=World Lab Release, OU=World Lab, O=World Lab" \
  -keystore "$OUT/worldlab-release.p12" -storetype PKCS12 \
  -storepass "$STORE_PASS" -keypass "$STORE_PASS"

keytool -exportcert -rfc -alias "$KEY_ALIAS" -keystore "$OUT/worldlab-release.p12" \
  -storepass "$STORE_PASS" -file "$OUT/worldlab-release-cert.pem" >/dev/null
APK_PIN="$(openssl x509 -in "$OUT/worldlab-release-cert.pem" -outform DER | openssl dgst -sha256 | awk '{print $2}')"
PUBLISHER_PUBLIC_B64="$(openssl pkey -pubin -in "$OUT/worldlab-update-public.pem" -outform DER | base64 -w0)"
KEYSTORE_B64="$(base64 -w0 "$OUT/worldlab-release.p12")"

cat > "$OUT/github-secrets.env" <<EOF
WORLDLAB_ANDROID_KEYSTORE_B64=$KEYSTORE_B64
WORLDLAB_ANDROID_KEYSTORE_PASSWORD=$STORE_PASS
WORLDLAB_ANDROID_KEY_ALIAS=$KEY_ALIAS
WORLDLAB_ANDROID_KEY_PASSWORD=$STORE_PASS
WORLDLAB_UPDATE_PRIVATE_KEY_B64=$(base64 -w0 "$OUT/worldlab-update-private.pem")
EOF
chmod 600 "$OUT/github-secrets.env"

cat > "$OUT/public-config.txt" <<EOF
PUBLISHER_PUBLIC_KEY_BASE64=$PUBLISHER_PUBLIC_B64
APK_SIGNER_SHA256=$APK_PIN
EOF
chmod 644 "$OUT/public-config.txt"

echo "TEST-ONLY disposable World Lab keys generated for validation; NOT approved for production signing."
echo "Private files are in: $OUT (do not commit or share them)."
echo "Public configuration:"
cat "$OUT/public-config.txt"
echo
echo "To upload secrets with GitHub CLI, run:"
echo "  gh auth login"
cat <<'COMMANDS'
  while IFS='=' read -r name value; do
    printf '%s' "$value" | gh secret set "$name" --repo PeareMichael/Pocket-Dude
COMMANDS
printf '  done < "%s/github-secrets.env"\n' "$OUT"
echo "Then update WorldLabUpdateConfig.java using the two public values above."
