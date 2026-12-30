# WorldLab Android release and update signing

**Status:** Signing implementation prepared on `worldlab/release-signing-setup`. Fresh WorldLab-only keys have been generated for initial configuration; GitHub secrets still need to be entered and the workflow run verified.

## Design copied from the SYNTAX signing pattern

WorldLab uses its own permanent identities. No SYNTAX private key, keystore, password, alias, certificate or update-signing key is reused.

- Android APK identity: a dedicated JKS keystore with alias `worldlabrelease`.
- Update metadata identity: a separate Ed25519 private key stored only as a GitHub Actions secret.
- Public update-verification key: `signing/worldlab-update-public-key.base64`, safe to keep in source control.
- The workflow checks that the restored Android keystore has a private-key entry, validates the alias/password, and compares its SHA-256 certificate fingerprint with the pinned WorldLab identity (`6365439970415AC4E704D0EF133B8A0451115DC8318FF0C0F2C595C3E18F54B5`). It also checks that the Ed25519 private key matches the pinned public key.
- Each APK is verified with Android `apksigner`; each update manifest is signed and then independently verified with the Ed25519 keypair.
- APKs, signed manifests, public key and evidence are uploaded as a seven-day review artifact only.

## Five GitHub Actions repository secrets

Create these in `PeareMichael/Pocket-Dude` under Settings → Secrets and variables → Actions:

1. `WORLDLAB_ANDROID_KEYSTORE_BASE64` — Base64-encoded dedicated WorldLab JKS keystore.
2. `WORLDLAB_ANDROID_KEYSTORE_PASSWORD` — password for the keystore and its private-key entry.
3. `WORLDLAB_ANDROID_KEY_ALIAS` — exact value `worldlabrelease`.
4. `WORLDLAB_ANDROID_KEYSTORE_FILENAME` — exact value `worldlab-release.keystore`.
5. `WORLDLAB_UPDATE_SIGNING_PRIVATE_KEY_PKCS8_BASE64` — Base64-encoded Ed25519 PKCS#8 private key.

The five values are delivered separately in the owner's private setup bundle. Never commit the bundle, keystore, private key or passwords. Never print secret values in workflow logs.

## Update manifest format

The workflow creates one signed manifest for each Android variant. The Ed25519 signature covers these exact newline-separated fields, in order:

1. package name
2. version code
3. version name
4. APK filename
5. APK SHA-256

The JSON manifest carries those values plus the Base64 signature. A future in-app updater must pin/use the repository public key and verify this signature and APK hash before trusting an update. This repository change creates signed update metadata; it does **not** yet implement an in-app download/install updater.

## Release and approval boundary

- Manual workflow trigger only (`workflow_dispatch`).
- No GitHub Release creation, store publication, deployment, merge or installation.
- The artifact is for review and expires after seven days.
- Keep the same Android keystore and both passwords for every future Android update. Losing the keystore prevents normal update compatibility.
- Keep a secure offline backup of the Android keystore and credential bundle. The repository contains only the public update key.

## Verification still required

The workflow has not yet run with the five repository secrets. Do not claim signing is operational until a successful run confirms both APK signatures and both update-manifest signatures.
