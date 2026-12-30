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
| Configure publisher key and APK signer pin, publish a signed release, and verify in-place update/save preservation on Android | 10 | Blocked / not started | Both trust pins remain unset; no signed release or physical-device update evidence yet |
| Record evidence, read back branch and close sprint checkpoint | 5 | Not started | Pending |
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
The isolated branch now contains a native installer dashboard, GitHub latest-release discovery, strict signed-manifest parsing, APK digest/package/version checks, independent APK signer pinning, signer continuity for upgrades, Android PackageInstaller hand-off and post-install version verification. The installer APK compiled, its manifest/signer unit tests and signed-manifest generator test passed, and artifact #18204115618 uploaded successfully in run #52661088165. The signed-manifest generator is now covered by a separate CI test. The dedicated World Lab publisher public key and APK signer fingerprint are intentionally unset; until owner-approved identities and a matching signed release are configured, update/install checks fail closed and no real in-place update is claimed.

## Evidence boundary
The Generation One Android debug APK and CI are verified. The previous World Lab installer branch contains an early standalone installer prototype that bundles a fixed APK and checksum; this does not establish genuine update discovery, signed-manifest validation, update download, signer continuity or save-preserving in-place update acceptance. Those gaps must be closed before claiming a working update installer.

## Progress
**85/100 points (85%).** The isolated branch/baseline verification (5), installer-source audit (10), reusable interaction controller/prompt implementation (20), chair sit/stand implementation (15), automated interaction/scope regression checks (10), native installer build (15), and core signed-update implementation/unit tests (10) are complete. Generation Two GitHub Actions run #52659969110 passed Godot import, one-chair/prompt/sit-stand tests and main-scene smoke test. Native installer build and upload passed; Generation Two game APK export still needs completion. Publisher key and APK signer fingerprint configuration, signed release publication, in-place update/save-preservation device testing, and final closeout remain outstanding.

## Next action
Prepare the owner-approved World Lab signing identity configuration, then perform a signed in-place update and save-preservation test on Android before final sprint closeout.


## Latest checkpoint evidence — 2026-12-30
- Interaction/sit-stand/prompt automation passed in CI runs before Android build steps: runs #52659969110 and #52660214635 both completed Godot import, scope/interaction test and scene smoke test before their installer/build attempts or later cancellation.
- First native installer compile attempt failed in run #52659969110 because a signer-comparison block contained literal escaped newline characters. Corrected in commit `4c5d2ab76e7b0f58f1c93b3c41a9ad477ec91318`.
- Post-install result reporting now checks the installed World Lab package/version and restores the status after Activity recreation.
- The update service now allows the query-bearing HTTPS redirects used by GitHub release asset hosts while retaining host allow-list checks.
- The dedicated publisher public key and APK signing-certificate SHA-256 pin are both deliberately blank. Update/install checks therefore fail closed until the owner-approved World Lab signing identities are configured. The standalone installer build and unit tests passed in run #52660762397; artifact #18202994670 is a debug APK, expires 2027-01-06.
- Latest code head before this sprint-record update: `ce59c76b4db2a7f485d2e7499c02f57f12d383ee`.
- Installer CI run #52660762397 passed all steps, including security unit tests, APK build and artifact upload. Run #52660948145 passed the signed-manifest generator verification step; its later Gradle step was cancelled by a newer commit. Fresh installer CI run #52661054991 is queued.
- **Progress is 85/100** because the native installer build and core security tests passed, but the signed release trust configuration and real in-place update/save-preservation device test remain outstanding.
