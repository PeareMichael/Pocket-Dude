# WL-ADE — Canonical Execution State and Dependency Model

**Work package:** WL-0.15 / ADE-G04  
**Priority:** P0  
**Status:** Design draft; implementation and operational synchronisation proof pending  
**Authority:** WLDM owns execution-state coordination. WL Dev, WLCC and WLEAS retain their specialist authorities.

## 1. Purpose and design decision

Establish one canonical, recoverable representation of delivery execution state so requirements, tasks, dependencies, decisions, risks, tests, artifacts, approvals and checkpoints remain connected across the lifecycle.

**Design decision:** use a repository-backed, version-controlled canonical state snapshot with stable IDs and append-only state-change events. Markdown specialist documents remain authoritative for their own content. The execution model stores typed records and links/references; it must not duplicate or silently supersede the Master Product Specification, Master Roadmap, decision log, WLEAS risk register, test reports or artifact records.

This is a data and coordination design. It does not claim that a database, automatic synchroniser, graph engine, background worker or validator is already implemented.

## 2. Source-of-truth ownership

| Information | Canonical authority | Execution-state representation |
|---|---|---|
| Product intent, scope and requirements | Master Product Specification and approved requirement records | Stable requirement ID, status, acceptance reference and links |
| Roadmap stages and milestone sequence | Master Roadmap | Milestone ID and traceability reference |
| Task execution and dependencies | WLDM canonical execution state | Full task record and dependency edges |
| Engineering rules | WL Dev | Version/reference only; never copy rules into task state |
| Operator requests and owner decisions | WLCC plus authoritative decision record | Request/decision ID, exact action, approval state and evidence reference |
| Risks and assurance dispositions | WLEAS risk register | Risk ID, current disposition reference and impact flag |
| Architecture and interfaces | Master Technical Architecture and interface records | Stable architecture/interface IDs and version references |
| Tests and verification | Test records/CI evidence under WL Dev | Test/check IDs, result, environment and immutable evidence references |
| Build artifacts and provenance | Build/release evidence records | Artifact ID, source commit, checksum and provenance link |
| Session/milestone recovery | WLDM checkpoint and Project State & Recovery | Snapshot ID, baseline commit and resume pointer |

If a source authority changes, linked execution records must be reviewed for staleness. A copied summary is never a substitute for the source record.

## 3. Canonical entities and identifiers

All identifiers are stable, globally unique within the project and never reused. Existing IDs must be retained.

| Entity | Identifier convention | Minimum identity |
|---|---|---|
| Requirement | Existing requirement ID; otherwise `REQ-<AREA>-<NNN>` | Outcome, acceptance criteria, source authority |
| Milestone/work package | Existing roadmap/WL-0 ID | Parent stage and acceptance reference |
| Task | `TASK-<STAGE>-<NNN>` | Parent, objective, owner, status, acceptance |
| Dependency edge | `DEP-<NNN>` | Predecessor, successor, relationship and rationale |
| Decision | Existing decision-log ID | Authority, decision state, scope and evidence |
| Risk | Existing WLEAS risk ID | Owner, rating, mitigation and disposition reference |
| Test/check | Existing test ID or `CHK-<STAGE>-<NNN>` | Method, expected result, actual result and evidence |
| Artifact | `ART-<TYPE>-<NNN>` or immutable provider ID | Digest, source commit and provenance |
| Approval request | `APR-<NNN>` | Exact protected action, scope, approver and state |
| Checkpoint | `CKP-<YYYYMMDD>-<NNN>` | Snapshot, branch, commit and recovery instructions |
| Event | `EVT-<monotonic-sequence>` | Entity, prior/new state, actor, timestamp and reason |

Do not mint a second ID for an existing authoritative record. External IDs (GitHub issue, PR, workflow run, artifact) are stored as namespaced references alongside the stable project ID.

## 4. Canonical state snapshot

The canonical snapshot is a validated, versioned data document containing:

- **Metadata:** schema version, project ID, snapshot ID, created time, source branch/commit, previous snapshot and integrity/checksum metadata where supported.
- **Work items:** requirements, milestones, tasks, defects and improvements, each with typed fields and authoritative references.
- **Dependency edges:** explicit directed links between work items, with relationship type, blocking flag, rationale and status.
- **Decision references:** decision ID, current state, authority, scope, source revision and whether the decision is stale.
- **Risk references:** WLEAS risk ID, severity/disposition reference, owner and affected work items.
- **Verification records:** test/check ID, status (Passed, Failed, Not Run, Blocked), tested commit, environment, command/procedure and evidence reference.
- **Artifact references:** artifact ID, type, digest/checksum, source commit, build run and provenance.
- **Approval requests:** exact protected action and target, requested scope, owner/approver, state, expiry/review trigger and evidence. Approval is never inferred from task status.
- **Checkpoints:** snapshot ID, branch/ref, commit, pending tasks, open blockers, outstanding decisions and resume instructions.
- **Event cursor:** last incorporated event sequence and links to the append-only event history.

The machine-readable schema is maintained at [`schemas/wl-execution-state.schema.json`](schemas/wl-execution-state.schema.json). The schema validates shape and basic invariants; cross-record and graph validation require a separate validator.

## 5. Work-item lifecycle and state semantics

Use the established WLDM lifecycle where applicable:

`Proposed → Planned → Ready → In Progress → Implemented → Tested → Verified → Accepted`

Additional states: `Blocked`, `Deferred`, `Superseded`.

Rules:

1. A task may enter Ready only when required inputs, dependencies, scope, acceptance checks and permissions are available.
2. Implemented means the bounded change exists; it does not mean tests passed.
3. Tested records actual test execution and its result; Not Run is never a pass.
4. Verified means required evidence has been reviewed against acceptance criteria.
5. Accepted is a distinct acceptance decision by the correct authority; technical verification does not imply owner acceptance.
6. Blocked requires a named blocking dependency, reason, owner and next review/trigger.
7. Deferred and Superseded require rationale and links to the decision or replacement.
8. A status transition records actor, timestamp, reason, previous state, new state and evidence where relevant.

Approval state is an independent lifecycle: `Not Required`, `Not Requested`, `Pending`, `Approved`, `Rejected`, `Expired`, `Withdrawn`. It applies only to the exact action and scope named in the approval request. Any material change to target, scope, risk or baseline invalidates the approval pending re-review.

Test state is independent: `Not Run`, `Passed`, `Failed`, `Blocked`, `Inconclusive`. Build and device evidence must identify their actual environment; CI evidence cannot satisfy a physical-device check.

## 6. Dependency graph and planning rules

Represent dependencies as directed edges from prerequisite to dependent task. Supported relationships:

- `blocks`: successor cannot become Ready until predecessor satisfies the required exit state.
- `requires-interface`: successor requires a named interface/contract version.
- `evidence-from`: successor consumes evidence produced by predecessor but may be planned before it completes.
- `related-to`: informational link; does not block.

Graph rules:

1. Blocking dependencies must be acyclic. Detect cycles before accepting a plan.
2. Every edge has a rationale and is linked to an acceptance criterion, interface or explicit sequencing constraint.
3. A task cannot be Ready when a required blocking predecessor is unsatisfied.
4. Critical path and parallel-safe work are derived views, not separately maintained truth.
5. Parallel tasks require disjoint ownership/edit boundaries or an explicit integration contract and conflict-resolution owner.
6. A changed interface, requirement, decision or baseline triggers impact analysis on downstream nodes.
7. A blocked critical-path task must expose independent, dependency-ready work where available.
8. No automated reordering may override owner priority, protected decisions or the Master Roadmap.

## 7. Traceability and integrity invariants

The validator must check:

- Every task links to a milestone/work package and at least one requirement, approved maintenance obligation or explicit governance task.
- Every dependency endpoint exists; no orphan edges or duplicate IDs.
- No cycle exists in the blocking dependency graph.
- Every Accepted task has its required verification and acceptance evidence.
- Every Verified item references evidence for the current change/baseline.
- Every protected action has a matching approval request; only Approved for the exact action permits execution.
- Every open blocker has an owner, reason and next action/review trigger.
- Every test result records the tested commit and environment; missing evidence is Not Run or Inconclusive, never Passed.
- Every artifact has provenance to a source commit and build process.
- Every checkpoint identifies exact repository, branch/ref and commit and has a recoverable resume pointer.
- Superseded records link to replacements; history is retained.
- Source revisions are checked for stale decision, risk, requirement, interface and approval references.

Validation failure prevents state promotion; it does not silently rewrite source records. The validator emits actionable findings with record IDs and suggested owner/workstream.

## 8. Event history, concurrency and synchronisation

The snapshot is the current materialised view; an append-only event history preserves how it changed.

Each event records: event ID/sequence, entity ID/type, event type, prior and resulting state or changed fields, actor/process, timestamp with timezone, reason, source evidence, source commit and correlation/handoff ID.

Concurrency rules:

- One writer owns a given canonical snapshot revision at a time.
- Updates must include the expected prior snapshot/revision; stale writes are rejected and reconciled, never blindly overwritten.
- Independent task changes may be prepared in parallel, but integration into the canonical snapshot is serialised.
- Conflicting edits to the same entity or dependency edge require explicit reconciliation.
- Event sequence and snapshot cursor must be monotonic; gaps or duplicate events trigger reconciliation.
- Git commits provide durable revision history, not by themselves a distributed lock or real-time multi-writer database.

Synchronisation sequence:

1. Read current branch/ref, commit and canonical snapshot.
2. Validate schema and current source revisions.
3. Apply one bounded state transition with expected prior revision.
4. Append event(s) and update materialised snapshot/cursor atomically in the same commit where practical.
5. Validate IDs, references, statuses and dependency graph.
6. Commit the change; capture exact SHA.
7. Read back snapshot and event history at the target branch.
8. Confirm the read-back matches the intended transition and record evidence.
9. On conflict, stop write, re-fetch, reconcile and retry only after recomputing the change.

If atomic multi-file update is not supported by the chosen tool, use a single-file canonical snapshot or a Git tree/commit operation that changes all related records in one commit. Never claim synchronisation from separate successful writes without a consistency check.

## 9. Checkpoint and recovery contract

A recovery checkpoint must include:

- Project ID, branch/ref, exact commit and snapshot ID/revision.
- Active milestone/work package and current objective.
- Ready, in-progress, blocked, deferred and superseded task IDs.
- Dependency graph revision and next dependency-ready action.
- Pending decisions and exact protected approvals.
- Open risks, assumptions and known limitations.
- Latest test/build/device evidence and tested commit/environment.
- Uncommitted work or explicitly none.
- Resume procedure and source records required.

Recovery must verify the checkpoint commit is reachable from the selected branch or explicitly restore the recorded ref; load the matching snapshot; replay only events after its cursor; revalidate dependencies and source revisions; invalidate stale approvals/evidence; then resume the next authorised task. Never infer that an earlier checkpoint is current merely because it exists.

## 10. Automation boundaries and fallback

When implemented, automation may validate schemas, link records, detect graph cycles, calculate readiness/critical path, identify stale evidence, create proposed tasks, update derived views and generate recovery summaries.

Until those capabilities are implemented and tested, perform the same checks manually and record them as manual. The current connected GitHub tools expose repository reads/writes and commit inspection; they do not establish a local database, shell-based validator, workflow dispatch, persistent worker or automatic background synchronisation. Do not describe this design as operational automation.

## 11. ADE-G04 acceptance plan

**Designed** when:
- Canonical entity types, IDs, status semantics and source-of-truth ownership are explicit.
- Dependency edges, graph invariants, traceability and parallel-work rules are defined.
- Snapshot, event history, concurrency, synchronisation and recovery contracts are defined.
- Approval, test, verification and acceptance states remain independent.
- A machine-readable schema exists and is linked to WLDM/recovery records.

**Operationally verified** only when a bounded proof demonstrates:
1. Create and validate linked requirement/task/dependency records.
2. Detect a missing reference, duplicate ID and blocking dependency cycle.
3. Reject a stale snapshot write and reconcile safely.
4. Apply a valid state transition and append event history.
5. Read back exact commit/snapshot and prove consistency.
6. Recompute readiness after a dependency or source decision changes.
7. Restore from a checkpoint and identify stale evidence/approvals.
8. Preserve protected-action pause and continue independent safe work.

**Current result:** Design draft and schema prepared. No validator, synchroniser, graph engine or automated recovery has been implemented or run. ADE-G04 remains In progress until review, repository integration and read-back verification; operational acceptance remains pending under ADE-G06.
