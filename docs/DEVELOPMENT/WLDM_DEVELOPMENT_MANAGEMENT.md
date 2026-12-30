# WLDM — World Lab Development Management

**Status:** Project coordination model established; task inventory is being populated through WL-0.  
**Purpose:** Coordinate delivery without creating competing sources of truth.

## 1. Responsibilities and authority

WLDM coordinates tasks, milestones, dependencies, decisions, risks, evidence and session continuity across WL Dev, WLCC, WLEAS, Master Specs and architecture records.

It does not replace:
- Master Product Specification for product intent.
- Master Roadmap for staged delivery.
- WL Dev for engineering/development rules.
- WLCC for operator-facing control and decision workflows.
- WLEAS for risk and assurance.
- Architecture and feature specifications for system contracts and requirements.

## 2. Task record schema

Every material task records:
- Unique ID, title and parent milestone/work package.
- Intended outcome, scope and explicit non-goals.
- Status and priority with rationale.
- Dependencies, blockers and interface contracts.
- Responsible workstream.
- Acceptance criteria and verification method.
- Required owner decision/approval, if any.
- Risks, assumptions and technical-debt links.
- Changed files, branch/commit and evidence references.
- Next action and handoff notes.

## 3. Status lifecycle

Use Planned → Ready → In Progress → Implemented → Tested → Verified → Accepted. Also allow Blocked, Deferred and Superseded. A task cannot skip evidence stages. A failed test returns it to In Progress or Blocked with the defect recorded. Owner acceptance is separate from technical verification.

## 4. Prioritisation

**P0 critical path:** WL-0.15 — Full End-to-End Autonomous Development System is now a mandatory prerequisite to the WL-0.14 final readiness review and to normal simulation implementation. WLDM must keep it visible at the top of the active queue, track its dependencies/evidence, and prevent the final readiness gate from passing until it is complete. This priority does not authorise skipping other WL-0 prerequisites or owner approvals.

Rank other work by:
1. Safety, security, data-loss and correctness risks.
2. Critical dependencies that unblock multiple tasks.
3. Active WL-0 or active-stage acceptance criteria.
4. High-impact uncertainty that can be tested cheaply.
5. User-visible value relative to effort and integration risk.
6. Necessary documentation, maintenance and test infrastructure.

Only parallelise tasks after ownership and interfaces are clear. Avoid concurrent edits to the same files.

## 5. Dependency and traceability control

Maintain links between end goals, systems, interfaces, work packages, roadmap stages, tasks, acceptance criteria, tests and evidence. A blocked task must state the exact dependency and identify safe independent work.

## 6. Milestone readiness and checkpoint control

WLDM maintains a durable readiness checkpoint before a milestone is labelled Ready. The checkpoint must:
- Establish the exact repository/branch/commit baseline and scope.
- Inventory every deliverable, inherited rule, accepted decision, approval and unfinished action relevant to the milestone.
- Verify entry criteria, dependencies, interfaces, sequencing and responsible workstreams.
- Confirm scope, non-goals, roadmap/specification traceability and acceptance criteria.
- Review risks, assumptions, debt, security/privacy, data compatibility and recovery.
- Identify required tools, environments, test/build paths and evidence, including device-specific checks where applicable.
- Record blockers, non-blocking constraints, pending owner decisions and protected actions.
- State the readiness outcome, rationale and next authorised action.
- Read back the saved checkpoint and linked source-of-truth records.

A readiness checkpoint is a control and recovery mechanism, not a substitute for implementation, testing, verification or owner acceptance. Use **Ready**, **Ready with documented constraints**, **Not ready** or **In progress** as the readiness outcome. Never hide an unresolved required prerequisite inside a generic note or treat silence as approval.

Re-run the audit when scope, dependencies, architecture, material decisions or baseline evidence changes. Preserve prior checkpoints as history; supersede them explicitly rather than silently overwriting the decision trail.

## 7. Session continuity

At session start recover repository, branch, commit, active milestone, task queue, test/build results, risks, blockers, owner decisions and next authorised actions. At a pause record completed work with evidence, unfinished tasks, exact blockers, latest verified commit and next action. Never claim background progress after the active session ends.

## 8. Change and approval control

Routine reversible technical choices may be made autonomously within approved scope and recorded. Material product changes, protected external actions, spending, credentials, destructive operations, publication, deployment, release and other owner-reserved decisions require explicit approval under the Decision and Approval Policy.

## 9. End-to-end autonomous development coordination

WLDM coordinates the full lifecycle specified in [Full End-to-End Autonomous Development System](FULL_END_TO_END_AUTONOMOUS_DEVELOPMENT_SYSTEM.md), from discovery and requirements through design, planning, implementation, verification, build, release, operations, maintenance, retirement and feedback. It must maintain explicit stage handoffs, inputs/outputs, entry/exit criteria, dependencies, evidence and responsible capabilities.

The autonomous operating loop recovers verified state; understands the goal and scope; reconciles source-of-truth records; identifies dependencies, risks and owner decisions; selects the best authorised dependency-ready action; executes and verifies it; updates records/checkpoints; and replans. WLDM owns task/milestone orchestration and status; WLCC owns operator interaction; WL Dev owns engineering rules; WLEAS owns assurance. WLDM must not silently absorb or override these authorities.

Routine reversible in-scope work should proceed autonomously where tools and permissions allow. Owner-reserved actions remain gated. When blocked, record the exact dependency and continue independent safe work. Measure efficiency using observed delivery, rework, blocked time, defect, verification and recovery data; do not invent targets or claim unavailable automation.

WL-0.15 is P0 and must produce lifecycle coverage, a real capability/tool gap inventory, a dependency-ordered implementation plan, clear autonomy/approval/security/recovery controls and an evidence-backed bounded end-to-end workflow. A specification alone is not operational proof. The WL-0.14 final readiness review cannot pass until this package and all other required WL-0 evidence are complete.

## 14. Paired update protocol as a development-system capability

WLDM must treat the paired WLS/WLI update protocol as a permanent product and delivery-system dependency. Every simulation or installer change must flow through one paired update candidate, with the unchanged side represented as a verified same-version no-op companion. The work record must identify which side changed, which side is no-op, both package/version identities, compatibility and signer/checksum verification, automated regression evidence, recovery behavior and owner-device acceptance state. A candidate is not an installable update until it has passed the established signing and package-validation gates; signing, publication, deployment and installation remain owner-controlled actions.

## 10. WL-0.4 exit evidence

WL-0.4 requires a canonical WL-0 task inventory, dependency links, status lifecycle, traceability, prioritisation, owner-approval flags and a usable recovery checkpoint. The project progress/risk register is the current status ledger; this file defines its coordination rules.


## 11. Lifecycle handoff contracts (WL-ADE / ADE-G02)

WLDM applies the shared [Lifecycle Handoff Contracts](LIFECYCLE_HANDOFF_CONTRACTS.md) to work moving through discovery, requirements, feasibility, design, planning, implementation, verification, build, release, operations, maintenance, retirement and feedback. Each handoff must carry stable record IDs, provenance, scope, acceptance criteria, dependencies, responsible capability, risk/approval state, evidence, unresolved items, next authorised action and recovery point.

The handoff contract is a coordination interface, not a transfer of specialist authority: WL Dev governs engineering rules, WLCC operator interaction, WLEAS assurance and WLDM lifecycle/task orchestration. The contract is designed; automated validation and end-to-end operational proof remain pending under ADE-G02.


## 12. Tool and permission register (WL-ADE / ADE-G03)

WLDM must consult and maintain the [Tool, Permission, Environment and Fallback Register](TOOL_PERMISSION_ENVIRONMENT_REGISTER.md) before assigning tool-dependent work. A listed connector is not proof that the required permission is granted. Verify the exact target, permission, result and read-back for each consequential operation. If a capability is unavailable, record the blocker and use the documented safe fallback; never escalate permissions or infer local/device/background/release capabilities.

The initial register is an observation of the connected environment on 2026-12-29. It must be refreshed when connections, permissions, environments or tool availability change. Operational acceptance remains pending.


## 13. Canonical execution state and dependency model (WL-ADE / ADE-G04)

WLDM's canonical task, dependency, approval, evidence and checkpoint model is defined in [Canonical Execution State and Dependency Model](CANONICAL_EXECUTION_STATE_AND_DEPENDENCY_MODEL.md). WLDM owns execution orchestration and status; source-of-truth ownership for product scope, engineering rules, assurance, architecture and release approval remains with the authorities identified in that model.

The design requires stable IDs, explicit dependency edge types, evidence-backed state transitions, append-only decision history where practical, stale-evidence/approval invalidation and safe parallelism. The initial repository ledger remains authoritative; no new database, task engine or background scheduler is implied. Automation and end-to-end validation remain pending.
