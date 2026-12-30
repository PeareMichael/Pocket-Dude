# World Lab: AI Sim — Generation One Playable Acceptance Criteria

**Target:** Generation One — first-person house and garden.  
**Engine:** Godot 4.8, approved as the initial production engine.  
**Status:** Acceptance baseline to apply after the Master Roadmap reconciliation; not evidence of implementation.

## Entry conditions

Normal production implementation remains subject to the applicable WL-0 readiness gate. The production engine decision is approved, but engine approval alone does not pass WL-0. Generation One must be a genuine 3D application and property, not a renderer-only mock-up or disposable scene.

## Generation One functional acceptance

| Acceptance criterion | Required evidence |
|---|---|
| Android application launches and enters the property. | Physical-device launch and entry evidence |
| User can explore the property using simple first-person walking and looking. | Device recording and navigation checks |
| The property contains one basic house. | Build-tied visual inspection |
| The house interior contains a bed and a sofa. | Build-tied visual inspection |
| A basic garden is present outside the house. | Build-tied visual inspection |
| No player body, avatar or hands are visible. | Visual inspection during navigation |
| No AI people or agents are present in Generation One. | Scene/content inspection and runtime check |
| Supported property state can be saved and reopened without loss. | Persistence round-trip and recovery tests |
| Loading failures and important errors are communicated clearly. | Failure-path tests and UX checks |
| The app installs and runs on the selected physical Android target with measured stability and performance. | Device/build record, logs and measurements |

Do not require top-down camera controls, a visible avatar, agent behaviours, bed/sofa interactions, simulation pause/step/speed controls, world editing or other unapproved features for Generation One.

## Quality and regression acceptance

- Required unit, component, integration and system tests for included capabilities pass.
- The critical user journey (launch → enter → walk/look through house and garden → save/reopen) passes on the selected physical Android target.
- Performance, memory, CPU/GPU, thermal and battery results are measured and recorded; do not invent thresholds before measurement.
- Supported device tiers and exclusions are explicit and evidence-based.
- Save/reopen, malformed data and interrupted persistence behaviour are tested.
- Touch usability, navigation comfort and accessibility checks are recorded.
- Known defects, limitations and unresolved risks remain visible in the progress tracker.

## Evidence pack

Retain the tested commit, build identifier, build configuration, device model/OS/API, test steps, expected and actual results, logs, screenshots/recordings, performance measurements, defects and retest results. Mark tests Not Run when no evidence exists.

## Installer and update verification

The installer/update system is developed alongside Generation One. Record first-install evidence separately from update evidence. Before the update capability is accepted, verify:
- An installed World Lab build can discover an eligible update using the approved trust model.
- The downloaded APK and update metadata are verified before Android installer hand-off.
- Android's normal user-confirmed installation flow is retained.
- The update genuinely upgrades the existing installation rather than requiring an uninstall/reinstall.
- Supported property data is preserved or deliberately migrated and verified.
- Interrupted, cancelled and failed update paths recover safely.

No silent installation or bypass of Android controls is permitted.

## Acceptance authority

Engineering verification may recommend acceptance when all criteria and evidence are satisfied. Final generation acceptance follows the owner review and approval process. Public release, distribution or deployment remains a separate protected action.

## Generation continuity and compatibility

Every later generation builds on the accepted Generation One baseline. Retain a generation change record covering user-visible improvements, supported data compatibility, intentional migrations, regression results, device/performance results and known limitations. A later generation is not accepted merely because a new change works in isolation; the integrated house-and-garden experience must continue to work.

## Refinement rule

The Master Roadmap reconciliation may clarify measurable details but must not expand Generation One beyond the approved first-person house, bed, sofa and basic garden without owner approval. Do not reintroduce the superseded top-down direction or add AI people/agents to Generation One.
