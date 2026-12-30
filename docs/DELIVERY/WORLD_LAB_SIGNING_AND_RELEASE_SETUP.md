# World Lab release signing setup

This process creates two independent World Lab identities:
- Android APK signer: used to sign the installable game package and preserve Android's in-place update identity.
- Update-manifest publisher: used to sign the release metadata verified by the installer.

Never reuse Syntax keys. Never commit private keys, keystores, passwords, or the generated `github-secrets.env` file.

## 1. Generate the keys on a trusted computer or private Termux environment

Install OpenSSL and a Java 17 JDK (including `keytool`). From the repository root, run:

```bash
bash scripts/generate_world_lab_signing_keys.sh
```

The script creates a private `worldlab-signing/` folder. Back it up securely before using it. The Android keystore and update private key are irreplaceable: losing either prevents future compatible updates. Keep at least two encrypted backups under your control.

The script prints two public values in `worldlab-signing/public-config.txt`:
- `PUBLISHER_PUBLIC_KEY_BASE64`
- `APK_SIGNER_SHA256`

These public values must be copied into `installer/app/src/main/java/org/worldlab/installer/WorldLabUpdateConfig.java`. They are not secrets.

## 2. Add private material as GitHub Actions secrets

Authenticate GitHub CLI with repository access, then run the loop printed by the generator. It uploads these repository secrets without putting their values in shell history:
- `WORLDLAB_ANDROID_KEYSTORE_B64`
- `WORLDLAB_ANDROID_KEYSTORE_PASSWORD`
- `WORLDLAB_ANDROID_KEY_ALIAS`
- `WORLDLAB_ANDROID_KEY_PASSWORD`
- `WORLDLAB_UPDATE_PRIVATE_KEY_B64`

Do not paste private values into chat, issues, commits, or workflow logs.

## 3. Publish a signed release

After the public values have been committed and all five Actions secrets are present:
1. Open the [Publish signed World Lab update workflow](https://github.com/PeareMichael/Pocket-Dude/actions/workflows/publish-worldlab-signed-update.yml).
2. Run it against successful game build run `52661293761`.
3. Use a new release tag and a version code greater than the installed package's version code.
4. Check that the workflow signs and verifies the APK, creates the signed manifest, and publishes both release assets.

The workflow must not be run before the public trust values and private Actions secrets match. It publishes a public GitHub release, so treat that as a deliberate release action.

## 4. Device validation required

Before calling the updater production-ready:
- Install the signed APK on a test Android device.
- Create a test save and record its state.
- Publish a later signed version with the same Android application ID and APK signing key.
- Use the installer to discover, download, verify and hand off the update to Android's user-confirmed installer.
- Confirm the app updates in place, the save remains intact, and the installed version is reported correctly.
- Test invalid signatures, digest mismatch, wrong package, downgrade and interrupted download paths.

The current debug APKs are not compatible evidence for this production signing/update test. Do not uninstall a valuable existing installation as a workaround; test with a disposable profile/device until signing continuity is established.
