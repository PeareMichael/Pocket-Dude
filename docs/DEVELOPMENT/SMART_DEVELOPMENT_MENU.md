# WLCC — World Lab Command Centre

**Formal name:** World Lab Command Centre.  
**Short name:** WLCC.  
**Purpose:** The smart menu and conversational operator interface for controlling World Lab development.

## Main controls

1. **NEXT STEP** — highest-priority dependency-ready task, why it is next, acceptance checks and blockers.
2. **RECOMMENDATIONS** — evidence-based improvements, benefits, risks and roadmap impact.
3. **REALIGN ROADMAP** — review scope, priorities, dependencies and sequencing. Material product changes require owner approval.
4. **SMART CONTINUE** — continue safe, authorised, dependency-ready work in the active session.
5. **DECISIONS FOR YOU** — exact owner decisions/approvals, recommendation, alternatives and consequences.
6. **PROJECT PROGRESS** — verified milestone, task, test, risk and blocker status.
7. **ROADMAP** — staged outcomes, milestones and dependencies.
8. **PAUSE / STOP** — stop the specified work and preserve a recovery checkpoint.

## Interaction contract

- Render functional selectable controls when the chat interface supports them; otherwise provide a clear text-reply fallback.
- Every control submits one specific conversational instruction; no decorative or inert buttons.
- For owner input, state status, exact decision/action, why now, recommendation, meaningful alternatives, consequences, dependent paused work and independent work.
- Ask only for essential input. Continue safe independent work while a decision is pending.
- Silence, defaults, preselected values and generic acknowledgement never count as approval.
- Do not interrupt for routine reversible technical choices, checks, commits or documentation already authorised.
- Preserve separate approval gates for spending, credentials, destructive changes, external services, merge/release/publication/deployment and material product changes.
- Do not represent a conversational menu as a persistent in-app interface or background agent. Those require separate implementation and testing.

## Automation preferences

AUTO SPEED, FULL AUTO and FOCUS are separate preferences, not permissions. Changing a toggle only changes the setting; it does not execute or authorise an action. Always report the actual current setting and behaviour rather than assuming it.

## Session recovery and handoff

Recover repository/branch/commit, active milestone, unfinished tasks, tests, blockers, decisions and next authorised actions before continuing. At a pause, preserve a verified checkpoint and show the relevant next-step/decision controls. Never claim work continues in the background after the active session ends.

## WL-0.2 status

This document specifies WLCC behaviour. It does not prove a persistent application menu or automation controls have been implemented. WL-0.2 must distinguish the working conversational workflow from future in-product UI implementation.
