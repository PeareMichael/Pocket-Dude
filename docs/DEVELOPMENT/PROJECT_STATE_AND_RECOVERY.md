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
