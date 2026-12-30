# World Lab: AI Sim — Generation One Playable Implementation Slice

**Status:** Current owner-approved Generation One scope, reconciled 2026-12-30.  
**Authority:** This document supersedes the older house-and-garden, bed-and-sofa scope. The Master Product Specification and dated owner decision in the Project Master Record are authoritative if an older planning record conflicts.

## Purpose

Deliver the smallest complete, genuinely usable World Lab experience on a physical Android device, while establishing compatible foundations for later generations.

## Generation One — exact content and interaction scope

- One tiny genuine 3D world.
- **One chair only** as the world-content object.
- First-person viewpoint.
- No visible player body.
- Working movement using Android-appropriate touch controls.
- Approach the chair and interact with it to sit.
- Clear, reliable feedback for movement and sitting.

Do not add a house, garden, bed, sofa, additional furniture, populated ecosystem, autonomous agents, world editor, multiplayer, cloud dependency, advanced AI or decorative content to Generation One unless the owner explicitly changes the scope.

## Minimum technical requirements

- Launch and enter the world reliably on the target Android device.
- Use Godot 4.8 as the accepted initial engine direction, while keeping authoritative simulation/world/save logic behind engine-independent boundaries.
- Keep simulation state authoritative and separate from rendering, camera, UI and input.
- Use touch movement controls on Android; do not show desktop keyboard/mouse movement instructions as the phone's control scheme.
- Make the chair interaction real and repeatable; sitting must change the appropriate authoritative interaction/player state rather than being a visual-only effect.
- Preserve existing application data across compatible updates and validate update/install integrity.
- Provide essential status, error feedback and diagnostics.
- Build and verify on the physical target device; record the tested build, device, OS and results.

Implement only the persistence and simulation-clock features actually required by the approved slice and its data contract. Do not invent broader systems solely to satisfy an older generic checklist.

## Generation Two — feedback-led refinement

Generation Two uses owner testing of Generation One to identify and fix defects, usability issues, update/install problems and general improvements. Preserve working movement and sitting, the one-chair experience and compatible data. Do not pre-commit unrelated feature additions.

Generations Three and Four continue the test → findings → prioritised fixes/improvements → regression testing cycle. Their exact scope remains evidence-led and owner-directed.

## Acceptance evidence

- Reproducible build/export and test commands.
- Automated checks for the relevant authoritative state and chair interaction.
- Physical-device installation and launch evidence.
- Owner/device check for touch movement and sitting.
- Update/install and data-preservation checks appropriate to the release.
- Screenshots or recording, relevant logs and build/device details.
- Regression results and documented limitations.
- Owner feedback captured for Generation Two.

## Prerequisite policy

Do not reinstate the former blanket requirement to complete every WL-0 work package or the full WL-0.14 readiness gate before useful Generation One work can proceed. Resolve essential foundations as needed for the next safe increment: approved scope, stable core/presentation boundary, build and install path, signing/update integrity, essential data safety, tests and recovery appropriate to the change. Keep the remaining development-system capabilities progressing in parallel where useful. A missing essential safety or correctness dependency still blocks the affected operation; this narrowing is not permission to bypass build integrity, signing safeguards, owner approvals or verification.

## Status

The owner has confirmed that movement and sitting work perfectly in the current phone-installed build, and WLU-001 component/version verification passed. This is functional evidence, not a claim that every Generation One acceptance criterion has passed or that the entire Generation One milestone is formally accepted.


---

## Controlling owner-approved continuation rule — 2026-12-30

**Continue from the current working World Lab version until Generation Three. Do not restart, reset, replace, downgrade or fork a new application baseline.** The existing one-chair world, movement and sitting remain the foundation. V0.0.1 means a review/reconciliation checkpoint only; it is not an application version or replacement baseline. Confirm the exact current source/build identifiers during that checkpoint.

After review/reconciliation, deliver three separate, small compatible updates on top of the latest accepted working version:
1. **Universal GRAB and carry only:** reusable/object-agnostic pickup and carry of the can. No throwing or hitting in this increment.
2. **Pick up and throw:** extend the accepted GRAB/carry capability to throw the can.
3. **Hit the can off the table:** extend the interaction so the user can pick up, throw and hit/knock the can off the table.

The table and can are additions to the existing one-chair world, not a replacement. Preserve first-person presentation, no visible player body, movement, sitting, Android touch usability and every previously accepted interaction. Do not combine the increments or begin Generation Three until all three are implemented, tested and reviewed.

**Mandatory update reliability rule through Generation Three:** every update must be built from the latest accepted baseline, remain narrowly scoped, pass build/package/version metadata checks, pass installer/update detection and installation checks (including safe file/stream closure and replacement), pass targeted and inherited-feature regression tests, and be physically verified on the owner's device when required. A failed check blocks promotion: retain the last known-good version, repair the failure, rebuild and retest. Only evidence-backed, verified updates become the next accepted baseline. Do not claim installation, publication or acceptance without evidence.

Apply **Small → Complete → Improve → Expand**. Keep signing identity and existing compatible data; preserve approval boundaries for merge, signing, release/publication, deployment and installation.
