# World Lab: AI Sim — Generation One Acceptance Criteria

**Target:** Generation One — one-chair, first-person playable world.  
**Follow-on:** Generation Two — owner-feedback-led debugging and general improvements.  
**Status:** Acceptance baseline reconciled with owner decisions on 2026-12-30.

## Exact Generation One scope

- One tiny genuine 3D world containing **one chair only**.
- First-person viewpoint.
- No visible player body.
- Android touch movement controls.
- The user can approach the chair and sit.
- No house, garden, bed, sofa, autonomous-agent population, world editor or unrelated content is included.

## Functional acceptance

| Criterion | Required evidence |
|---|---|
| Android app installs and launches into the world reliably. | Build identity and physical-device launch record |
| First-person view is presented with no visible player body. | Physical-device visual inspection/recording |
| Android displays and uses touch-appropriate movement controls. | On-device control test |
| User can move reliably through the small world. | Physical-device interaction test |
| The single chair can be approached and interacted with. | Repeatable interaction test |
| Sitting works and produces the intended state/visual response. | Interaction test and state evidence where available |
| Existing working behaviour survives updates and restarts. | Regression and lifecycle checks |
| Update package identity, signature and component versions are validated. | Signed-manifest/package verification and installer result |
| Relevant data is preserved across compatible updates. | Before/after data comparison and recovery check |
| Errors and installation/interaction failures are understandable and recoverable. | Failure-path tests and diagnostics |

## Current owner-confirmed evidence

On 2026-12-30 the owner reported:
- The installer found the combined update.
- The combined update installed.
- WLI reported that all required WLU-001 components and versions had been verified.
- The owner tested World Lab: AI Sim and confirmed movement and sitting both work perfectly.

This is accepted owner-reported functional evidence for movement and sitting, plus installer-reported component/version verification. It does not prove the unreported visual criteria, complete persistence/recovery matrix, measured performance, multi-device compatibility or formal whole-generation acceptance.

## Quality and regression requirements

- Relevant unit/component/integration tests pass.
- Movement and sitting remain functional after changes.
- Update installation preserves the original signing identity and validates the signed manifest, package identity, version and artifact digest.
- App data is preserved where the update contract requires it; interrupted/failed update recovery is tested.
- Physical-device checks record exact build, device and OS.
- Performance, memory, CPU/GPU, thermal and battery results are measured where relevant; do not invent thresholds before baselines exist.
- Known defects and limitations are visible in the progress tracker.

## Generation Two acceptance

Generation Two inherits all accepted Generation One behaviour and addresses the owner's actual testing findings. It is not accepted merely because a new fix works in isolation: movement, chair interaction, launch, update integrity and relevant persistence must pass regression checks.

## Acceptance authority

Engineering verification may recommend acceptance when the criteria and evidence are satisfied. Final generation acceptance follows owner review. Release/publication, distribution, signing changes and deployment remain separate protected actions.

## Continuity

Every later generation must preserve the one-chair first-person experience and compatible data unless an explicitly approved scope change and tested migration says otherwise. Retain the tested commit, build, device details, results, recordings/logs, defects and retest evidence.
