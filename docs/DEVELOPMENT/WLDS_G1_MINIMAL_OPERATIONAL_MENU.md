# WLDS-G1 — Minimal Operational Command Menu

**System:** World Lab Development System (WLDS-G1)  
**Operator interface:** World Lab Command Centre (WLCC)  
**Mode:** Session-driven, evidence-backed operation  
**Primary controls:** Exactly three

## Purpose and boundary

This is the first operational WLCC menu. It converts the existing menu specification into three actionable workflows. The interface is operated through the ChatGPT conversation and connected repository tools. It is not a persistent Android screen or unattended background agent.

The repository remains the source of truth. Before work, check the current repository, branch, commit, approved scope, task state and evidence. A command starts a workflow; it does not itself prove that work succeeded.

## GREEN — AUTO CONTINUE

**Shared-state preflight:** Read and validate `worldlab/execution_state.json` using `worldlab/wlds_execution_state.py`, then call `dependency_readiness()` and `select_next_task()` from that module before reading the same canonical checkpoint and project-state records described under “One shared operating state”. Only tasks in Planned/Ready with all dependencies satisfied and required approval present are selectable.

**Command:** Continue the highest-priority safe, authorised, dependency-ready work toward the current approved goal.

1. Read the latest checkpoint and authoritative project records.
2. Confirm repository, branch, commit, active scope and acceptance criteria.
3. Identify ready work, blockers and critical-path dependencies.
4. Select the highest-value safe task.
5. Execute only work within existing authority and permissions.
6. Run proportionate checks and inspect the resulting diff.
7. Record commit, evidence, status and next authorised action.
8. Stop and explain if approval, capability or safety blocks progress.

Never merge, publish, release, deploy, spend money, alter credentials, perform destructive actions or change product scope without required explicit approval.

## AMBER — APPROVAL SEQUENCE

**Shared-state preflight:** Read and validate `worldlab/execution_state.json` using `worldlab/wlds_execution_state.py`, then call `dependency_readiness()` from that module and use its blocker list when ordering decisions, before reading the same canonical checkpoint and project-state records described under “One shared operating state”.

**Command:** Prepare and present the next required owner decision in dependency order.

1. Inspect pending decisions and approval dependencies.
2. Identify stale decisions whose scope or context changed.
3. Select the earliest decision blocking the critical path.
4. Present exact action, target, scope, reason, recommendation, alternatives and consequences.
5. Identify dependent paused work and safe independent work.
6. Wait for explicit approval or rejection. Silence and acknowledgement are not approval.
7. Record the decision and resume only work it authorises.

Never execute the protected action before explicit approval.

## RED — POSSIBLE FUTURE PROBLEMS & FIXES

**Shared-state preflight:** Read and validate `worldlab/execution_state.json` using `worldlab/wlds_execution_state.py`, then call `dependency_readiness()` from that module to expose unmet task dependencies and approval blockers, before reading the same canonical checkpoint and project-state records described under “One shared operating state”.

**Command:** Inspect active scope for emerging risks, likely failures and preventive fixes.

1. Inspect current changes, architecture boundaries, tests, dependencies and risk records.
2. Distinguish confirmed defects from possible risks and speculation.
3. Rank by likelihood, impact, urgency and evidence.
4. Identify root cause or uncertainty requiring a bounded test.
5. Propose the smallest proportionate mitigation and fallback.
6. Apply only safe, reversible, in-scope fixes already authorised.
7. Verify changes and regression risk; record residual risk and evidence.
8. Escalate protected, destructive or scope-changing fixes for approval.

## One shared operating state

All three controls use the same machine-readable project state at `worldlab/execution_state.json`, validated and transitioned through `worldlab/wlds_execution_state.py`, plus the same linked evidence/checkpoint records. Do not create independent queues or competing progress trackers. This checked-in JSON record is the canonical minimal state source; no database or background worker is implied. `dependency_readiness()` reports each Planned/Ready task's unmet predecessor IDs and approval blocker; a predecessor is satisfied at Implemented, Tested, Verified or Accepted. `select_next_task()` returns the first insertion-ordered eligible task, or `None` when no task is ready. The complete graph is validated before readiness is calculated: malformed, unknown, duplicate and self-dependencies are rejected, and depth-first traversal rejects cycles even when affected tasks are not currently selectable. This is deterministic basic readiness, not critical-path optimisation or parallel scheduling.

Minimum state:
- Current goal and active scope.
- Repository, branch and baseline/current commit.
- Current task and lifecycle status.
- Blocking dependencies and approvals.
- Risks and mitigations.
- Checks executed and results.
- Commits/artifacts and limitations.
- Next authorised action and recovery checkpoint.

Task lifecycle: Proposed → Planned → Ready → In Progress → Implemented → Tested → Verified → Accepted. Also support Blocked, Deferred and Superseded. These states are not interchangeable.

## Session start and stop

**Start:** Read this menu, WL Dev, the latest checkpoint and relevant product/technical authority. Confirm branch and source commit before editing.

**Stop:** Record exact branch/commit, completed work and evidence, active task, blockers/approvals and one next authorised action. Never claim background progress after a session ends.

## Minimal operational acceptance

WLDS-G1 minimal operation is demonstrated when:
1. All three controls are available and start distinct workflows.
2. Each workflow reads the same repository/project state.
3. Auto Continue respects approval boundaries.
4. Approval Sequence never treats silence as consent.
5. Risk Review distinguishes confirmed defects from possible risks and verifies fixes.
6. A checkpoint supports accurate resumption.
7. Outcomes are reported with branch/commit and evidence.

The controls can be exercised in ChatGPT. Repository-backed checkpoint and evidence recording must be exercised during real work before full operational acceptance is claimed. Persistent in-app UI and unattended automation are outside this minimal baseline.
