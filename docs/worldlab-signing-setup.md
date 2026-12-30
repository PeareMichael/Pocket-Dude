# WorldLab signing setup — handoff record

Status: signing workflow inspected; fresh keystore and GitHub secret values are not yet generated/configured.

## Approved direction
- Generate a new WorldLab Android signing keystore and password.
- Keep the WorldLab signing identity separate from Syntax. Do not read, copy, modify, or reuse Syntax signing credentials.
- Do not publish or release anything without explicit user approval.

## Verified workflow contract
Inspected `.github/workflows/worldlab-signed-android.yml` on branch `worldlab/release-signing-clean`.

The workflow requires exactly these four GitHub Actions repository secrets:
1. `WORLDLAB_ANDROID_KEYSTORE_BASE64` — Base64-encoded JKS keystore.
2. `WORLDLAB_ANDROID_KEYSTORE_FILENAME` — filename only; no directory path.
3. `WORLDLAB_ANDROID_KEYSTORE_PASSWORD` — JKS store password.
4. `WORLDLAB_ANDROID_KEY_ALIAS` — alias inside the JKS keystore.

The workflow explicitly validates the keystore as JKS using `keytool -list -storetype JKS`. Do not substitute PKCS12 or unrelated Ed25519 secrets for this Android signing workflow.

## Current status and limitations
- The workflow file is present on `worldlab/release-signing-clean`; it was not present in the default `main` branch when inspected.
- GitHub Actions secret values cannot be read or written through the connected GitHub interface available here. The user must add/update the four values in repository Settings → Secrets and variables → Actions.
- No new keystore or password has been generated yet.
- No password or private key material may be committed to this public repository. Record only the secret names, workflow contract, and setup status here.
- Do not claim signing is configured until all four secrets are added and a manual workflow run verifies the signed APKs.

## Next steps
1. Generate a fresh JKS keystore with a matching password and alias, using values compatible with the workflow.
2. Give the user the four exact secret names and values to enter in GitHub Actions Secrets.
3. Run the workflow manually only after the secrets are configured; inspect the result and verify both APK signatures.
4. Keep Syntax signing credentials untouched and do not publish the generated APKs without approval.
