# World Lab release signing setup

**Status:** World Lab's own saved signing identities are the only approved identities for World Lab. Do not use Syntax keys, generate replacement keys, or rotate the saved World Lab keys.

## Public trust configuration

The public Android certificate SHA-256 fingerprint and Ed25519 update-publisher public key are pinned in:

`installer/app/src/main/java/org/worldlab/installer/WorldLabUpdateConfig.java`

Both public values were derived from the saved World Lab signing setup and read back into the installer configuration. The Android APK signer and update-manifest publisher key are separate trust roles and are verified independently.

## GitHub Actions secrets

The signed-update workflow consumes the existing five World Lab repository secrets:

- `WORLDLAB_ANDROID_KEYSTORE_BASE64`
- `WORLDLAB_ANDROID_KEYSTORE_PASSWORD`
- `WORLDLAB_ANDROID_KEY_ALIAS`
- `WORLDLAB_ANDROID_KEYSTORE_FILENAME`
- `WORLDLAB_UPDATE_SIGNING_PRIVATE_KEY_PKCS8_BASE64`

The workflow decodes the saved JKS keystore and Ed25519 PKCS#8 private key in the runner's temporary workspace. It does not print secret values, commit them, or upload them as artifacts. The keystore alias and filename are checked; the keystore password is used as the private-key password.

## Verification before release

The manual workflow must:
1. Require all five secrets and fail closed if any are absent.
2. Sign the tested APK with the existing World Lab JKS keystore.
3. Compare the signed APK certificate fingerprint with the public pin in the installer.
4. Derive the Ed25519 public key from the saved private key and compare it with the installer pin.
5. Create and verify an Ed25519-signed update manifest.
6. Publish the APK and matching manifest together only when separately authorised.

The workflow is not permission to publish automatically. Keep publication manual and approval-gated.

## Device validation required

Before calling the updater production-ready:
- Confirm the baseline app is installed and record its package, version and signer.
- Create a test save and record its state.
- Sign a higher-version APK using the same World Lab keystore.
- Discover, download, verify and hand off the patch to Android's user-confirmed installer.
- Confirm the app updates in place, the save remains intact, and the installed version is reported correctly.
- Test invalid signatures, digest mismatch, wrong package, downgrade and interrupted download paths.

Do not uninstall an existing installation as a workaround. Keep the current app and save data intact.
