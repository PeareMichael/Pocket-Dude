# WorldLab signing setup — handoff record

Status: **saved signing identities recovered and public trust configuration verified**. Signed build and on-device update validation are still pending.

## User-approved signing decision

- WorldLab uses its own saved Android release keystore and its own Ed25519 update-manifest signing key.
- Do not use, copy, replace, or modify Syntax signing keys for WorldLab.
- Do not generate replacement WorldLab keys or rotate the saved identities.
- Keep all private key material out of chat, repository files, commits, logs, and screenshots.
- Do not publish a GitHub release without the user's explicit approval.

## Recovered saved identity

The user's private Library file `WORLDLAB-GITHUB-SECRETS.txt` was recovered and inspected locally. Its private values were not printed into chat or committed.

- Android keystore filename: `worldlab-release.keystore`
- Android key alias: `worldlabrelease`
- Android keystore format: JKS
- Update-manifest key: Ed25519, PKCS#8 private-key encoding
- Android certificate SHA-256: `fffd658983c2149b881b69cd065324ef263664794d33c356ab1f56536876dfad`
- Ed25519 public key (Base64 SubjectPublicKeyInfo): `MCowBQYDK2VwAyEAGooRyl2RT5prZOR95MdW3lmXbr8USZ4GMf4IrbZzrCo=`

The public values above were independently derived from the saved private material locally and matched the values pinned in the installer configuration. The private key and keystore bytes remain private.

## Exact GitHub Actions secret names

The saved file contains these five names and corresponding values:

1. `WORLDLAB_ANDROID_KEYSTORE_BASE64`
2. `WORLDLAB_ANDROID_KEYSTORE_PASSWORD`
3. `WORLDLAB_ANDROID_KEY_ALIAS`
4. `WORLDLAB_ANDROID_KEYSTORE_FILENAME`
5. `WORLDLAB_UPDATE_SIGNING_PRIVATE_KEY_PKCS8_BASE64`

The release workflow now uses these exact names. The GitHub Secrets API is not available through the current connection, so the existence/current values of repository secrets cannot be independently inspected. A successful signed workflow run is the evidence required to confirm Actions can consume them.

## Repository implementation

Repository: `PeareMichael/Pocket-Dude`

- Release workflow on `main`: `.github/workflows/publish-worldlab-signed-update.yml`
- Installer trust configuration on `generation-two/interaction-installer-sprint`: `installer/app/src/main/java/org/worldlab/installer/WorldLabUpdateConfig.java`
- Manifest verifier: `installer/app/src/main/java/org/worldlab/installer/WorldLabUpdateManifest.java`
- APK signer verifier: `installer/app/src/main/java/org/worldlab/installer/WorldLabSignerVerifier.java`
- Manifest generator: `scripts/create_world_lab_update_manifest.sh`

The installer pins the WorldLab Android certificate and the WorldLab Ed25519 publisher public key independently. The signed-release workflow checks the APK package/version, verifies the APK signer fingerprint, derives and checks the publisher public key, and creates the signed manifest. Publication remains a separate manual action.

## Update test sequence

1. Build and install the original Generation Two v0.2.0 baseline, signed with the saved WorldLab Android keystore.
2. Record installed package, version, signer, and a test save/settings state.
3. Build/sign the v0.2.1 movement-fix patch using the same WorldLab Android keystore.
4. Publish the APK and matching Ed25519-signed manifest only after explicit approval.
5. Use the installer to discover, download, verify, and hand off the patch to Android's normal user-confirmed installer.
6. Verify version 3 / v0.2.1 is installed and the existing app data/settings remain intact.
7. Verify invalid signatures, digest mismatch, wrong package, downgrade, and interrupted download fail safely.

Do not uninstall the baseline during this test. Do not claim the update system is complete until the real device update and data-retention checks pass.
