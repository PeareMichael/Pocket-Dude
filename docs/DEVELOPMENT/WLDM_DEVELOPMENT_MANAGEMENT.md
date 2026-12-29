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

Rank work by:
1. Safety, security, data-loss and correctness risks.
2. Critical dependencies that unblock multiple tasks.
3. Active WL-0 or active-stage acceptance criteria.
4. High-impact uncertainty that can be tested cheaply.
5. User-visible value relative to effort and integration risk.
6. Necessary documentation, maintenance and test infrastructure.

Only parallelise tasks after ownership and interfaces are clear. Avoid concurrent edits to the same files.

## 5. Dependency and traceability control

Maintain links between end goals, systems, interfaces, work packages, roadmap stages, tasks, acceptance criteria, tests and evidence. A blocked task must state the exact dependency and identify safe independent work.

## 6. Session continuity

At session start recover repository, branch, commit, active milestone, task queue, test/build results, risks, blockers, owner decisions and next authorised actions. At a pause record completed work with evidence, unfinished tasks, exact blockers, latest verified commit and next action. Never claim background progress after the active session ends.

## 7. Change and approval control

Routine reversible technical choices may be made autonomously within approved scope and recorded. Material product changes, protected external actions, spending, credentials, destructive operations, publication, deployment, release and other owner-reserved decisions require explicit approval under the Decision and Approval Policy.

## 8. WL-0.4 exit evidence

WL-0.4 requires a canonical WL-0 task inventory, dependency links, status lifecycle, traceability, prioritisation, owner-approval flags and a usable recovery checkpoint. The project progress/risk register is the current status ledger; this file defines its coordination rules.
