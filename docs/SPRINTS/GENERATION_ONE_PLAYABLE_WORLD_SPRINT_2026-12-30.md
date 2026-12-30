# Generation One Playable-World Sprint — 2026-12-30

## Sprint objective
Deliver the smallest playable Generation One world: a first-person 3D space containing exactly one chair. No house, bed, sofa, garden, visible player body/hands/avatar or AI people/agents.

**Budget:** 60 minutes.  
**Progress model:** exactly 100 weighted points. Points represent completed work, not elapsed time.  
**Baseline:** 0/100 at sprint start. Work completed in the previous installer-preparation sprint is excluded.

## Weighted work plan and evidence

| Work package | Weight | Status | Evidence |
|---|---:|---|---|
| Inspect and reuse the existing Godot 4.8 feasibility foundation; create an isolated Generation One branch | 10 | Complete | Feasibility project and Android CI/export setup inspected; branch created from the prior verified World Lab preparation head |
| Implement the first-person world scene, environment, walkable ground and exactly one chair with collision | 25 | Implemented; CI validation passed | `scenes/first_world.tscn`, `scripts/first_world.gd` |
| Implement first-person movement and look controls for keyboard/mouse and Android touch | 25 | Implemented; project import and scene validation passed | `scripts/player_controller.gd` |
| Add Android debug export preset with stable package identity | 10 | Implemented; Android APK export passed | `export_presets.cfg`; CI exported the Android debug APK |
| Add scope/scene validation test and GitHub Actions Godot/Android build workflow | 10 | Implemented; CI test passed | `tests/test_first_world.gd`, `.github/workflows/generation-one-playable.yml` |
| Execute Godot import, scene test, smoke test and Android APK export; fix any failures | 15 | Complete; CI and artifact verified | GitHub Actions run [#52657717023](https://github.com/PeareMichael/Pocket-Dude/actions/runs/52657717023): all steps passed, including Android debug APK export and upload |
| Read back committed files and record exact evidence | 5 | Complete | Implementation and sprint record read back from the sprint branch; exact commit and artifact metadata verified |

## Current progress
**100/100 points (100%).**

The Godot 4.8 CI run passed project import, the first-world/single-chair automated test, main-scene smoke test, Android SDK/template setup, Android debug APK export and artifact upload.

Verified APK artifact:
- Name: `world-lab-generation-one-debug-apk`
- Artifact ID: `18202665658`
- Size: 27,251,824 bytes
- SHA-256: `d128eb14e227706eaa729b0d3fce7ba9a908bbd4b08a35e1d277760fe54b8715`
- Created: 2026-12-30T01:50:42Z
- Expires: 2027-01-06T01:50:40Z
- Workflow run: [#52657717023](https://github.com/PeareMichael/Pocket-Dude/actions/runs/52657717023)

## Repository state
- Repository: `PeareMichael/Pocket-Dude`
- Branch: `generation-one/playable-chair-world`
- Implementation commit: `948f0ed22c146a80020cab1dd3f48db8412fa180`
- Previous preparation work was inherited but not counted as sprint progress.
- Syntax repository remains untouched.
- No merge to main, public release, production signing, credential access or deployment was performed.

## Acceptance still outstanding outside this sprint
- Physical Android installation and interactive visual/device testing have not yet been performed. CI success does not substitute for device testing and user feedback.
- The actual World Lab installer remains a mandatory Generation One delivery requirement. It is not included in this playable-world sprint's implementation and must be built and tested separately before Generation One is declared complete.

## Next action
Close this playable-world build sprint at 100/100, then proceed to the physical Android installation and user-testing/feedback stage. Keep the installer as a separately tracked mandatory Generation One deliverable; do not claim Generation One complete until it is implemented and verified.
