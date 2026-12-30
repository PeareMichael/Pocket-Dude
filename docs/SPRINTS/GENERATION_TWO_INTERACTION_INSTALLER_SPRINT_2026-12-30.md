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
| Implement reusable interaction targeting and on-screen prompt/icon | 20 | Implemented; validation pending | `scripts/interaction_controller.gd`, `scripts/chair_interactable.gd` |
| Implement chair sit/stand state, player pose/camera handling and safe return to movement | 15 | Implemented; validation pending | `scripts/player_controller.gd`; movement constants retained |
| Add automated interaction/scope regression tests and run Godot CI | 10 | Passed | `tests/test_first_world.gd`; GitHub Actions run #52659568556 passed import, sit/stand/scope test and scene smoke test; Android export continues |
| Adapt/build native World Lab installer dashboard and integrate with app delivery | 15 | Implemented in source; build validation pending | `installer/app` native dashboard, Android manifest, Gradle module and install-status receiver |
| Implement genuine update discovery, download, verification, Android hand-off and recovery | 20 | Core implementation added; trust configuration and validation pending | `WorldLabUpdateConfig`, `WorldLabUpdateManifest`, `WorldLabUpdateService`; publisher public key intentionally unset, so checks fail closed until configured |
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

## Current installer implementation and blocker\nThe isolated branch now contains a native installer dashboard, GitHub latest-release discovery, strict signed-manifest parsing, APK digest/package/version checks, signer continuity for upgrades, and Android PackageInstaller hand-off. Unit tests for signed-manifest acceptance/tampering/host policy have been added. The dedicated World Lab publisher public key is intentionally not embedded or fabricated; until its public key is configured and a matching signed release is published, update discovery fails closed and cannot yet be described as operational. CI compilation/test results are pending.\n\n## Evidence boundary
The Generation One Android debug APK and CI are verified. The previous World Lab installer branch contains an early standalone installer prototype that bundles a fixed APK and checksum; this does not establish genuine update discovery, signed-manifest validation, update download, signer continuity or save-preserving in-place update acceptance. Those gaps must be closed before claiming a working update installer.

## Progress
**60/100 points (60%).** The isolated branch/baseline verification (5), installer-source audit (10), reusable interaction controller/prompt implementation (20), chair sit/stand implementation (15), and automated interaction/scope regression checks (10) are complete. GitHub Actions run #52659568556 passed Godot import, interaction/sit-stand/scope tests and main-scene smoke test. Android APK export is still in progress. Installer/update implementation remains outstanding. Installer/update implementation remains outstanding.

## Next action
Implement the reusable interaction target/prompt layer and chair sit/stand behaviour without changing the existing movement tuning.
