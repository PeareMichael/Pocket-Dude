# World Lab: AI Sim — Smart Development Menu

**Purpose:** Provide one consistent, decision-aware control menu for development, and make any required owner input unmistakable.

## 1. Governing principle
All development workflow, task selection, approvals, blockers, milestone gates and session handoffs are governed by this Smart Development Menu policy. The menu is a user-facing interaction contract, not a claim that a persistent application UI or background agent already exists.

Whenever the owner's input is required, present a clear menu in the active conversation before proceeding past that decision point. Do not bury requests for approval in progress reports or continue as though approval has been granted.

## 2. When the menu must appear
Show the menu whenever:
- Explicit owner approval is required for a protected action.
- A product/owner decision is needed to choose between materially different outcomes.
- A required input, access permission, file, repository detail or credential-free configuration is missing.
- A genuine blocker prevents all safe in-scope work.
- A milestone acceptance or stage gate requires owner review/acceptance.
- The authorised task queue is exhausted and the next action requires owner direction.
- The owner asks to see the menu, status or decisions.

Do not interrupt for routine technical decisions covered by the autonomous decision policy, routine tests, polls, commits, documentation updates or safe in-scope work.

## 3. Required menu contents
Every menu must state, in plain language:
1. **Why input is needed** — the exact decision, approval or missing item.
2. **What needs doing** — a concrete action, not a vague request.
3. **Why it matters now** — dependency, risk or milestone consequence.
4. **Recommended choice** — the assistant's recommendation and concise rationale.
5. **Alternatives** — only meaningful alternatives, with consequences.
6. **What happens next** — the exact work that follows each choice.
7. **What remains paused** — identify only the work that genuinely depends on the input.
8. **Independent work** — continue safe, authorised tasks that do not depend on the decision.

Use clear status labels such as ACTION REQUIRED, APPROVAL REQUIRED, OWNER DECISION, BLOCKED and MILESTONE REVIEW. Never imply that a choice has been made before the owner responds.

## 4. Menu action patterns
Use concise, explicit choices appropriate to the situation:
- **Approve and continue** — only for the exact action described and its stated boundaries.
- **Choose recommended option** — for a product decision with a recommendation.
- **Choose alternative** — identify the alternative and its consequences.
- **Provide required input** — state exactly what information is missing.
- **Defer** — record the decision and its impact; continue independent work.
- **Stop this work** — halt the affected task and record the instruction.
- **Review details** — show the relevant evidence, risk or comparison.

Never use an ambiguous button such as OK when the user is approving a consequential action. Approval controls must name the action and scope.

## 5. Development control menu
When showing the general control menu, use a consistent structure:
- **SMART CONTINUE:** continue authorised, dependency-ready work in the active session.
- **NEXT STEP:** show the single highest-priority next task and acceptance checks.
- **DECISIONS FOR YOU:** show only outstanding owner decisions and approvals.
- **PROJECT PROGRESS:** show verified milestone, task, test and blocker status.
- **ROADMAP:** inspect stages, dependencies and future deliverables.
- **PAUSE / STOP:** stop active work and preserve a recovery checkpoint.

Automation preferences (such as AUTO SPEED, FULL AUTO and FOCUS) must be displayed separately and their meanings must be explicit. A toggle changes the preference only; it must not silently approve protected actions or execute a task merely by being changed.

## 6. Approval safety
- A menu request is not approval.
- Approval applies only to the action and boundaries stated in the menu.
- No default, preselected option or silence may count as consent.
- Never bundle unrelated protected actions into one approval.
- Reconfirm if the scope or material risk changes.
- Preserve separate owner-only gates for merge, release, publication, deployment, spending, destructive changes and other protected actions where applicable.
- Routine reversible engineering decisions remain autonomous under DECISION_AND_APPROVAL_POLICY.md.

## 7. Blocker handling
When blocked, explain the evidence and dependency, offer a recommended resolution, and identify independent work that can continue. If safe work remains, continue it without repeatedly prompting the owner. If no safe work remains, show the menu and clearly state what input will unblock progress.

## 8. Milestone review
At a milestone gate, present:
- Deliverables and acceptance criteria.
- Verified implementation and commit references.
- Test/build/device results, including failures and Not Run items.
- Known limitations and residual risks.
- Any owner decision required to accept or proceed.
Do not mark a milestone owner-accepted until the owner explicitly accepts where required.

## 9. Session continuity
At session start, recover repository state and show the control menu when useful. If no owner input is required, proceed with the next authorised task rather than showing an unnecessary approval prompt. At pauses or completion, preserve the checkpoint and present the relevant next-step or decision menu.

## 10. Implementation status
This document defines the workflow policy. A persistent in-app menu, interactive automation toggles or background execution capability must be implemented and tested separately; conversational menus do not themselves create those capabilities.