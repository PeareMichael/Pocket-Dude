# World Lab: AI Sim — Master Product Specification

**Status:** Current owner-approved product baseline; updated 2026-12-30.  
**Authority:** This document defines product intent. The Master Roadmap defines delivery sequencing; the Project Master Record preserves verified baselines and evidence. Later dated owner-approved decisions in this document supersede older conflicting planning text.

## 1. Product purpose

World Lab: AI Sim is a mobile-first interactive simulation platform for creating, entering, observing and experimenting with living digital worlds. The long-term product supports increasingly capable worlds and autonomous agents. The immediate goal is to establish a genuine, usable 3D simulation foundation through small, complete generations—not to deliver a full scientific research suite or conventional game.

## 2. Accepted product foundations

- Build a genuine spatial 3D simulation, not a 2D simulation dressed as 3D.
- Keep authoritative world/simulation state independent of rendering, camera, UI and input.
- Design mobile-first and validate on physical Android devices.
- Keep core simulation, world, save-data and future AI logic behind engine-independent boundaries/adapters so the rendering engine can be replaced without rewriting the simulation core.
- **Godot 4.8 is the accepted initial engine direction.** Keep engine-specific code at the presentation/platform boundary. Renderer choice and device support remain evidence-led.
- Preserve local-first operation for the basic simulation; cloud services are not mandatory for the initial experience.
- Apply end-state-first, progressive implementation: design for the intended long-term capability, but build only the smallest compatible increment needed now.

## 3. Generation One — tiny enterable world

Generation One is deliberately minimal. Its complete world-content scope is **one chair only**. Do not restore the older house, bed, sofa or garden scope.

The first-person experience must:
- Launch on the target Android device and enter the tiny 3D world.
- Present a first-person viewpoint.
- Have **no visible player body**.
- Provide working movement controls appropriate to the active platform (touch controls on Android; keyboard/mouse instructions and controls on desktop where supported).
- Let the user approach and interact with the single chair and successfully sit.
- Preserve reliable launch, interaction, clear feedback and the minimum required application/update behaviour.

The owner has physically tested the current World Lab build and confirmed that movement and sitting work perfectly. This is valuable functional evidence for those interactions, but it does not by itself certify every Generation One criterion, persistence/recovery scenario, performance target or complete milestone acceptance.

Generation One must be a genuine 3D simulation foundation, not a static scene or disconnected visual demo. Add only the minimum simulation, input, interaction, save/data and diagnostic foundations required for this small experience to work reliably.

## 4. Generation Two and subsequent progression

Generation Two begins with the owner's real testing feedback from Generation One. Prioritise debugging, reliability, usability and general improvements that the owner identifies. Do not assume a predetermined feature list or add unrelated scope.

Generations Three and Four continue the same cycle:
1. Owner tests the current usable generation.
2. Findings and defects are recorded.
3. Improvements are prioritised by impact and dependency.
4. Changes are implemented without breaking working behaviour or compatible data.
5. Changed and inherited behaviour is regression-tested on device.

Only after the foundation is dependable should later generations expand content or introduce broader simulation capability. Autonomous agents, world editing, large environments, advanced AI, research tooling, multiplayer and cloud dependency are not Generation One prerequisites.

## 5. Long-term capability direction

The platform is intended to grow toward:
- Spatial worlds, objects, environmental conditions and physical interactions.
- Autonomous agents with inspectable perception, memory, decisions and actions.
- User-created/customised worlds and versioned save data.
- Experimentation, measurement and responsible scientific capabilities.
- Future viewpoints and presentation modes.
- Extensible integrations and larger simulation workloads where evidence justifies them.

These are long-term directions, not permission to implement them prematurely or requirements for the one-chair first generation.

## 6. Architecture and quality attributes

- **Correctness:** authoritative simulation results do not depend on render frame rate.
- **Separation:** world/simulation/save/AI logic is engine-independent; rendering, camera, UI and platform input are adapters.
- **Usability:** first-person mobile touch controls, clear interaction feedback and no visible player body in Generation One.
- **Reliability:** predictable launch, interaction, update handling, data integrity and recovery.
- **Performance:** establish budgets from representative-device measurements; do not invent thresholds.
- **Portability:** documented, versioned world data and deliberate migration.
- **Privacy/security:** least privilege, safe import handling and user control of data.
- **Scientific integrity:** distinguish simulation outputs, assumptions, measurements and real-world claims.

## 7. Device strategy

The current owner-device functional verification is recorded in [Project Master Record](PROJECT_MASTER_RECORD.md). Other device tiers and legacy compatibility targets remain test candidates, not final support promises. Do not lock minimum RAM, quality presets or population limits before evidence.

## 8. Decisions and change control

Accepted decisions:
- Product identity: World Lab: AI Sim.
- Initial engine direction: Godot 4.8.
- Generation One world content: one chair only.
- Generation One viewpoint: first-person, no visible player body.
- Android movement: touch controls, not desktop keyboard/mouse instructions.
- Generation Two: user-feedback-led debugging and general improvements.
- WLDS remains separate from WLS/WLI and is independently versioned.

Material changes to product scope, interaction expectations, technology direction, privacy, cost or long-term ownership require owner approval. Routine reversible implementation details may be decided autonomously within the approved scope. Protected operations such as signing, release/publication, deployment, destructive changes and credential handling retain their explicit approval boundaries.

## 9. Completion status and evidence boundary

This specification records accepted product intent; it does not claim Generation One is fully accepted. WLU-001 (combined WLS + WLI) is separately recorded as installed and component/version verified on the owner's phone, with movement and sitting functionally confirmed by the owner. See the [Project Master Record](PROJECT_MASTER_RECORD.md) for exact release, CI and device evidence.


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
