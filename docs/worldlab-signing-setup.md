# WorldLab Android release signing

Status: implementation prepared on `worldlab/release-signing-setup`; secrets still need to be entered and the workflow run verified.

## Workflow

- `.github/workflows/worldlab-signed-android.yml`
- Manual trigger only (`workflow_dispatch`).
- Builds signed Compatibility and Mobile APKs and uploads them as a short-lived Actions artifact for review.
- Does not create a GitHub Release, publish to a store, deploy, or merge anything.

## Required GitHub Actions repository secrets

Create these four secrets in `PeareMichael/Pocket-Dude`:

1. `WORLDLAB_ANDROID_KEYSTORE_BASE64` — base64-encoded WorldLab JKS keystore.
2. `WORLDLAB_ANDROID_KEYSTORE_PASSWORD` — keystore password; the generated key uses the same password, so no separate key-password secret is required.
3. `WORLDLAB_ANDROID_KEY_ALIAS` — `worldlabrelease`.
4. `WORLDLAB_ANDROID_KEYSTORE_FILENAME` — `worldlab-release.keystore`.

Values are supplied separately to the repository owner and must never be committed, printed in workflow logs, or stored in repository files.

## Security and verification

- The WorldLab signing identity is newly generated and separate from Syntax.
- The workflow validates the restored JKS keystore and alias before export.
- The workflow verifies APK signatures and uploads artifacts for review only.
- Do not publish or release without explicit owner approval.
- Do not rotate or replace this keystore after distributing signed builds; Android update compatibility depends on retaining the same signing identity and private key.

## Current limitation

The workflow has been committed to the setup branch but has not yet been executed with repository secrets. A successful workflow run is required before claiming release signing is operational.
