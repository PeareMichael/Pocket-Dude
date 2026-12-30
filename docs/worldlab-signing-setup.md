# WorldLab signing setup — handoff record

Status: fresh WorldLab JKS keystore generated and locally validated; GitHub Actions secrets still require user entry and workflow verification.

## Approved direction
- Use a new WorldLab Android signing identity, separate from Syntax.
- Syntax signing credentials remain untouched.
- No release publication without explicit user approval.

## Verified workflow contract
Inspected `.github/workflows/worldlab-signed-android.yml` on branch `worldlab/release-signing-clean`.

The workflow requires exactly four GitHub Actions repository secrets:
1. `WORLDLAB_ANDROID_KEYSTORE_BASE64` — Base64-encoded JKS keystore.
2. `WORLDLAB_ANDROID_KEYSTORE_FILENAME` — filename only.
3. `WORLDLAB_ANDROID_KEYSTORE_PASSWORD` — JKS store password.
4. `WORLDLAB_ANDROID_KEY_ALIAS` — alias inside the JKS keystore.

Verified values for the non-secret settings:
- Filename: `worldlab-release.keystore`
- Alias: `worldlabrelease`

## Generated keystore
- A new RSA-2048 JKS keystore was generated for WorldLab on 2026-12-30.
- Alias: `worldlabrelease`.
- Filename: `worldlab-release.keystore`.
- Store/key password was generated and supplied separately to the user; it is intentionally not stored in this public repository.
- Local `keytool -list` validation succeeded for the generated JKS, password, and alias.

## Remaining actions
1. User must add/update the Base64 keystore and password in GitHub Actions Secrets.
2. Confirm the existing filename and alias secrets match the values above; change them if they do not.
3. Run `WorldLab signed Android release build` manually and verify both APKs and signatures.
4. Keep the keystore and password out of source files, commits, logs, and screenshots.

## Access limitation
Connected GitHub access cannot write repository Actions secret values. Do not claim secrets are configured until the user has added them and a workflow run verifies signing.
