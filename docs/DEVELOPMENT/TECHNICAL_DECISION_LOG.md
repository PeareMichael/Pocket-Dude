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

### TDR-001 — Genuine 3D from project inception (historical visual direction superseded for Generation One)
- **Status:** Partially superseded by the later owner-approved first-person Generation One direction; genuine 3D remains accepted.
- **Context:** Choose whether to build a 2D simulation with a possible later 3D conversion, or a genuine 3D simulation from the beginning.
- **Decision:** Build a genuine 3D simulation rather than a 2D simulation intended for later conversion. The earlier top-down presentation is superseded for Generation One by the approved first-person house-and-garden direction.
- **Architecture consequence:** Keep authoritative simulation logic independent from rendering and camera presentation so future viewpoints can be added without rebuilding the simulation core.
- **Initial scope:** Generation One uses first-person navigation through one basic house with a bed and sofa, plus a basic garden; no visible body/avatar/hands or AI people/agents. Future camera modes and agent systems remain later-generation capabilities.
- **Owner approval:** Granted for Option B.
- **Related record:** docs/MASTER_ROADMAP_DRAFT.md, Sections 2 and 3.

### TDR-002 — First enterable world is the Stage 3 target
- **Status:** Superseded by the owner-approved Generation One first-person house-and-garden delivery target after WL-0 readiness.
- **Decision:** The historical plan targeted a top-down world at Stage 3. The current target is the Generation One first-person house-and-garden property, beginning after WL-0 readiness and not waiting for autonomous-agent completion.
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
- **Status:** Superseded by the later owner-approved Godot 4.8 production-engine decision; retain this entry as historical comparison evidence.
- **Date:** 2026-12-29
- **Context:** World Lab needs genuine top-down 3D on Android while keeping simulation logic independent of rendering. Engine choice affects platform reach, build workflow, licensing and long-term architecture.
- **Options considered:** Godot 4.8, Unity 6, Unreal Engine 5.9. See `docs/STAGE_0_ENGINE_AND_ANDROID_FEASIBILITY.md` for the evidence-based comparison and source links.
- **Preliminary recommendation:** Use Godot 4.8 as the first bounded prototype candidate, test Compatibility renderer on the Android 8.1 Xperia L3, and test Mobile renderer on Android 9+ hardware. Compare Unity 6 URP if feasible. Keep Unreal as a lower-priority alternative unless measured requirements justify its heavier toolchain.
- **Rationale:** Godot's MIT license reduces licensing lock-in; its documented Android export and separate Vulkan Mobile/OpenGL Compatibility renderers fit the initial feasibility questions. Unity remains a strong Android alternative. Unreal's documented recommended editor hardware is comparatively demanding for this mobile-first project.
- **Evidence / limitations:** The isolated Godot 4.8 prototype on branch `stage0/godot-feasibility-prototype` passed headless project import, a fixed-step simulation test and a 3D main-scene smoke test in GitHub Actions (run [#52622917699](https://github.com/PeareMichael/Pocket-Dude/actions/runs/52622917699), tested commit `252af62293bf53e9dfa878a3aff6aaa7f242b38b`). This is CI-only evidence; the Compatibility and Mobile debug APKs have now both exported, signed and passed APK verification in CI run [#52623813618](https://github.com/PeareMichael/Pocket-Dude/actions/runs/52623813618), with artifact `world-lab-stage0-android-apks` (ID `18187649351`). Physical-device installation, visual inspection and performance measurements remain outstanding. The Xperia L3's exact runtime graphics API/driver remains unverified. This was a research-based shortlist at the time. The later decision record `docs/DELIVERY/PRODUCTION_ENGINE_AND_ENGINE_PORTABILITY_DECISION.md` records owner approval of Godot 4.8 as the initial production engine.
- **Owner approval:** Superseded by explicit owner approval of Godot 4.8 as the initial production engine, recorded in `docs/DELIVERY/PRODUCTION_ENGINE_AND_ENGINE_PORTABILITY_DECISION.md`.
- **Related milestone / files:** Stage 0 S0.3; `docs/STAGE_0_ENGINE_AND_ANDROID_FEASIBILITY.md`; `docs/MASTER_TECHNICAL_ARCHITECTURE.md`.


### TDR-005 — World Lab development operating framework

- **Status:** Accepted by project owner; governing framework and WL-0 prerequisite recorded in repository.
- **Date:** 2026-12-29
- **Context:** Establish a consistent and durable development approach before implementation.
- **Decision:** Adopt the four coordinated systems: WL Dev (World Lab Development Standard), WLCC (World Lab Command Centre), WLEAS (World Lab Engineering Assurance System) and WLDM (World Lab Development Management). Establish WL-0 — Project Foundation & Development Readiness — as the formal readiness milestone before normal simulation implementation.
- **Core rule:** End-State-First, Progressive Development: design for the intended end-state, build only the smallest sound compatible capability needed now, sequence dependencies correctly and avoid premature complexity/rebuilds.
- **WL-0 scope:** Fifteen work packages WL-0.1 through WL-0.15 as specified in `docs/WORLD_LAB_DEVELOPMENT_FRAMEWORK.md`.
- **Consequences:** Existing ten delivery stages and S0.x records remain intact and traceable; WL-0 expands Stage 0 preparation rather than renumbering product stages. Bounded feasibility experiments remain allowed.
- **Owner approval:** Granted for the framework and WL-0 prerequisite.
- **Related records:** `docs/WORLD_LAB_DEVELOPMENT_FRAMEWORK.md`, `docs/MASTER_ROADMAP_DRAFT.md`, `docs/PROJECT_PROGRESS_AND_RISK_REGISTER.md`.


### Current accepted direction — 2026-12-30

- **Production engine:** Godot 4.8 is approved as the initial production engine. Physical-device compatibility remains to be verified.
- **Engine portability:** keep simulation/domain logic, world data, save schemas/migrations, asset sources and installer/update contracts engine-independent wherever practical; isolate engine-specific presentation/platform code behind justified boundaries. Migration may require rebuilding engine-specific components.
- **Generation One:** first-person only; one basic house containing a bed and sofa, with one basic garden outside; no visible body/avatar/hands and no AI people/agents.
- **First four generations:** Generation Two is primarily owner-led debugging and improvement from Generation One testing; Generations Three and Four continue the evidence-led test-and-improve cycle.
- **WL-0.15:** minimum complete end-to-end development-system core is a P0 prerequisite to WL-0.14 final review. Advanced automation is progressive, not a blanket blocker.
- **Authority:** the source decision is [Production Engine and Engine Portability Decision](../DELIVERY/PRODUCTION_ENGINE_AND_ENGINE_PORTABILITY_DECISION.md). This summary does not replace that record.
