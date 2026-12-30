# World Lab release signing setup

**Signing decision:** The owner has explicitly directed World Lab to reuse the existing SYNTAX signing identities. This supersedes the earlier World Lab-specific key-generation plan. Do not generate new World Lab signing identities.

## 1. Reused public trust identities

World Lab reuses the existing SYNTAX Android APK signing certificate and RSA update-manifest publisher key:

- Android signer SHA-256: `03:27:C1:6D:DF:E9:4A:05:F8:D9:07:CB:51:52:2E:DB:02:B1:12:EF:B5:48:0C:11:EE:EF:EB:08:17:E4:D3:BC`
- Update publisher public key: the RSA public key pinned in `installer/app/src/main/java/org/worldlab/installer/WorldLabUpdateConfig.java`, sourced from the SYNTAX app's `browser_update_public_key`.
- The separate SYNTAX plugin-publisher Ed25519 public key is **not** used; World Lab's current manifest verifier requires RSA.

The Android package IDs remain distinct: SYNTAX is `com.pearemichael.syntax`; World Lab is `org.worldlab.aisim`. Reusing a certificate does not change either package ID.

## 2. Securely provision the existing private material

Private values must never be committed, pasted into chat, placed in logs, or copied through an insecure channel. The GitHub connector cannot read or transfer Actions secret values between repositories. Therefore, add the same existing SYNTAX secret values to the `PeareMichael/Pocket-Dude` repository's Actions secrets using GitHub's secure secret UI or GitHub CLI in a trusted local environment.

Create these five World Lab repository secrets, using the corresponding already-existing SYNTAX values:

| World Lab repository secret | Source SYNTAX secret |
|---|---|
| `WORLDLAB_ANDROID_KEYSTORE_B64` | `SYNTAX_DEV_ANDROID_KEYSTORE_BASE64` |
| `WORLDLAB_ANDROID_KEYSTORE_PASSWORD` | `SYNTAX_DEV_ANDROID_KEYSTORE_PASSWORD` |
| `WORLDLAB_ANDROID_KEY_ALIAS` | `SYNTAX_DEV_ANDROID_KEY_ALIAS` |
| `WORLDLAB_ANDROID_KEY_PASSWORD` | `SYNTAX_DEV_ANDROID_KEY_PASSWORD` |
| `WORLDLAB_UPDATE_PRIVATE_KEY_B64` | `SYNTAX_UPDATE_MANIFEST_PRIVATE_KEY_BASE64` |

Use the exact same existing secret values; do not generate or rotate them. GitHub Actions secrets are repository-scoped, so the values must be provisioned separately in Pocket-Dude. Never print or disclose them. If a source secret is unavailable, stop and report the missing item rather than generating a replacement.

## 3. Verification before any release

The World Lab workflow must:
1. Require all five secrets.
2. Open the supplied Android keystore and verify that the alias is a private-key entry whose certificate SHA-256 matches the pinned SYNTAX fingerprint.
3. Derive the publisher public key from the supplied private key and compare it with the public key pinned in `WorldLabUpdateConfig.java`.
4. Sign and independently verify the APK and update manifest.
5. Fail closed on missing or mismatched material.

The workflow has a manual dispatch trigger and publishes a public GitHub release. Updating trust configuration or adding secrets does not itself authorize running that release workflow. Obtain explicit release approval before publishing.

## 4. Device validation required

Before calling the updater production-ready:
- Install the signed APK on a test Android device.
- Create a test save and record its state.
- Publish a later signed version with the same World Lab package ID and reused Android signing identity.
- Use the installer to discover, download, verify and hand off the update to Android's user-confirmed installer.
- Confirm the app updates in place, the save remains intact, and the installed version is reported correctly.
- Test invalid signatures, digest mismatch, wrong package, downgrade and interrupted download paths.

Do not uninstall an existing installation as a workaround. Use a disposable test profile/device until signing continuity is established.
