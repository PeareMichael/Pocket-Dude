# World Lab: AI Sim — Project Progress and Risk Register

**Repository:** `PeareMichael/Pocket-Dude`  
**Active branch:** `main`  
**Status:** Initial Stage 0 tracking baseline.  
**Initial planning baseline inspected:** `1dea8e463a4f9f95c0dd1a13cca6f7a3f4785889`  
**Master-record update commit:** `44435be8fec4821adc8bb3b0df795ee4f73686ca` (read-back verified)  
**Important:** Status below is a repository inspection snapshot, not a claim of implementation or test completion.

## 1. Current project position

- Active stage: **Stage 0 — Specification, architecture and project baseline**.
- Stage 0 status: **In progress (planning/documentation baseline)**.
- Stages 1–9: Planned; no stage acceptance claimed.
- First enterable 3D world: Stage 3 target.
- Engine: Not selected.
- Build/export workflow: Not verified for the accepted 3D direction.
- Device feasibility: Not tested in this baseline.
- Source inventory: main branch tree inspected; it contains planning documents only at the verified baseline. A separate `v0.3.0-rapid-build` branch contains a Kotlin/Android **Pocket Dude companion app** prototype (animated character, chat, speech input and spoken replies), not a World Lab simulation. It diverges substantially and is not World Lab implementation. Do not merge or reuse it as a product foundation.

## 2. Stage 0 task tracker

| ID | Task | Status | Exit evidence |
|---|---|---|---|
| S0.1 | Inspect repository, branches, current files and recover decisions | Complete (initial baseline) | Main tree, branch comparison and existing decision records inspected; divergent Pocket Dude app branch identified and excluded |
| S0.2 | Establish product scope and first-world user outcomes | In progress | Master Product Specification and owner review |
| S0.3 | Evaluate 3D engine and Android/device feasibility | In progress (device validation) | Godot 4.8 prototype passes headless CI and exports signed Compatibility + Mobile debug APKs; physical-device tests and measurements remain outstanding |
| S0.4 | Establish logical architecture and interfaces | In progress | Master Technical Architecture plus prototype test showing fixed-step simulation independent of 30Hz/60Hz render scheduling |
| S0.5 | Define data/versioning/compatibility strategy | Planned | Data standard and migration/import tests |
| S0.6 | Define acceptance and test strategy | In progress | First-world criteria, test plan and evidence templates |
| S0.7 | Record risks, dependencies, estimates and Stage 0 acceptance | In progress | Updated risk register, realistic timeline and acceptance review |

## 3. Repository baseline facts

At the initial inspection:
- `main` pointed to `1dea8e463a4f9f95c0dd1a13cca6f7a3f4785889`.
- `main` contained README, Master Roadmap and the project development governance/decision/testing documents.
- `main` did not contain application source or an engine project at that commit.
- `v0.3.0-rapid-build` pointed to `0506832ede1620e6e9839bcfff4e87022f42c676`, with a Kotlin/Android Pocket Dude companion app prototype (animated character, chat, speech and TTS) and Android build workflow. It is 15 commits ahead and 31 behind the main baseline in the GitHub comparison; it is a separate, divergent app project, not a clean continuation of World Lab.
- No merge, branch replacement or source-code adoption is authorised by this tracker.

Refresh these facts at each recovery checkpoint; do not treat this initial snapshot as permanent. The four Stage 0 master records, roadmap links and README links were committed sequentially and read back from `main`; the final verified branch head at that checkpoint was `44435be8fec4821adc8bb3b0df795ee4f73686ca`.

## 4. Risk register

| ID | Risk | Initial rating | Mitigation / next action | Status |
|---|---|---|---|---|
| R-01 | Selected engine may not support target devices or graphics APIs. | High | Compare Godot/Unity/Unreal; prototype Godot Compatibility on L3 and Mobile on Android 9+; verify runtime graphics API. | Open |
| R-02 | Genuine 3D plus autonomous agents may exceed low-end device budgets. | High | Profile representative scenarios; separate visual quality from simulation workload. | Open |
| R-03 | Divergent Pocket Dude companion-app branch may be mistaken for World Lab implementation. | High | Branch inspected: it is a Kotlin chat/voice companion app, not a 3D simulator. Keep separate; no merge or reuse. | Mitigated / monitor |
| R-04 | Engine-specific types could contaminate simulation logic. | Medium | Enforce architecture boundaries and headless/domain tests. | Open |
| R-05 | Save format may become difficult to migrate. | Medium | Version schemas, test round trips and migrations before data becomes entrenched. | Open |
| R-06 | Calendar estimates may be misleading before engine/device feasibility. | High | Do not commit dates; estimate after Stage 0 prototype and dependency review. | Open |
| R-07 | Imported/generated content may be malformed or unsafe. | Medium | Validate schemas, resource limits and references; do not execute imported content by default. | Open |
| R-08 | Scope expands into advanced research/platform features before first world. | Medium | Enforce stage priorities and future-capability register; require approval for material scope changes. | Open |

Ratings are qualitative triage, not measured risk probabilities. Reassess likelihood, impact and mitigation evidence during Stage 0.

## 5. Pending technical decisions

- Final production engine and renderer (shortlist/recommendation only in proposed TDR-004).
- Android minimum OS/API and graphics backend.
- Physics/spatial-query approach.
- Simulation tick/time model and threading.
- Data encoding, packaging and migration.
- First-world interaction details and avatar/presence.
- Evidence-based device tiers, quality presets and population budgets.

Routine reversible implementation decisions may be made autonomously. Material platform, licensing, cost, ownership or product-scope decisions follow the approval policy.

## 6. Test and build evidence ledger

No build, test run, device test or playable-world acceptance is recorded by this initial tracker. Add one entry per actual run:

| Date | Commit | Test/build ID | Environment/device | Result | Evidence | Limitations |
|---|---|---|---|---|---|---|
| 2026-12-29 | `bbcb744683cb2bb3a95d38f4fc03ceb9f418f906` | Godot 4.8 headless import + simulation fixed-step test; CI run [#52622800136](https://github.com/PeareMichael/Pocket-Dude/actions/runs/52622800136) | GitHub Actions ubuntu-latest | Pass | Official Godot 4.8 stable binary; project import, fixed-step simulation test and 3D main-scene smoke test passed; run [#52622917699](https://github.com/PeareMichael/Pocket-Dude/actions/runs/52622917699) | CI build only; no physical device installation, visual inspection or performance measurements |

Never convert Not Run to Passed without executing and recording the check.

## 7. Next actions

1. Install the Compatibility APK on the Xperia L3 only after checking its exact OS/build and graphics API; record launch/rendering result.
2. Install the Mobile APK on a representative Android 9+ device; record launch/rendering result.
3. Visually inspect camera pan/zoom and agent movement on both renderer/device paths.
4. Measure FPS/frame time, memory, CPU/GPU, thermals, battery and sustained stability on representative devices.
5. Compare Unity 6 URP on an equivalent bounded scenario if feasible.
6. Finalise data/compatibility and test strategy, then produce realistic Stage 0/Stage 1 estimates.
7. Present the engine evidence and recommendation for owner decision; complete Stage 0 acceptance before Stage 1 implementation.

## 8. Update discipline

Update this file whenever branch/commit, active task, test/build evidence, risk, blocker, decision or acceptance status changes. Record exact commit references and distinguish planned, implemented, tested, verified and accepted states.
