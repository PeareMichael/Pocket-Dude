# World Lab: AI Sim — Smart Development Menu

**Purpose:** One consistent, actionable control menu governs development, owner input, approvals, blockers, milestone gates and session handoffs.

## 1. Governing principle
Whenever the owner's input is required, show a clear menu in the active conversation with actual selectable response buttons wherever the ChatGPT interface supports them. Each button must submit a specific, unambiguous response into the conversation. Do not merely describe buttons that cannot be pressed. If interactive buttons are unavailable, provide clearly numbered or named reply choices as a fallback.

This is a conversational workflow contract. It does not claim that a persistent in-app menu, background agent or unattended execution system already exists. Those would require separate implementation and testing.

## 2. When the menu must appear
Show the menu whenever:
- Explicit owner approval is required for a protected action.
- A product/owner decision is needed between materially different outcomes.
- Required information, a file, repository detail or permission is missing.
- A genuine blocker prevents all safe in-scope work.
- A milestone acceptance or stage gate requires owner review.
- The authorised task queue is exhausted and the next action needs owner direction.
- The owner asks to see the menu, status or decisions.

Do not interrupt for routine technical decisions, tests, polls, commits, documentation updates or safe in-scope work already authorised.

## 3. Required menu contents
Every input request must state:
1. **Status:** ACTION REQUIRED, APPROVAL REQUIRED, OWNER DECISION, BLOCKED or MILESTONE REVIEW.
2. **What needs doing:** the exact action or information needed.
3. **Why now:** the dependency, risk or milestone consequence.
4. **Recommendation:** the preferred choice and reason.
5. **Alternatives:** meaningful alternatives and their consequences.
6. **Next steps:** what will happen after each choice.
7. **Paused work:** only the tasks genuinely dependent on the input.
8. **Independent work:** safe authorised work that can continue meanwhile.

Never imply a choice has been made before the owner responds.

## 4. Button and input requirements
When input is required, render real selectable controls in the conversation where supported. Use specific labels and wire each control to submit its exact choice as a new conversational response. Do not use decorative, inert or misleading buttons.

Use only the controls needed for that decision:
- **Approval:** e.g. "Approve [exact action] within [stated scope]" and "Do not approve".
- **Product decision:** one button per meaningful option, with the recommended option clearly identified; include "Defer decision" where useful.
- **Missing input:** a clearly labelled text input or direct request for the exact missing item; do not substitute an approval button.
- **Blocker:** "Use recommended resolution", "Choose alternative", or "Defer"; only offer an action if it is safe and within scope.
- **Milestone review:** "Accept milestone" only when all acceptance evidence is presented and owner acceptance is the required gate; otherwise provide "Request changes" and "Review evidence".
- **Pause/stop:** clearly scoped "Pause this work" or "Stop this task" control.

Buttons must:
- Describe the action they perform, not say only "OK" or "Continue" for consequential decisions.
- Submit only the selected decision; they must not silently perform a separate protected action.
- Never be preselected or treated as approved by silence.
- Preserve exact scope and exclusions in the approval request.
- Be accompanied by concise plain-language context.
- Offer a text-reply fallback if the interface cannot render functional controls.

For a decision with several options, use a compact set of buttons or a choice control, not a long questionnaire. Ask only for information essential to unblock work.

## 5. General development control menu
When the owner asks for the development menu or a session reaches a genuine handoff, show:
- **SMART CONTINUE:** continue authorised, dependency-ready work in the active session.
- **NEXT STEP:** show the highest-priority task and its acceptance checks.
- **DECISIONS FOR YOU:** show outstanding owner decisions and approvals.
- **PROJECT PROGRESS:** show verified milestone, task, test and blocker status.
- **ROADMAP:** review stages, dependencies and deliverables.
- **PAUSE / STOP:** stop active work and preserve a recovery checkpoint.

These should be functional conversational controls when rendered as buttons. Each submits the corresponding instruction into the current conversation; it does not imply background execution.

Automation preferences (AUTO SPEED, FULL AUTO and FOCUS) are separate settings. A toggle changes the preference only; it must not approve protected actions or execute work merely because it was toggled. Their current values and effects must be stated accurately, not assumed.

## 6. Approval safety
- A menu request is not approval.
- Approval applies only to the action and boundaries stated.
- Silence, defaults or a preselected choice never count as consent.
- Never bundle unrelated protected actions into one approval.
- Reconfirm if scope or material risk changes.
- Preserve separate owner-only gates for spending, credentials, destructive changes, merge/release/publication/deployment and other protected actions where applicable.
- Routine reversible engineering decisions remain autonomous under DECISION_AND_APPROVAL_POLICY.md.

## 7. Blocker handling
Explain the evidence and dependency, recommend a resolution, and identify independent work. Continue safe independent work without repeatedly prompting. If no safe work remains, show the actionable menu and state exactly what will unblock progress.

## 8. Milestone review
Present deliverables, acceptance criteria, verified implementation and commit references, test/build/device results (including failures and Not Run items), limitations and risks. Only then show the milestone acceptance control if owner acceptance is required. Never mark a milestone owner-accepted before explicit acceptance.

## 9. Session continuity
At session start, recover repository state and the active milestone. If no owner input is required, continue authorised work instead of showing an unnecessary approval prompt. At pauses or completion, preserve a verified checkpoint and show the relevant next-step or decision controls.

## 10. Implementation boundary
Functional conversational buttons are required whenever supported in ChatGPT responses. A persistent menu inside the World Lab application, persistent automation toggles, or true background execution are separate software features and must not be represented as already implemented.
