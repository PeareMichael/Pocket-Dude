# World Lab: AI Sim — Project State and Recovery

## 1. Source of truth
The Git repository is the authoritative record for project plans, decisions, code, tests and progress. Chat conversation summaries are helpful context but do not override current repository state. Verify branch, commit and files before claiming status.

## 2. Required checkpoint
Maintain a concise current-state record containing:
- Project/repository identity and active branch.
- Last verified commit SHA and verification time.
- Active stage and milestone.
- Current objective and next task.
- Completed tasks with evidence references.
- In-progress and blocked tasks with reasons.
- Latest test/build results and environment/device.
- Pending owner decisions and approvals.
- Risks, assumptions and known limitations.
- Exact next action.

A checkpoint is a durable recovery point, not a claim that work is complete or accepted. Save one at milestone start, after material decisions or verified changes, before/after risky operations, at a pause/handoff, and after a readiness review.

## 3. Milestone readiness checkpoint
Before a milestone is labelled Ready, create a readiness checkpoint that:
1. Identifies the exact repository, branch, baseline commit and milestone scope.
2. Lists every deliverable/work package and its status against observable exit criteria.
3. Checks inherited rules, decisions, approvals, previous milestones and unfinished actions so none are silently dropped.
4. Verifies dependencies, interfaces, ownership, inputs/outputs and sequencing.
5. Checks product scope, explicit non-goals and traceability to the Master Specs and roadmap.
6. Reviews risks, assumptions, technical debt, security/privacy, data compatibility and recovery implications.
7. Lists required tools, build/test paths, environments and evidence; distinguishes CI from physical-device evidence.
8. Records unresolved decisions, blockers, limitations and their effect on readiness.
9. Records the next authorised actions and any protected actions that still require owner approval.
10. Reads back the saved checkpoint and linked authoritative records.

Use these outcomes:
- **Ready:** all required entry criteria and dependencies are evidenced; no unresolved blocker prevents starting the milestone.
- **Ready with documented constraints:** only explicitly accepted, non-blocking limitations remain; record their owner, impact, mitigation and review trigger.
- **Not ready:** required evidence, dependency, decision or blocker remains unresolved.
- **In progress:** readiness audit/checkpoint itself is unfinished.

Do not use Ready to mean Implemented, Tested, Verified or Accepted. Those are separate lifecycle states. A readiness review cannot grant approvals reserved to the owner.

## 4. Session recovery procedure
1. Read the Master Roadmap and this recovery record.
2. Read the progress tracker and decision log.
3. Inspect repository branch and latest commit.
4. Inspect working tree and relevant files.
5. Reconcile claimed completion against code, tests and evidence.
6. Correct stale status rather than carrying it forward.
7. Identify the active milestone and next dependency-ready task.
8. Continue only within current authorisations.

## 5. Evidence and honesty
Link records to commit SHAs, test reports, build artifacts and device observations where available. Clearly label estimates, assumptions, unverified claims and planned work. Never fabricate timestamps, test results, device access, commits or background progress.

## 6. Backup and recovery
Use version control and appropriate backups for valuable user data and release artifacts. Before migrations or destructive operations, verify backups and obtain required approval. Document recovery steps and test them where practical. Do not store secrets in the repository or progress records.


## 7. Current priority checkpoint — 2026-12-29

- **Repository:** `PeareMichael/Pocket-Dude` (temporary repository slug; product identity remains World Lab: AI Sim).
- **Branch:** `main`.
- **Priority:** P0 — WL-0.15, Full End-to-End Autonomous Development System.
- **Purpose:** Establish a complete, intelligent and efficient development operation covering discovery, requirements, design, planning, implementation, testing, builds, release, operations, maintenance, retirement and feedback.
- **Required behaviour:** dependency-aware autonomous planning and execution; continuous verification, diagnosis, recovery and replanning; shared project state and evidence; efficiency optimisation; explicit protected-action approvals.
- **System boundaries:** WL Dev remains the engineering standard; WLCC the operator interface; WLDM the management/orchestration authority; WLEAS the assurance authority. No silent merger or replacement of these systems.
- **Historical gate relationship (superseded 2026-12-30):** Earlier planning required WL-0.15 and all WL-0 packages before normal simulation implementation. The owner has since narrowed this: complete essential foundations per increment; full WL-0.15/WL-0.14 completion is not a blanket Generation One prerequisite. WL-0.13/WL-0.14 identifiers remain for traceability.
- **Authoritative specification:** `docs/DEVELOPMENT/FULL_END_TO_END_AUTONOMOUS_DEVELOPMENT_SYSTEM.md`.
- **Updated records:** Master Roadmap, Project Progress and Risk Register, WLDM, World Lab Development Framework and this recovery record.
- **Status:** Priority and design specification recorded; implementation and end-to-end operational validation remain pending. WL-0 remains In progress; no readiness or acceptance claim is made.
- **Next action:** Execute WL-0.15 lifecycle/capability audit against the actual repository and available tools; reconcile gaps and dependencies; define the smallest safe implementation increments and the bounded end-to-end proof; update the tracker with evidence.

This checkpoint records a priority and a planned workstream, not completed autonomous capability. Resume by verifying the latest `main` commit and reading the linked authoritative records before acting.


## 8. WL-0.15 capability-audit checkpoint — 2026-12-29

- **Audit:** Initial repository/documentation and connected-tool capability audit completed and saved at `docs/DEVELOPMENT/WL_0_15_CAPABILITY_AUDIT.md`.
- **Audit outcome:** WL-0.15 In progress — not ready. Design and policy are substantial, but integrated operational lifecycle behaviour is not yet evidenced.
- **P0 gaps:** ADE-G02 lifecycle handoff contracts/shared record schemas; ADE-G03 verified tool/permission/environment/fallback register; ADE-G04 canonical task/dependency execution state; ADE-G06 executable bounded end-to-end proof with failure handling, recovery and approval pause.
- **P1 gaps:** ADE-G01 repository discoverability; ADE-G05 release/operations/support/maintenance/retirement procedures; ADE-G07 capability maturity/evidence ledger; ADE-G08 efficiency baselines and feedback loop.
- **Updated records:** capability audit, progress/risk register and README entry point.
- **Next authorised action:** define ADE-G02 lifecycle handoff contracts and common record schemas, preserving WL Dev/WLCC/WLDM/WLEAS authority boundaries. Then inventory actual tools/permissions/fallbacks (ADE-G03), followed by canonical execution state (ADE-G04).
- **Limits:** No project code changes, tests, builds, device checks, workflow dispatch, release or deployment were performed in this audit. Connected GitHub read/write and Actions inspection capabilities were observed; local shell, persistent background execution, device access and release/deployment capability were not established.

This checkpoint records audit findings and next actions, not WL-0.15 completion or WL-0 readiness.


## 9. WL-0.15 ADE-G02 design checkpoint — 2026-12-29

- **Completed design artifact:** `docs/DEVELOPMENT/LIFECYCLE_HANDOFF_CONTRACTS.md`.
- **Coverage:** all 13 lifecycle stages; common work-item schema; common handoff envelope; entry/exit criteria; approval and status transitions; automation requirements; operational validation plan.
- **Integration:** cross-linked from `docs/DEVELOPMENT/WLDM_DEVELOPMENT_MANAGEMENT.md`; progress recorded in `docs/PROJECT_PROGRESS_AND_RISK_REGISTER.md`.
- **Status:** ADE-G02 Designed; operational validation pending. This is not an implemented or tested autonomous workflow.
- **Next action:** ADE-G03 — inventory actual tools, permissions, execution environments, unavailable capabilities and manual fallbacks. Verify each operation and permission at use time; do not assume local shell, device access, workflow dispatch, background workers or release credentials.


## 10. WL-0.15 ADE-G03 design checkpoint — 2026-12-29

- **Completed design artifact:** `docs/DEVELOPMENT/TOOL_PERMISSION_ENVIRONMENT_REGISTER.md`.
- **Coverage:** observed repository and GitHub Actions capabilities; permission boundaries; local shell/build, workflow dispatch, device, background, multi-agent, external board, secrets and release capabilities not established; verification requirements and safe fallback ladder.
- **Integration:** cross-linked from WLDM; progress recorded in the project tracker.
- **Status:** ADE-G03 Designed; operational validation and refresh against the eventual build environment pending.
- **Next action:** ADE-G04 — define the canonical execution state/task/dependency model and how requirement IDs, tasks, decisions, risks, tests, artifacts, approvals and checkpoints remain linked and synchronised.


## 11. WL-0.15 ADE-G04 design checkpoint — 2026-12-29

- **Completed design artifact:** `docs/DEVELOPMENT/CANONICAL_EXECUTION_STATE_AND_DEPENDENCY_MODEL.md`.
- **Coverage:** canonical entity/record ownership; task, approval and evidence states; dependency graph; event history and reconciliation; autonomous prioritisation; checkpoint recovery; WLCC operational views; acceptance plan.
- **Integration:** cross-linked from WLDM; progress recorded in the project tracker.
- **Status:** ADE-G04 Designed; automated implementation and operational validation pending. Repository records remain the source of truth; no database or background execution is claimed.
- **Next action:** turn the designed model into a bounded operational workflow using currently verified GitHub capabilities, then define and run the ADE-G06 end-to-end proof once the safe execution boundary and test path are established. Refresh the tool register as permissions are verified.


## 12. WL-0.15 bounded repository operation proof — 2026-12-29

- **Proof branch:** `wl-ade/proof-repository-write-readback-2026-12-29`.
- **Baseline:** `da2ee5037eca131d4802f78e363a18f99446f1a5`.
- **Proof record:** `docs/DEVELOPMENT/PROOFS/WL_ADE_REPOSITORY_WRITE_READBACK_PROOF.md` on the proof branch.
- **Verified operation:** branch creation; documentation-only file creation; file read-back; commit/diff inspection; proof-result update and final read-back.
- **Proof commit:** `ea1c4fab3e7bfeb07072f770549233ffd5aac0bf`; final proof-file blob SHA: `fd9342fd9209fb6a116eaf6d9242cf559ac5079e`.
- **Result:** bounded GitHub repository write/read-back operation passed. Proof branch remains unmerged.
- **Limitations:** no code execution, CI workflow dispatch, tests/builds, failure injection, checkpoint recovery, protected-action pause, device validation, persistent background agent, release or deployment was exercised.
- **Next action:** continue building the controlled end-to-end proof around the verified operations; first establish a supported CI execution path or an owner-operated manual test path and define the failure/recovery/approval tests. Do not claim ADE-G06 complete.


## 13. Current authoritative recovery checkpoint — 2026-12-30

This section supersedes conflicting earlier product-scope, engine-selection and blanket-readiness statements in older recovery notes.

- **Project:** World Lab: AI Sim; repository slug `Pocket-Dude` remains temporary.
- **Current Generation One scope:** one chair only; genuine 3D; first-person; no visible player body; Android touch movement; sit on the chair.
- **Generation Two:** owner-feedback-led debugging and general improvements; preserve working Generation One behaviour.
- **Engine:** Godot 4.8 accepted as the initial engine direction. Keep simulation/world/save/AI logic engine-independent behind adapters. Renderer/device compatibility and performance remain to be measured.
- **Prerequisites:** do not require every WL-0 package, the full WL-0.15 capability set or WL-0.14 final review as a blanket gate before useful Generation One work. Complete essential foundations for each increment: scope, stable interfaces, build/install, signing/update integrity, data safety, relevant tests, recovery and evidence.
- **WLU-001:** release `v0.2.3`; WLS 0.2.2/code 4 and WLI 0.2.3/code 5. The owner confirmed combined update detection, installation, WLI component/version verification, and that movement and sitting work perfectly on the phone. Exact CI/release evidence and hashes are in `docs/PROJECT_MASTER_RECORD.md`.
- **Status boundary:** WLU-001 functional verification is not equivalent to full Generation One acceptance or WL-0 completion. WL-0 remains tracked; its former global readiness-gate relationship is narrowed by the owner decision.
- **Authoritative documents:** `docs/MASTER_PRODUCT_SPECIFICATION.md`, `docs/MASTER_ROADMAP_DRAFT.md`, `docs/FIRST_PLAYABLE_VERTICAL_SLICE.md`, `docs/FIRST_ENTERABLE_WORLD_ACCEPTANCE.md`, `docs/PROJECT_MASTER_RECORD.md`, `docs/PROJECT_PROGRESS_AND_RISK_REGISTER.md`, `docs/DEVELOPMENT/TECHNICAL_DECISION_LOG.md`.

### Resume procedure
1. Read the Project Master Record and current progress register.
2. Inspect the current main commit and active branch.
3. Preserve the accepted WLU-001 release baseline and signing identity.
4. Continue the next essential Generation One acceptance/fix task; do not revive house/garden/top-down scope.
5. Keep independent WL-0/WL-0.15 improvements moving in parallel where useful.
6. Do not perform protected release, publication, signing, deployment, destructive or credential actions without explicit owner approval.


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
