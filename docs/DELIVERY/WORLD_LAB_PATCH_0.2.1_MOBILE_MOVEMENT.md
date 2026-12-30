# World Lab Patch Record — Mobile Movement Fix

**Record type:** Per-release record populated from `docs/templates/WORLD_LAB_UPDATE_TEMPLATE.md`  
**Status:** Source implemented; version 0.2.1 debug candidate built and CI validation passed; production signing, publication and device update remain unverified/not performed.  
**Repository:** `PeareMichael/Pocket-Dude`  
**Branch:** `generation-two/interaction-installer-sprint`

## Identity and scope

- Change/release name: First World Lab update-system patch — mobile movement input fix.
- Exact base commit: `a7f932b32f45705aad76917a4cccd04827ff1a8c` (PackageInstaller stream-close fix; prior baseline).
- Candidate source commit: `b9584d5eb6b7bab0a84a41307ed31a577153e397`.
- Previous project metadata: Android package `org.worldlab.aisim`; version name `0.2.0-generation-two`; version code `2`.
- Candidate project metadata: Android package `org.worldlab.aisim`; version name `0.2.1`; version code `3`.
- Patch candidate version configured in source: `0.2.1`, version code `3` (commit `6ab83ef19f3bed457292bbd284fb524442553bd5`). The installed device baseline still needs verification before an update is attempted.
- Release channel: internal test only.
- Status: source implemented; CI tested; Android device update not tested.

### Objective

Fix mobile touch movement being intercepted by the full-screen settings overlay, and use this change as the first controlled test of the World Lab patch/update process.

### Included

- In `scripts/first_world.gd`, set the full-screen settings root to `Control.MOUSE_FILTER_IGNORE` so gameplay touch input can reach the player controller.
- Preserve the current world scope and existing gameplay features.
- Build and test the single bundled installer artifact.

### Explicitly excluded

- New gameplay features or world expansion.
- Changes to save-data format.
- Production signing, release publication or deployment.
- Claiming physical-device movement or update success without owner-device evidence.

## Product and platform identity

- Product: World Lab: AI Sim.
- Engine: Godot 4.8 in the current Generation Two CI workflow.
- Game application ID: `org.worldlab.aisim`.
- Current candidate game metadata: version `0.2.1`, version code `3` (source commit `6ab83ef19f3bed457292bbd284fb524442553bd5`).
- Installer application ID: `org.worldlab.aisim.installer`.
- Android build: arm64-v8a export; CI uses Java 17, Android SDK 35/36 and Gradle 8.9.
- Release channel: internal test.
- APK signer identity: latest CI workflow generates and uses a temporary Android debug keystore. This is not evidence of compatibility with the existing installed World Lab signer or the owner-approved Syntax signing identity.
- Manifest publisher key: no production key configured or verified by this build.

## Compatibility and data impact

- Package identity in project export configuration is `org.worldlab.aisim`.
- Current candidate CI APK is debug-signed using a temporary generated debug key; do not use it as an in-place update.
- Installed baseline version and signer on the owner's device: not verified.
- Save-data schema: unchanged by this source patch.
- Save/settings preservation: not yet tested on a device.
- Rollback: retain the previously installed APK; no rollback test performed.

## Architecture and implementation

- Affected file: `scripts/first_world.gd`.
- Change: set `root.mouse_filter = Control.MOUSE_FILTER_IGNORE` on the full-screen settings root.
- Existing native installer and Android PackageInstaller hand-off retained.
- PackageInstaller stream-close fix from commit `a7f932b32f45705aad76917a4cccd04827ff1a8c` remains in the build.
- No new dependencies.

## Security and privacy review

- The CI artifact is debug-signed, not verified as compatible with the production/installed signer.
- The native installer validation workflow's generated test keys are temporary test fixtures only.
- APK signing identity and update-manifest publisher identity are separate trust roles.
- No private key or secret values are recorded here.
- Do not hand this debug-signed candidate to the owner as an in-place update until signer continuity is proven.

## Test plan and evidence

| Requirement | Test/command | Exact source SHA | Run/artifact | Result | Limitation |
|---|---|---|---|---|---|
| Godot project import | Godot 4.8 headless import | `b9584d5eb6b7bab0a84a41307ed31a577153e397` | Run 52682252722 | PASS | CI only |
| Chair interaction/sit-stand/world scope | `tests/test_first_world.gd` | same | Run 52682252722 | PASS | CI only |
| Main scene smoke test | Godot headless smoke test | same | Run 52682252722 | PASS | CI only |
| Installer update-manifest generator/security tests | `worldlab-installer-ci.yml` | same | Run 52682252929 | PASS | Test keys only; not production signing |
| Installer unit tests and APK build | Gradle `testDebugUnitTest assembleDebug` | same | Run 52682252722 | PASS | Debug build |\n| Latest Generation Two regression tests and bundled installer build | Godot import, chair interaction/sit-stand/world scope, main-scene smoke test, Android export, bundled installer unit tests/build | `26c77fde9a0c78aeb622bec45c12cfb0f49519fd` | Run 52683063659 | PASS | Debug-signed APK; CI only |\n| Latest native installer security tests/build | Manifest signature tests, test-key generator checks, installer unit tests/build | same | Run 52683063597 | PASS | Test fixtures only; not production signing |
| Mobile touch movement on physical device | Owner-device gameplay test | same | Not run | NOT VERIFIED | Requires device test |
| In-place update over existing app | Android PackageInstaller update | same | Not run | NOT VERIFIED | Installed baseline and signer unknown |
| Save/settings preservation | Before/after device comparison | same | Not run | NOT VERIFIED | No device evidence |

## Release pipeline

- Game build workflow: `.github/workflows/generation-two-interaction.yml`.
- Installer validation workflow: `.github/workflows/worldlab-installer-ci.yml`.
- Initial movement-fix source SHA: `b9584d5eb6b7bab0a84a41307ed31a577153e397`.\n- Version bump SHA: `6ab83ef19f3bed457292bbd284fb524442553bd5`.\n- Latest validated source SHA: `26c77fde9a0c78aeb622bec45c12cfb0f49519fd`.
- Game build run: https://github.com/PeareMichael/Pocket-Dude/actions/runs/52682252722 — completed successfully.
- Installer validation run: https://github.com/PeareMichael/Pocket-Dude/actions/runs/52682252929 — completed successfully.
- Bundled installer artifact: `world-lab-generation-two-installer-apk`, artifact ID `18212870467`, archive SHA-256 `2f550a33ba1e3001b01bf5ce1c0373a962b0235f18c9efea0e7a9b70111d13b9`, expires 2027-01-06.
- This archive digest is the GitHub artifact ZIP digest, not the embedded game APK digest.
- The workflow bundles the exact game APK and checksum inside the installer, but builds the game with a temporary debug keystore.
- No signed production update manifest or production-signed APK was produced.

## Installation and device acceptance

- Installer hand-off: Android system PackageInstaller; user confirmation required.
- Installed prior version and signer: not yet read from device.
- Candidate APK version/signer: version `0.2.1`, code `3`; latest rebuilt artifact is available from run `52683063659` but is temporary debug-signed. The prior `0.2.0-generation-two`, code `2` artifact is also temporary debug-signed; neither establishes Syntax signer continuity.
- First install result: not tested in this record.
- In-place update result: not tested.
- Save/world/settings preservation: not tested.
- Physical-device acceptance: **Not performed — no owner-device acceptance claimed.**

## Rollback and recovery

- Keep the currently installed app untouched until the update candidate's package, version and signing identity are verified.
- If Android rejects the update, do not uninstall the existing app or clear its data as a workaround.
- Use the previously installed known-good package as the recovery baseline.
- No device rollback test performed.

## Approval gates

| Action | Status |
|---|---|
| Source implementation | Completed in commit `b9584d5eb6b7bab0a84a41307ed31a577153e397` |
| CI build/test | Passed in runs above |
| Production APK signing | Not performed; signer continuity must be verified |
| Manifest signing | Not performed |
| Publication | Not authorised/performed |
| Device installation | Owner action required after a compatible candidate exists |
| Final acceptance | Pending owner-device evidence |

## Completion report

- Verified outcome: the movement-input fix is committed and both CI workflows pass.
- Exact source branch/commit for the latest successful build: `generation-two/interaction-installer-sprint` / `26c77fde9a0c78aeb622bec45c12cfb0f49519fd` (includes the movement fix and version `0.2.1`, code `3`).
- Latest bundled installer artifact: `world-lab-generation-two-installer-apk`, artifact ID `18212702178`; contains a temporary debug-signed game APK and is not approved for in-place update.
- Known limitations: the `0.2.1` version bump is committed and its debug APK/installer artifacts have been rebuilt; installed baseline is not verified; production signer compatibility is not verified; no physical-device test has been performed.
- Next actions: safely verify that all five already-existing Syntax signing secrets are provisioned and match the pinned APK certificate and RSA publisher public key; produce a signed v0.2.0 baseline and signed v0.2.1 candidate without exposing secrets; verify package/version/certificate/hash; obtain separate explicit approval before public release publication; then install the signed baseline and perform the owner-confirmed in-place update and data-preservation tests. Do not use the debug artifacts for an in-place update.
- Final state: **implemented and CI-tested; not signed for production, not published, not installed as an update, and not accepted on device.**
