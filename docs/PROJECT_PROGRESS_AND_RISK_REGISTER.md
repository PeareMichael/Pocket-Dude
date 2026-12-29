# World Lab: AI Sim — Project Progress, WL-0 and Risk Register

**Project identity:** World Lab: AI Sim.  
**Repository:** `PeareMichael/Pocket-Dude` (temporary repository slug; rename planned).  
**Branch:** `main`.  
**Current main head before this documentation update:** `e452c1a7fce0a9fe819bb9f7d6ba567efd37a865`.  
**Active preparation milestone:** WL-0 — Project Foundation & Development Readiness.  
**Status:** In progress; documentation/framework work underway. No WL-0 acceptance claimed.

## 1. Verified current position

- Product direction: genuine top-down 3D from project inception; simulation logic independent of rendering.
- Delivery roadmap: ten stages; first enterable, navigable and testable world remains Stage 3 after Stages 0–2.
- Main branch contains World Lab planning and governance documents; it does not contain the full app implementation.
- A separate `stage0/godot-feasibility-prototype` branch exists and is a World Lab feasibility prototype, not a production engine selection.
- The stale `v0.3.0-rapid-build` branch head has been force-reset to the World Lab `main` commit `a41543c539eeb8e0f641a58554f894be8ab10c40`; its obsolete Kotlin/Android companion-app files are no longer present at that branch head. Historical commits remain in Git history. The branch name itself is stale and should be removed/renamed when branch-administration access is available.
- Godot 4.8 feasibility CI evidence includes headless project import, fixed-step simulation test, 3D main-scene smoke test, Android Compatibility and Mobile debug APK export, signing and APK verification (CI run [#52623813618](https://github.com/PeareMichael/Pocket-Dude/actions/runs/52623813618); tested commit `9833e1d4f353b7f11e2f4042066dd822dce681c2`; artifact `world-lab-stage0-android-apks`, ID `18187649351`). These are CI results only.
- Physical Android installation, visual inspection, touch/camera validation, graphics-driver compatibility and device performance remain unverified. The exact Xperia L3 runtime graphics API/driver remains unverified.
- Godot is a leading prototype candidate, not an accepted production engine. Final selection remains an owner decision after evidence review.
- No Stage 1–9 acceptance is claimed. No first enterable world is claimed.

## 2. WL-0 work package tracker

Statuses distinguish planned documentation from operational evidence.

| ID | Work package | Status | Remaining exit evidence |
|---|---|---|---|
| WL-0.1 | Finalise WL Dev | In progress | Review consistency with existing development policies; confirm adoption record and cross-links |
| WL-0.2 | Specify/establish WLCC | In progress | Validate workflow in actual sessions; separate conversational controls from future in-app implementation |
| WL-0.3 | Establish WLEAS | In progress | Assurance procedure and initial risk register documented; complete owner/workstream assignment and review cadence evidence |
| WL-0.4 | Establish WLDM | In progress | Management procedure documented; populate full canonical task inventory and dependency links |
| WL-0.5 | Complete Master Specs and roadmap | In progress | Integrate accepted WL-0, four-system framework, 3D end-state and all approved decisions; read-back review |
| WL-0.6 | Define simulation systems/modules | In progress | Initial catalogue documented; confirm interfaces, ownership and test boundaries |
| WL-0.7 | Map architecture/dependencies/interfaces | In progress | Initial dependency map documented; complete interface register and validate graph |
| WL-0.8 | Define end-state feature requirements | In progress | Initial feature catalogue and staged traceability documented; reconcile all roadmap features and open product questions |
| WL-0.9 | Evaluate/select technology | In progress | Physical-device evidence, comparative prototype evidence and explicit owner engine decision |
| WL-0.10 | Mobile feasibility/performance | In progress | Real-device install, render/input tests, performance/thermal/battery measurements and device matrix |
| WL-0.11 | Build/test/data infrastructure | In progress | Reproducible documented setup; local build/test/export; versioned save schema and migration/recovery tests |
| WL-0.12 | Security/quality/continuity/governance | In progress | Complete threat/content validation, licensing/supply-chain, backup/recovery and continuity procedures |
| WL-0.13 | First playable implementation milestone | Planned | Vertical-slice definition, dependencies, acceptance criteria and test/evidence plan |
| WL-0.14 | Final readiness review | Not started | All WL-0 exit evidence reviewed; critical blockers resolved/dispositioned; explicit readiness decision |

WL-0 work may proceed in parallel where dependencies allow. The tracker must be updated from verified evidence, not optimistic assumptions.

## 3. Stage 0 legacy task mapping

Existing S0.1–S0.7 records remain traceable and are not deleted or renumbered. They map into WL-0 as follows:
- S0.1 repository/decision recovery → WL-0.5, WL-0.11, WL-0.12.
- S0.2 product scope/first-world definition → WL-0.5, WL-0.8, WL-0.13.
- S0.3 3D feasibility/technology → WL-0.9, WL-0.10, WL-0.11.
- S0.4 architecture/interfaces → WL-0.6, WL-0.7.
- S0.5 data/versioning/compatibility → WL-0.7, WL-0.11, WL-0.12.
- S0.6 testing/delivery strategy → WL-0.11, WL-0.12, WL-0.13.
- S0.7 risks/roadmap/acceptance → WL-0.3, WL-0.4, WL-0.5, WL-0.14.

## 4. Initial WLEAS risk register

| ID | Risk | Initial rating | Mitigation / verification | Status |
|---|---|---|---|---|
| WLR-01 | Engine/renderer may not support intended Android devices and graphics APIs | High | Physical-device compatibility tests; record OS/API/driver; compare renderers | Open |
| WLR-02 | 3D rendering plus autonomous agents may exceed mobile CPU/GPU/memory/thermal budgets | High | Representative workload profiling; progressive load tests; independent visual/simulation quality controls | Open |
| WLR-03 | Simulation logic may become coupled to engine scene/render frame lifecycle | High | Domain-level tests, explicit adapters, fixed-step simulation tests and architecture review | Mitigated by design; monitor |
| WLR-04 | Agent AI, memory and population growth may cause unbounded latency/resource use | High | Define budgets, scheduling, caps, instrumentation and stress tests before scaling | Open |
| WLR-05 | Save data may corrupt or become incompatible as world schemas evolve | High | Versioned schemas, migrations, atomic save strategy, backup/restore and failure-injection tests | Open |
| WLR-06 | Obsolete companion-app branch may be mistaken for World Lab | High | Keep excluded from main; remove its files/content from the obsolete branch; verify no old product references remain | Cleanup pending |
| WLR-07 | Imported/generated world content may be malformed or resource-exhausting | Medium | Strict schema validation, size/complexity limits, safe parsing and negative tests | Open |
| WLR-08 | Dependency/engine changes may introduce licence, supply-chain or maintenance risks | Medium | Dependency inventory, licence checks, pinned/reviewed versions and update policy | Open |
| WLR-09 | AI/provider outages, latency or nondeterminism may undermine local simulation | Medium | Keep core simulation local; isolate optional adapters; record seeds/configuration and failure behaviour | Open |
| WLR-10 | Scope creep may delay first enterable world | High | Stage gates, feature traceability, owner approval for scope changes and roadmap reviews | Open |
| WLR-11 | Session/context loss may cause duplicated work or false progress | Medium | GitHub source of truth, recovery checkpoints, commit/test evidence and next-action record | Mitigation planned |
| WLR-12 | Performance claims may be made from CI or unrepresentative hardware | High | Separate CI evidence from device evidence; record device, workload, duration and raw measurements | Open |

Ratings are qualitative triage, not measured probabilities. Reassess at each milestone and after material architecture/device evidence.

## 5. Outstanding technical decisions and owner gates

- Production engine and renderer: owner decision pending; Godot 4.8 remains a prototype candidate only.
- Android minimum OS/API and graphics backend: pending device/engine evidence.
- Physics/spatial-query approach: pending bounded evaluation.
- Simulation tick/time/threading model: logical principles documented; implementation decision pending.
- Data encoding, packaging and migration: design and prototype validation pending.
- First-world interaction and user-presence/avatar: product detail pending owner confirmation where it changes experience.
- Evidence-based device tiers and agent/population budgets: provisional only.
- No spending, paid services, credentials, publication, deployment, release or other protected action is authorised by this tracker.

## 6. Evidence ledger

| Date | Commit / run | Environment | Result | Limitations |
|---|---|---|---|---|
| 2026-12-29 | Commit `9833e1d4f353b7f11e2f4042066dd822dce681c2`; CI run [#52623813618](https://github.com/PeareMichael/Pocket-Dude/actions/runs/52623813618) | GitHub Actions | Pass: Godot 4.8 project import, fixed-step simulation test, 3D main-scene smoke test, Compatibility and Mobile Android APK export, signing and APK verification | CI only; no physical device install, visual inspection or performance data |

Never convert Not Run to Passed without executing and recording the check. Retain exact test commands, environment, commit and artifacts where available.

## 7. Next dependency-ready actions

1. Save/read-back verify WL Dev, WLCC, WLEAS, WLDM and WL-0 framework documents.
2. Integrate WL-0 into the Master Roadmap and preserve all ten existing delivery stages and S0.x mappings.
3. Finalise architecture/system catalogue, dependency map and interface/data ownership.
4. Complete end-state feature catalogue and traceability to stages/tests.
5. Continue Godot/Android feasibility using physical-device tests; do not make production engine selection without owner review.
6. Establish reproducible local build/test/export instructions and data schema/migration/recovery tests.
7. Complete security, licensing, supply-chain, backup/recovery and continuity procedures.
8. Define the first playable vertical slice and objective acceptance tests.
9. Remove obsolete companion-app content from the stale branch without merging it into World Lab.
10. Run WL-0.14 final readiness review only after all required evidence exists.

## 8. Update discipline

Every update must record exact branch, commit, changed files, test/build/device evidence, risks, blockers, approvals and next actions. Distinguish Planned, Implemented, Tested, Verified and Accepted. Do not claim a milestone or repository update without read-back verification.
