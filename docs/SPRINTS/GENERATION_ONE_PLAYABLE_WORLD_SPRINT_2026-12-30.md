# Generation One Playable-World Sprint — 2026-12-30

## Sprint objective
Deliver the smallest playable Generation One world: a first-person 3D space containing exactly one chair. No house, bed, sofa, garden, visible player body/hands/avatar or AI people/agents.

**Budget:** 60 minutes.  
**Progress model:** exactly 100 weighted points. Points represent completed work, not elapsed time.  
**Baseline:** 0/100 at sprint start. Work completed in the previous installer-preparation sprint is excluded.

## Weighted work plan and current evidence

| Work package | Weight | Status | Evidence |
|---|---:|---|---|
| Inspect and reuse the existing Godot 4.8 feasibility foundation; create an isolated Generation One branch | 10 | Complete | Feasibility project and Android CI/export setup inspected; branch created from the prior verified World Lab preparation head |
| Implement the first-person world scene, environment, walkable ground and exactly one chair with collision | 25 | Implemented; CI validation passed | `scenes/first_world.tscn`, `scripts/first_world.gd` |
| Implement first-person movement and look controls for keyboard/mouse and Android touch | 25 | Implemented; project import and scene validation passed | `scripts/player_controller.gd` |
| Add Android debug export preset with stable package identity | 10 | Implemented; export validation pending | `export_presets.cfg` |
| Add scope/scene validation test and GitHub Actions Godot/Android build workflow | 10 | Implemented; CI test passed | `tests/test_first_world.gd`, `.github/workflows/generation-one-playable.yml` |
| Execute Godot import, scene test, smoke test and Android APK export; fix any failures | 15 | 10/15 complete; Android export pending | GitHub Actions run [#52657717023](https://github.com/PeareMichael/Pocket-Dude/actions/runs/52657717023): project import, first-world/single-chair test and main-scene smoke test all passed; Android SDK setup is still running |
| Read back committed files and record exact evidence | 5 | Complete | All seven implementation/configuration files fetched from the sprint branch and their blob SHAs matched the committed objects |

## Current progress
**95/100 points (95%).**

The project imports successfully in Godot 4.8 CI, the automated test confirms a first-person camera, ground and exactly one chair, and the main scene smoke test passes. The remaining 5 points require successful Android debug APK export and artifact verification. The workflow is still running; no APK export pass is claimed yet.

## Repository state
- Repository: `PeareMichael/Pocket-Dude`
- Branch: `generation-one/playable-chair-world`
- Implementation commit: `948f0ed22c146a80020cab1dd3f48db8412fa180`
- Latest sprint progress record commit: `ff2aebbcb90ce1a6023c3cf9d5760b9b1305e92e`
- Previous preparation work was inherited but not counted as sprint progress.
- Syntax repository remains untouched.
- No merge to main, public release, production signing, credential access or deployment was performed.

## Acceptance still outstanding
- Android debug APK export succeeds and artifact is verified.
- Physical Android installation and interactive visual/device testing remain separate and are not claimed by CI.
- The actual World Lab installer is still a Generation One delivery requirement and is not part of this playable-world sprint's current implementation increment.

## Next action
Monitor the Android export workflow, inspect any failure logs, fix failures on this branch, and verify the APK artifact before marking the sprint complete.
