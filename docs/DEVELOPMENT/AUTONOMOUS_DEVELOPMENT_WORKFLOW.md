# World Lab: AI Sim — Autonomous Development Workflow

**Purpose:** Keep authorised development moving with minimal unnecessary interruption while preserving owner control and verifiable results.

## 1. Session start / recovery
1. Identify repository, branch and working tree state.
2. Read the Master Roadmap, progress tracker, decision log and recovery record.
3. Verify the latest commit and reconcile records against actual repository state.
4. Identify the active milestone, its acceptance criteria, completed work, unfinished tasks, test failures, blockers and owner decisions.
5. State the next task internally and proceed if authorised; ask only when a genuine owner decision or protected action is required.

## 2. Continuous execution loop
Repeat until authorised ready work is exhausted or a stop condition is reached:
1. Refresh dependencies and task status.
2. Rank ready tasks using the prioritisation policy.
3. Select the highest-value task within the active milestone.
4. Define a bounded change and its acceptance checks.
5. Implement the change.
6. Run the smallest relevant fast checks, then broader checks as appropriate.
7. Fix failures without weakening tests or hiding defects.
8. Run regression/integration checks affected by the change.
9. Review diff, security, data compatibility and scope.
10. Commit only when repository workflow and permissions allow; never claim a commit without its returned SHA.
11. Read back the changed files/commit and update tracker/evidence.
12. Select the next ready task without unnecessary handoff.

## 3. Task prioritisation
Rank tasks in this order, balancing urgency and value:
- Safety, data-loss, security or correctness risks.
- Critical dependencies that unblock several milestone tasks.
- Active-milestone acceptance requirements.
- High-risk assumptions that can be cheaply validated early.
- Tasks with high user-visible value and low integration risk.
- Documentation and maintenance required to keep work reproducible.
Do not optimise for lines of code, number of commits or superficial activity.

## 4. Blocker protocol
For every blocked task record: reason, evidence, affected dependency, owner (if known), possible resolutions, a safe alternative task and the condition to retry. Do not repeat an unchanged failed attempt. Work around a blocker only if the alternative is in scope and does not conceal or bypass the dependency.

## 5. Parallel work
Parallelise only independent tasks with clear interfaces and separate file/component ownership. Before parallel work, define contracts and integration points. Avoid concurrent edits to the same files. Integrate frequently, run combined tests, and stop parallelisation when coordination cost or merge risk exceeds expected benefit. Parallel agents/tools must not receive broader permissions than the task requires.

## 6. Decision and approval routing
Use DECISION_AND_APPROVAL_POLICY.md. Make routine reversible technical decisions autonomously. Escalate product choices, scope changes, material trade-offs and protected actions. Batch non-urgent owner decisions into a concise decision queue rather than interrupting repeatedly.

## 7. Stop conditions
Stop or request input only for: required owner decision; explicit approval boundary; credentials/security-sensitive access; spending; legal commitment; public release/deployment; irreversible/destructive action; genuine blocker with no safe in-scope work; or exhausted authorised tasks. Routine checks, polls and completed subtasks are not reasons to stop.

## 8. End-of-session checkpoint
Record last verified commit, active milestone, completed tasks, outstanding tasks, tests and results, blockers, pending owner decisions, next task and any environment limitations. Clearly distinguish work completed in this session from work merely planned.


## Smart Development Menu governance
The Smart Development Menu policy governs owner-input prompts, approval requests, blocker escalations, milestone reviews and development control-menu behaviour. Follow docs/DEVELOPMENT/SMART_DEVELOPMENT_MENU.md. Show a clear menu whenever owner input is required; do not interrupt for routine autonomous technical work. Continue independent authorised work while a decision is pending. Conversational controls do not imply background execution or a persistent in-app menu.

## Functional owner-input menu requirement
Whenever owner input is required, follow SMART_DEVELOPMENT_MENU.md and render actual selectable conversational controls wherever supported. Each control must submit its precise choice; never show inert/decorative controls or treat silence as approval. If controls are unavailable, give concise named reply choices. Use a text input/direct request for missing information. Keep routine authorised work moving and do not interrupt for decisions covered by the autonomous technical decision policy. These conversational controls do not imply background execution or an in-app menu.
