# Generation Two Interaction and Installer Sprint — 2026-12-30

## Sprint objective
Keep the Generation One world footprint and exactly one chair. Preserve the existing smooth first-person movement. Add a reusable interaction-control foundation with a visible icon/prompt when the chair is in range, and support sitting down and standing up. Deliver a World Lab Android installer with genuine, verified in-place update capability.

**Budget:** 60 minutes.  
**Progress model:** exactly 100 weighted points.  
**Baseline:** Generation One playable-world branch at `762a96a803373961c31e982e7de17182d7570508`. Prior work is not counted.  
**Working branch:** `generation-two/interaction-installer-sprint`.

## Weighted work plan

| Work package | Weight | Status | Evidence |
|---|---:|---|---|
| Create isolated Generation Two branch and verify Generation One baseline | 5 | Complete | Branch created from exact Generation One closeout commit; scene/controller read back |
| Audit existing installer prototype and identify real update gaps | 10 | Complete | Prior installer branch source inspected; it is a bundled-APK installer prototype, not a genuine update service |
| Implement reusable interaction targeting and on-screen prompt/icon | 20 | Complete | `scripts/interaction_controller.gd`, `scripts/chair_interactable.gd`; Godot test passed in run #52659969110 |
| Implement chair sit/stand state, player pose/camera handling and safe return to movement | 15 | Complete | `scripts/player_controller.gd`; sit/stand test passed in run #52659969110; movement constants retained |
| Add automated interaction/scope regression tests and run Godot CI | 10 | Passed | `tests/test_first_world.gd`; Generation Two run #52659969110 passed import, one-chair/prompt/sit-stand tests and scene smoke test |
| Adapt/build native World Lab installer dashboard and integrate with app delivery | 15 | Complete | `installer/app`; successful build and upload in Actions run #52661088165; artifact #18204115618 |
| Implement update discovery, download, manifest verification, APK validation and Android hand-off | 10 | Complete as code and unit tests | `WorldLabUpdateConfig`, `WorldLabUpdateManifest`, `WorldLabUpdateService`, `WorldLabSignerVerifier`; Actions run #52660762397 passed `testDebugUnitTest` and `assembleDebug` |
| Build and test secure signing-key generation and gated release workflow | 5 | Complete as tooling | `scripts/generate_world_lab_signing_keys.sh`, `.github/workflows/publish-worldlab-signed-update.yml`, `docs/DELIVERY/WORLD_LAB_SIGNING_AND_RELEASE_SETUP.md`; key generator tested locally in an isolated temporary directory |\n| Provision the existing SYNTAX signing identities in Pocket-Dude, publish signed release and verify Android in-place update/save preservation | 5 | Partially unblocked; secure secret provisioning and device test remain | Public trust pins and workflow-side key-match checks are committed. The five existing SYNTAX secret values must be securely added to Pocket-Dude Actions; no signed release or physical-device update evidence yet |
| Record evidence, read back branch and close sprint checkpoint | 5 | Checkpoint records maintained and read back; final closeout pending | This sprint record and branch evidence are being updated at each verified milestone |
| **Total** | **100** |  |  |

## Non-negotiable constraints
- Preserve the current world footprint; do not expand the environment.
- Exactly one chair; do not add any other world objects or interactables.
- Preserve the current smooth movement feel; avoid movement tuning unless a regression is evidenced.
- No visible player body/hands/avatar.
- The chair interaction must be reusable as the first implementation of a general interaction-control system.
- The prompt/icon appears only when the chair is a valid interaction target.
- Interact toggles sitting and standing. While seated, movement is disabled safely; standing restores normal movement.
- Installer/update code remains isolated from game scene/simulation logic.
- Preserve world saves during compatible in-place app updates.
- Use Android's normal user-confirmed installation flow; no silent install claims.
- No production signing secrets, credentials, public release, deployment or irreversible signing actions.
- Keep all work on the isolated Generation Two branch; do not merge to main or alter the Syntax repository.

## Current installer implementation and blocker
The isolated branch now contains a native installer dashboard, GitHub latest-release discovery, strict signed-manifest parsing, APK digest/package/version checks, independent APK signer pinning, signer continuity for upgrades, Android PackageInstaller hand-off and post-install version verification. The installer APK compiled, its manifest/signer unit tests and signed-manifest generator test passed, and artifact #18204115618 uploaded successfully in run #52661088165. The signed-manifest generator is now covered by a separate CI test. The public SYNTAX RSA publisher key and Android signer fingerprint are pinned; the release workflow now verifies that the private signing material supplied through Pocket-Dude Actions secrets matches those public pins. Until the five existing SYNTAX secret values are provisioned in Pocket-Dude and a matching signed release is validated, update/install checks fail closed and no real in-place update is claimed.

## Evidence boundary
The Generation One Android debug APK and CI are verified. The previous World Lab installer branch contains an early standalone installer prototype that bundles a fixed APK and checksum; this does not establish genuine update discovery, signed-manifest validation, update download, signer continuity or save-preserving in-place update acceptance. Those gaps must be closed before claiming a working update installer.

## Progress
**85/100 points (85%).** The isolated branch/baseline verification (5), installer-source audit (10), reusable interaction controller/prompt implementation (20), chair sit/stand implementation (15), automated interaction/scope regression checks (10), native installer build (15), and core signed-update implementation/unit tests (10) are complete. Generation Two GitHub Actions run #52659969110 passed Godot import, one-chair/prompt/sit-stand tests and main-scene smoke test. Native installer build and upload passed; Generation Two game APK export and artifact upload also passed in run #52661293761. Signing tooling and the gated release workflow are implemented; public trust pins and private/public identity-match checks are now committed. The remaining 5 points require secure provisioning of the already-existing SYNTAX private identities as Pocket-Dude Actions secrets, a signed release after explicit release approval, and a real Android in-place update/save-preservation test. Final closeout remains outstanding.

## Next action
Owner has explicitly directed reuse of the existing SYNTAX signing identities. Public trust pins and workflow-side identity checks are committed. Next, securely provision the corresponding five existing SYNTAX private values as `WORLDLAB_*` Actions secrets in Pocket-Dude. Do not run the World Lab key generator. After secret provisioning, obtain explicit release approval before running the public signed-release workflow using game build run `52661293761`, then perform the real Android in-place update/save-preservation test before final sprint closeout.


## Latest checkpoint evidence — 2026-12-30
- Generation Two interaction, one-chair scope, sit/stand prompt and scene smoke tests passed in run #52661293761.
- Native installer CI run #52661088165 passed the signed-manifest generator verification, manifest/signer unit tests, installer APK build and artifact upload. Installer artifact #18204115618 (19,892 bytes; SHA-256 `27a419dd1f6611a52c029eb1674e9bf4eb8fd73a17740a09c7e278af8d682e80`).
- Generation Two playable-world run #52661293761 passed Android export and artifact upload. Game artifact #18204430745 (27,257,373 bytes; SHA-256 `ba74681694e8dc38adb8cc663397b93dc2de615affcb2a2fea09e467f79f448e`).
- First native installer compile attempt failed in run #52659969110 because a signer-comparison block contained literal escaped newline characters. Corrected in commit `4c5d2ab76e7b0f58f1c93b3c41a9ad477ec91318`.
- Post-install result reporting checks the installed World Lab package/version and restores status after Activity recreation. GitHub release-asset redirects are restricted to trusted HTTPS hosts.
- The SYNTAX RSA publisher public key and Android signer SHA-256 fingerprint are now pinned in `WorldLabUpdateConfig.java`; the workflow checks that supplied private material matches those pins.
- The Generation Two APK is a CI debug build signed with a temporary runner-generated debug keystore. It is not guaranteed to update a Generation One debug installation in place. Do not uninstall an existing build if its data must be preserved; wait for the stable World Lab signing identity and signed update path. Update/install checks fail closed until the owner-approved SYNTAX signing identities are provisioned as Pocket-Dude Actions secrets and used in a signed release. No signed release or real in-place update/save-preservation device test has been performed. Private secret provisioning and device validation remain pending.
- Signing setup tooling and release workflow are committed on this isolated branch. The latest code head is recorded by GitHub after this checkpoint update.
- Latest post-signing-handoff CI on commit `34bb1d0a3f112dbdeb730c41c8d7d8679f229fbf` passed: Generation Two interaction checks and Android build run #52663167182 (run 71), and native installer validation run #52663167243 (run 30). Both jobs completed successfully on the working branch.
- **Progress remains 85/100**. The remaining work is signing identity configuration, signed release creation, physical Android in-place update/save-preservation testing and final sprint closeout.
