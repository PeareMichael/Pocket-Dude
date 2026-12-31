# World Lab: AI Sim — Technical Decision Log

This log records material technical and architectural decisions. Keep entries concise and link to relevant roadmap sections, evidence and commits.

## Decision record template

### TDR-XXX — [Decision title]
- **Status:** Proposed / Accepted / Superseded / Rejected
- **Date:**
- **Context and problem:**
- **Options considered:**
- **Decision and rationale:**
- **Consequences and trade-offs:**
- **Evidence / prototype / tests:**
- **Owner approval:** Not required / Pending / Granted (record scope)
- **Related milestone / files / commit:**

## Recorded decisions

### TDR-001 — Genuine top-down 3D from project inception
- **Status:** Accepted by project owner in conversation; recorded in the Master Roadmap.
- **Context:** Choose whether to build a 2D simulation with a possible later 3D conversion, or a genuine 3D simulation from the beginning.
- **Decision:** Build a genuine 3D simulation viewed initially through a top-down camera. Do not treat 2D-to-3D conversion as the plan.
- **Architecture consequence:** Keep authoritative simulation logic independent from rendering and camera presentation so future viewpoints can be added without rebuilding the simulation core.
- **Initial scope:** 3D terrain, buildings, objects, spatially aware agents and mobile-friendly top-down camera controls. Exact engine, renderer and physics strategy remain Stage 0 decisions.
- **Owner approval:** Granted for Option B.
- **Related record:** docs/MASTER_ROADMAP_DRAFT.md, Sections 2 and 3.

### TDR-002 — First enterable world is the Stage 3 target
- **Status:** Recorded planning target; delivery estimate not yet established.
- **Decision:** Target the first enterable, navigable and testable top-down 3D simulation world at Stage 3, after the foundations in Stages 0–2.
- **Constraint:** The earlier 10–14 week estimate is not committed for the 3D direction. Stage 0 must establish feasibility and a defensible estimate.


### TDR-003 — Provisional Android hardware tiers and Xperia L3 legacy testing
- **Status:** Provisional engineering recommendation recorded for Stage 0 validation; not a locked support specification.
- **Date:** 2026-12-29
- **Context:** The project needs practical hardware targets for a genuine top-down 3D simulation with autonomous agents while reducing future rework and retaining a path for older Android devices.
- **Decision / recommendation:** Retain the Sony Xperia L3 as a low-end compatibility test device, not the primary development target. Use 6GB RAM as a provisional minimum-supported candidate, 8GB RAM as the primary development target, and 12GB+ as an enhanced scaling tier. Xperia L3-class hardware (3GB RAM and entry-level CPU/GPU) should receive a reduced experience only if the selected engine and graphics/API requirements permit it.
- **Rationale:** Making an older entry-level phone the sole architectural target risks constraining the genuine 3D world and agent simulation. Keeping it in the test matrix still provides valuable evidence about low-end compatibility. Visual quality and simulation workload should be scalable independently where appropriate; lower graphics settings must not change simulation correctness or agent intelligence. Reducing agent populations changes experiment scale and must be explicit.
- **Stage 0 validation:** Verify exact device OS/build, graphics API, engine compatibility and drivers. Test launch, loading, navigation, save/load, frame rate, memory, CPU/GPU load, thermal behaviour, battery and sustained stability. Compare representative 6GB and 8GB devices and use 12GB+ hardware as a scaling reference where available. Set quality presets and agent limits from measurements, not assumptions.
- **Consequences / trade-offs:** Older-device support is best-effort until verified; do not promise full-scale simulation on Xperia L3-class hardware. Do not lock 6GB/8GB thresholds until feasibility and performance evidence is available. No engine selection is implied by this decision.
- **Owner approval:** Direction accepted by the project owner in conversation; exact support thresholds remain provisional pending Stage 0 evidence.
- **Related record:** docs/MASTER_ROADMAP_DRAFT.md, Section 13.


### TDR-004 — Initial 3D engine feasibility shortlist
- **Status:** Proposed; no production engine selected.
- **Date:** 2026-12-29
- **Context:** World Lab needs genuine top-down 3D on Android while keeping simulation logic independent of rendering. Engine choice affects platform reach, build workflow, licensing and long-term architecture.
- **Options considered:** Godot 4.8, Unity 6, Unreal Engine 5.9. See `docs/STAGE_0_ENGINE_AND_ANDROID_FEASIBILITY.md` for the evidence-based comparison and source links.
- **Preliminary recommendation:** Use Godot 4.8 as the first bounded prototype candidate, test Compatibility renderer on the Android 8.1 Xperia L3, and test Mobile renderer on Android 9+ hardware. Compare Unity 6 URP if feasible. Keep Unreal as a lower-priority alternative unless measured requirements justify its heavier toolchain.
- **Rationale:** Godot's MIT license reduces licensing lock-in; its documented Android export and separate Vulkan Mobile/OpenGL Compatibility renderers fit the initial feasibility questions. Unity remains a strong Android alternative. Unreal's documented recommended editor hardware is comparatively demanding for this mobile-first project.
- **Evidence / limitations:** The isolated Godot 4.8 prototype on branch `stage0/godot-feasibility-prototype` passed headless project import, a fixed-step simulation test and a 3D main-scene smoke test in GitHub Actions (run [#52622917699](https://github.com/PeareMichael/Pocket-Dude/actions/runs/52622917699), tested commit `252af62293bf53e9dfa878a3aff6aaa7f242b38b`). This is CI-only evidence; the Compatibility and Mobile debug APKs have now both exported, signed and passed APK verification in CI run [#52623813618](https://github.com/PeareMichael/Pocket-Dude/actions/runs/52623813618), with artifact `world-lab-stage0-android-apks` (ID `18187649351`). Physical-device installation, visual inspection and performance measurements remain outstanding. The Xperia L3's exact runtime graphics API/driver remains unverified. This is a research-based shortlist, not a final engine selection.
- **Owner approval:** Not requested yet; required before final production engine selection under the Decision and Approval Policy.
- **Related milestone / files:** Stage 0 S0.3; `docs/STAGE_0_ENGINE_AND_ANDROID_FEASIBILITY.md`; `docs/MASTER_TECHNICAL_ARCHITECTURE.md`.


### TDR-005 — World Lab development operating framework

- **Status:** Accepted by project owner in conversation; repository documentation update in progress.
- **Date:** 2026-12-29
- **Context:** Establish a consistent and durable development approach before implementation.
- **Decision:** Adopt the four coordinated systems: WL Dev (World Lab Development Standard), WLCC (World Lab Command Centre), WLEAS (World Lab Engineering Assurance System) and WLDM (World Lab Development Management). Establish WL-0 — Project Foundation & Development Readiness — as the formal readiness milestone before normal simulation implementation.
- **Core rule:** End-State-First, Progressive Development: design for the intended end-state, build only the smallest sound compatible capability needed now, sequence dependencies correctly and avoid premature complexity/rebuilds.
- **WL-0 scope:** Fourteen work packages WL-0.1 through WL-0.14 as specified in `docs/WORLD_LAB_DEVELOPMENT_FRAMEWORK.md`.
- **Consequences:** Existing ten delivery stages and S0.x records remain intact and traceable; WL-0 expands Stage 0 preparation rather than renumbering product stages. Bounded feasibility experiments remain allowed.
- **Owner approval:** Granted for the framework and WL-0 prerequisite.
- **Related records:** `docs/WORLD_LAB_DEVELOPMENT_FRAMEWORK.md`, `docs/MASTER_ROADMAP_DRAFT.md`, `docs/PROJECT_PROGRESS_AND_RISK_REGISTER.md`.


## Current owner decisions — 2026-12-30

### TDR-006 — Godot 4.8 accepted as initial engine direction
- **Status:** Accepted by project owner.
- **Date:** 2026-12-30
- **Context:** Select the initial engine direction for the mobile-first genuine 3D simulation.
- **Options considered:** Godot 4.8, Unity 6 and Unreal Engine 5.9 were compared in the Stage 0 feasibility review.
- **Decision:** Use Godot 4.8 as the initial engine. Keep core simulation, world, persistence and future AI logic independent of Godot behind adapters so the engine can be replaced without rewriting domain logic.
- **Consequences:** The old “no engine selected / Godot only a prototype candidate” status is superseded. This decision does not establish that every Godot renderer, device or performance target is supported. Physical-device compatibility and performance remain to be measured.
- **Owner approval:** Granted.
- **Related records:** Master Product Specification; Master Roadmap; Stage 0 Engine and Android Feasibility Review; Project Master Record.

### TDR-007 — Generation One one-chair first-person scope
- **Status:** Accepted by project owner.
- **Date:** 2026-12-30
- **Context:** Narrow the first playable generation to the smallest complete user experience.
- **Decision:** Generation One contains one chair only, uses a first-person viewpoint, has no visible player body, provides Android touch movement and allows the user to sit on the chair.
- **Supersedes:** Earlier top-down presentation and house/bed/sofa/garden content assumptions for Generation One.
- **Consequences:** Do not add unrelated content or restore the former scope. Keep the genuine 3D simulation and engine-independent domain boundaries.
- **Owner approval:** Granted.
- **Related records:** Master Product Specification; First Playable Vertical Slice; First Enterable World Acceptance; Master Roadmap.

### TDR-008 — Essential, incremental Generation One prerequisites
- **Status:** Accepted by project owner.
- **Date:** 2026-12-30
- **Context:** Prevent broad development-system readiness work from unnecessarily delaying the first playable generation.
- **Decision:** Do not require every WL-0 work package, the full WL-0.15 capability set or the WL-0.14 final review as a blanket prerequisite to Generation One. Resolve essential foundations as needed for each increment: scope, stable interfaces, build/install, signing/update integrity, data safety, relevant tests, recovery and evidence.
- **Consequences:** WL-0/WL-0.15 continue progressively alongside playable work. An essential safety/correctness dependency still blocks the affected operation. WL-0 must not be falsely marked complete.
- **Owner approval:** Granted.
- **Related records:** Master Roadmap; World Lab Development Framework; First Playable Vertical Slice; Project Progress and Risk Register.

### TDR-009 — Generation One mobile movement input
- **Status:** Accepted by owner testing and product direction.
- **Date:** 2026-12-30
- **Decision:** Android uses touch-appropriate movement controls. Do not display desktop keyboard/mouse movement instructions as the phone control scheme. Desktop input may remain separate where supported.
- **Evidence:** Owner confirmed movement works on the physical phone after WLU-001.
- **Related records:** First Playable Vertical Slice; First Enterable World Acceptance; Project Master Record.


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
