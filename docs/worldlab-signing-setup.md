# WorldLab Android release signing

Status: implementation prepared on `worldlab-release-signing-clean`; repository secrets and a successful workflow run are still required.

## Workflow

- `.github/workflows/worldlab-signed-android.yml`
- Manual trigger only (`workflow_dispatch`).
- Builds signed Compatibility and Mobile APKs and uploads short-lived Actions artifacts for review.
- Does not create a GitHub Release, publish to a store, deploy, or merge anything.

## Required repository secrets

Create these four GitHub Actions secrets in `PeareMichael/Pocket-Dude`:

1. `WORLDLAB_ANDROID_KEYSTORE_BASE64` — base64-encoded WorldLab JKS keystore.
2. `WORLDLAB_ANDROID_KEYSTORE_PASSWORD` — keystore password. The key uses the same password, so a separate key-password secret is not needed.
3. `WORLDLAB_ANDROID_KEY_ALIAS` — `worldlabrelease`.
4. `WORLDLAB_ANDROID_KEYSTORE_FILENAME` — `worldlab-release.keystore`.

Secret values are provided separately to the repository owner. Never commit them, print them in workflow logs, or store them in repository files.

## Security and verification

- This is a newly generated WorldLab signing identity, separate from Syntax.
- The workflow validates the restored JKS and alias before exporting.
- APK signatures are checked with Android `apksigner`.
- Artifacts are for review only. No release or publication is authorised.
- Keep this keystore and its password backed up securely. Replacing the signing identity after distributing builds can prevent Android updates from installing over existing builds.

## Current limitation

The workflow has not yet been run with repository secrets. Do not claim release signing is operational until a successful Actions run verifies both signed APKs.
