# WL-ADE — Canonical Execution State and Dependency Model

**Work package:** WL-0.15 / ADE-G04  
**Priority:** P0  
**Status:** Design baseline; automated implementation and end-to-end validation pending  
**Owner capability:** WLDM, with WLCC/WLEAS/WL Dev authority preserved

## 1. Purpose

Define one coherent execution state model that connects the lifecycle handoff contracts to the repository's authoritative records. The model must make it possible to answer, from evidence:

- What outcome are we pursuing and why?
- Which requirements and decisions authorise it?
- What work items implement it?
- What dependencies and interfaces constrain the sequence?
- What risks, approvals and blockers affect it?
- Which tests/builds/artifacts verify it?
- What is actually complete, and what remains?
- Where can execution safely resume?

This design does not introduce a new database or claim automated synchronisation exists. Until a durable execution engine is implemented, the Git repository and its linked records remain the source of truth.

## 2. Authority and record ownership

| Record domain | Authoritative owner | Canonical source |
|---|---|---|
| Product goals, requirements, scope | Product specification authority / owner decisions | Master Product Specification and approved decision records |
| Engineering rules | WL Dev | World Lab Development Rules |
| Operator commands and owner decisions interface | WLCC | Smart Development Menu and decision records |
| Tasks, dependencies, milestones, execution status and checkpoints | WLDM | Project Progress and Risk Register plus linked task records |
| Risks, mitigations and residual risk | WLEAS | Project Progress and Risk Register risk register |
| Architecture and interfaces | Technical architecture authority | Master Technical Architecture and architecture registers |
| Delivery order and gates | Roadmap authority | Master Roadmap |
| Test/build evidence | Executing test/build workflow, indexed by WLDM | CI run/job/log/artifact records and evidence ledger |
| Recovery and session continuity | WLDM recovery procedure | Project State and Recovery |

A record may reference another authority but must not silently copy and diverge from it. Where two records conflict, pause affected work, identify the authoritative owner and reconcile with a recorded decision.

## 3. Canonical entities and relationships

Minimum entity types:

- **Goal:** intended end-state outcome.
- **Requirement:** stable, testable product or engineering need.
- **Decision:** approved or pending choice, rationale, authority and review trigger.
- **Architecture element/interface:** component, owner, contract and dependencies.
- **Milestone:** bounded outcome with entry/exit criteria and gate.
- **Task:** executable unit with scope, owner capability, dependencies and acceptance.
- **Risk:** failure mode, impact, mitigation, residual risk and review trigger.
- **Approval:** explicit owner authorisation for one bounded protected action.
- **Test/check:** method, target, expected result and execution status.
- **Build/artifact:** immutable output linked to source commit and configuration.
- **Evidence item:** source record, commit, test result, log, artifact or review.
- **Checkpoint:** recoverable snapshot of the active execution state.
- **Incident/feedback/improvement:** operational or user evidence routed back into the lifecycle.

Relationships must use stable IDs rather than titles alone. A task may satisfy multiple requirements; a requirement may be decomposed into multiple tasks. Dependencies must distinguish blocking predecessors from informational relationships.

## 4. Minimum task contract

Every executable task must carry:

- Stable task ID, title, type and parent milestone.
- Goal and requirement IDs it advances.
- Source/provenance and rationale.
- Scope, non-goals and expected output.
- Responsible capability/workstream.
- Preconditions, predecessor IDs and interface dependencies.
- Acceptance criteria and verification plan.
- Priority and ranking rationale.
- Linked risks, assumptions and technical debt.
- Required tools, permissions and environment.
- Approval dependency, if any, with exact protected action.
- Status, timestamps and state-change reason.
- Branch/ref and baseline commit; resulting commit when changed.
- Test/build/artifact evidence and limitations.
- Blocker reason, safe alternative and retry condition.
- Next authorised action and recovery checkpoint reference.

A task cannot be marked Ready if its blocking dependencies, authority, acceptance criteria or required environment are unresolved.

## 5. State machines

### Task status
Use the project lifecycle: Proposed → Planned → Ready → In Progress → Implemented → Tested → Verified → Accepted. Also support Blocked, Deferred and Superseded.

Rules:
- **Implemented** means the bounded change exists; it does not imply tests passed.
- **Tested** means specified checks were actually executed; record pass/fail and environment.
- **Verified** means the result was reviewed against the acceptance criteria and evidence is sufficient.
- **Accepted** is a separate acceptance decision by the authority defined for that task/milestone.
- A failed check returns the task to In Progress or Blocked with defect evidence.
- An owner approval is a separate linked record/state; it is never inferred from task status.

### Approval status
Pending → Approved / Rejected / Expired / Superseded.

Approval binds to exact action, target, scope, branch/version, limits and expiry/review condition. A materially changed action requires renewed approval.

### Evidence status
Planned → Collected → Reviewed → Accepted as sufficient / Rejected / Superseded.

Evidence records its source, commit/version, environment, date, method, result and limitations.

## 6. Dependency graph and scheduling

Each dependency edge must identify:
- Predecessor and successor IDs.
- Relationship type: blocking, interface, evidence, approval or informational.
- Reason and required output/contract.
- Responsible owner/capability.
- Readiness condition and evidence.
- Whether the dependency is external or owner-gated.

WLDM should derive:
- Ready tasks (all blocking dependencies satisfied).
- Blocked tasks and exact blocker.
- Critical path and tasks that unblock the most work.
- Safe parallel groups with non-overlapping edit/resource boundaries.
- Stale tasks whose source decision, interface or baseline changed.
- WIP and queue age to detect bottlenecks.

Never parallelise conflicting edits or tasks whose contracts are unstable. Recompute affected paths after material changes rather than replanning the entire programme unnecessarily.

## 7. Event history and source-of-truth synchronisation

Record consequential changes as append-only events where practical:

- Event ID, timestamp, actor/capability and action.
- Entity ID and previous/new status.
- Reason and source decision/evidence.
- Commit/run/artifact reference where applicable.
- Approval/permission context.
- Result and failure details.

Current state may be a derived view, but history must remain auditable. Do not overwrite prior approval, test or milestone evidence to make the current status look cleaner.

Initial repository implementation may use Markdown tables and linked records. A machine-readable manifest or automation is a later implementation choice and must be justified by demonstrated need; do not create a database or complex schema prematurely.

## 8. Synchronisation and reconciliation rules

When records disagree:
1. Freeze only the affected transition; continue independent authorised tasks.
2. Identify each conflicting source and its authority.
3. Compare commit/version and provenance.
4. Apply the authoritative decision or request the required owner decision.
5. Record the reconciliation event and any invalidated downstream evidence.
6. Recompute affected dependencies and readiness.

When a source changes:
- Recheck linked tasks and acceptance criteria.
- Invalidate only evidence that the change actually affects.
- Mark approvals stale if the authorised action materially changed.
- Preserve previous results and explain why they no longer apply.

No synchronisation process may silently alter the Master Product Specification, WL Dev, roadmap scope or owner approval state.

## 9. Prioritisation and autonomous scheduling

Select the next action using, in order:
1. Safety, security, data integrity and correctness.
2. Explicit owner-gated decisions needed to unblock critical work.
3. Active milestone acceptance and critical-path dependencies.
4. High-impact uncertainty with a cheap, bounded experiment.
5. Unblock value and dependency fan-out.
6. User/product value relative to effort and integration risk.
7. Rework reduction, queue age and efficiency.
8. Maintenance/documentation required for reproducibility.

Autonomously select routine, reversible, in-scope tasks. Batch compatible reads and checks. Re-plan when tests fail, assumptions change, blockers appear or higher-priority risk is found. Do not optimise for task count or commit volume.

## 10. Checkpoint and recovery contract

A checkpoint must snapshot:
- Repository, branch, exact baseline commit and working-state limitation.
- Active goal, milestone and task.
- Ready/blocked/in-progress queue with dependencies.
- Current decisions and approvals, including exact scope and expiry.
- Risks, assumptions and changed interfaces.
- Latest test/build/artifact evidence and environment.
- In-flight operation and whether it is safe to retry.
- Next authorised action and protected actions not authorised.

Recovery must verify the current repository state, compare it to the checkpoint, detect intervening changes, restore the active queue and invalidate stale evidence/approvals as needed. A checkpoint never authorises a protected action.

## 11. Minimum operational views

WLCC should be able to present concise views derived from canonical state:

- **NOW:** active task and immediate action.
- **NEXT:** best dependency-ready task and why.
- **BLOCKED:** exact blocker, owner/decision and safe alternative.
- **QUEUE:** ready tasks ordered by priority.
- **DEPENDENCIES:** critical path and parallel-safe groups.
- **DECISIONS:** owner approvals needed, with consequences.
- **EVIDENCE:** tests/builds/reviews and limitations.
- **PROGRESS:** milestone status by evidence-backed lifecycle state.
- **RECOVERY:** last checkpoint and exact resume action.

If a view cannot be derived reliably, show it as unknown/incomplete rather than inventing a value.

## 12. ADE-G04 acceptance plan

**Designed** when:
- Entity types, stable IDs, authority ownership and relationships are defined.
- Task, dependency, approval, evidence and checkpoint contracts are explicit.
- State transitions prevent false completion/approval.
- Conflict reconciliation, invalidation and safe parallelism are defined.
- The model can be represented with current repository records without requiring premature infrastructure.

**Operationally Verified** only when:
- A real bounded task is traced from requirement to architecture, milestone, task, test and evidence.
- A dependency blocks and then correctly unlocks a task.
- A failed test returns work to the correct state with evidence.
- A source decision/interface change invalidates only affected downstream evidence.
- A checkpoint restores the correct task/dependency/approval state.
- WLCC views reflect repository state without contradiction.
- A protected action remains blocked until explicit approval.

No automated task engine, database, background scheduler or autonomous agent is claimed by this design document.


## 13. Minimal structured WLDS-G1 execution state implementation — 2026-12-30

A first dependency-free implementation now exists:

- Canonical shared record: `worldlab/execution_state.json`.
- Validation, transition and atomic persistence functions: `worldlab/wlds_execution_state.py`.
- Tests: `tests/test_wlds_execution_state.py`.
- CI entry point: `.github/workflows/wlds-g1-menu-contract.yml`, now running all `test_wlds_*.py` tests.

All three WLCC controls explicitly preflight the same JSON file through the same state module. The implementation validates unique task IDs and lifecycle states, applies an explicit transition allowlist, requires reasons, requires evidence for Tested/Verified, and requires an explicit approval ID for Accepted. Transitions append events. File persistence uses a temporary file and atomic replace.

The bounded tests cover valid lifecycle progression, blocked-and-resumed work, rejected transitions and missing evidence, explicit acceptance approval, and corrupted-file detection followed by known-good snapshot recovery. The initial CI execution on commit `5085d0579ca9c809b14c57644c581d5b25ab19b6` exposed stale static-contract expectations; those expectations were corrected. The subsequent CI run on commit `c0474cdd38b6bc801863d2ea0d1e06c87d7dfe76` passed the then-current test set. The latest run on commit `95a2286bf6ea37c1371d6d26769b07486fbd29e4` has completed the validation step successfully; final workflow status is being confirmed.

**Limitations:** this is a small local Python/JSON state library and checked-in seed record, not a concurrent multi-writer service, database, remote state API, autonomous scheduler or live ChatGPT callback integration. Git commits remain the durable shared history. Full operational acceptance remains pending.
