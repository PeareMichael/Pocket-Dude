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
| Implement the first-person world scene, environment, walkable ground and exactly one chair with collision | 25 | Implemented; runtime validation pending | `scenes/first_world.tscn`, `scripts/first_world.gd` |
| Implement first-person movement and look controls for keyboard/mouse and Android touch | 25 | Implemented; runtime validation pending | `scripts/player_controller.gd` |
| Add Android debug export preset with stable package identity | 10 | Implemented; export validation pending | `export_presets.cfg` |
| Add scope/scene validation test and GitHub Actions Godot/Android build workflow | 10 | Implemented; run pending | `tests/test_first_world.gd`, `.github/workflows/generation-one-playable.yml` |
| Execute Godot import, scene test, smoke test and Android APK export; fix any failures | 15 | In progress — CI queued | GitHub Actions run [#52657717023](https://github.com/PeareMichael/Pocket-Dude/actions/runs/52657717023) |
| Read back committed files and record exact evidence | 5 | Complete | All seven implementation/configuration files fetched from the sprint branch and their blob SHAs matched the committed objects |

## Current progress
**85/100 points (85%).**

The 85 points cover branch/setup, implementation and configuration work committed and read back. The remaining 15 points require the CI run to complete successfully and any discovered defects to be fixed. A queued run is not a pass.

## Repository state
- Repository: `PeareMichael/Pocket-Dude`
- Branch: `generation-one/playable-chair-world`
- Implementation commit: `948f0ed22c146a80020cab1dd3f48db8412fa180`
- Previous preparation work was inherited but not counted as sprint progress.
- Syntax repository remains untouched.
- No merge to main, public release, production signing, credential access or deployment was performed.

## Acceptance still outstanding
- Godot project import and GDScript validation pass.
- Automated test confirms first-person camera, ground and exactly one chair.
- Main-scene headless smoke test passes.
- Android debug APK export succeeds and artifact is verified.
- Physical Android installation and interactive visual/device testing remain separate and are not claimed by CI.

## Next action
Read the GitHub Actions result, inspect job logs, fix any failures on this branch, rerun the checks and update the point total only from completed evidence.
