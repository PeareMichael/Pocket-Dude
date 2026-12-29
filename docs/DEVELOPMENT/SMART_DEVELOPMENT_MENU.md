# WLCC — World Lab Command Centre

**Formal name:** World Lab Command Centre.  
**Short name:** WLCC.  
**Purpose:** The smart operator interface for controlling World Lab development.

## Primary interface — exactly three controls

WLCC has exactly three primary colour-coded controls. Supporting capabilities are reached through these controls; they are not additional top-level buttons.

1. **GREEN — AUTO CONTINUE:** Continue advancing the current approved goal through the fastest safe, dependency-aware route. Select and execute authorised ready work, sequence the critical path, parallelise only independent work with stable interfaces, recover routine reversible failures, verify outcomes and replan from current evidence.
2. **AMBER — APPROVAL SEQUENCE:** Coordinate owner decisions and approvals in the correct dependency order. Prepare safe independent work while approvals are pending; batch related decisions where practical; explain the exact scope, reason, recommendation, alternatives, consequences and blocked work; resume automatically after an explicit approval. Never infer approval from silence, defaults, preselection or acknowledgement.
3. **RED — POSSIBLE FUTURE PROBLEMS & FIXES:** Identify emerging risks and likely future problems before they become defects; assess likelihood, impact, dependencies and evidence; find root causes; prepare proportionate preventative fixes; verify proposed fixes and assess regression risk. Distinguish possible risks from confirmed defects and urgent hazards. Do not change scope or apply protected/destructive fixes without required approval.

## Shared operating intelligence

All three controls use one shared operating model and one canonical task/dependency/approval/evidence state. Do not create separate task queues, conflicting status stores or duplicate progress trackers.

Shared capabilities:
- Goal and end-state tracking with explicit current-milestone boundaries.
- Dependency mapping, critical-path selection and controlled parallelism.
- One task queue and evidence-backed task lifecycle.
- Decision and approval dependency tracking, including stale/expired approval review.
- Risk detection, impact analysis, root-cause analysis and corrective/preventative action tracking.
- Session continuity, verified checkpoints and precise pause/resume.
- Resource and efficiency management, including bottleneck and duplicate-work detection.
- Proportional verification and regression prevention.
- A measured feedback loop that improves future decisions using observed outcomes, not guesses.

Authority remains separated: WL Dev governs development rules; WLDM governs tasks, dependencies and milestones; WLEAS governs assurance and risk controls; WLCC governs operator interaction. WLCC coordinates these authorities but does not replace or silently override them.

## Operating rules

### Goal completion and prioritisation
- Optimise verified progress toward the current approved goal, not activity or task count.
- Prioritise mandatory safety/correctness requirements, critical-path blockers, active-milestone acceptance criteria, high-impact uncertainty and then useful independent work.
- Keep future ideas in a backlog; do not silently expand the active milestone.
- Do not change the user's goal or accepted product direction without approval.

### Interruption and approval management
- Resolve routine, reversible, in-scope problems autonomously where capability and permission are verified.
- Batch non-urgent owner decisions and avoid interrupting for routine technical choices.
- Continue safe independent work while waiting.
- Interrupt immediately for urgent safety/security/data-loss risks or when a protected action is genuinely required.
- Reuse an approval only while its exact scope, conditions and context remain valid; re-request approval when material conditions change.
- Never bypass owner gates for spending, credentials, destructive changes, external services, material product changes, merge, release, publication or deployment.

### Proportional verification
- Match verification depth to change impact and risk: lightweight checks for low-risk documentation changes; relevant interface, integration and regression checks for system changes; comprehensive assurance for critical changes.
- Never reduce verification below the applicable WL Dev, WLEAS, task or milestone requirement.
- Reuse prior evidence only when it remains applicable to the exact current state; invalidate stale evidence when inputs or dependencies change.
- Distinguish implemented, tested, verified and accepted.

### Minimum Necessary Complexity
Choose the simplest reliable method that meets the requirement. Add complexity only when a demonstrated need or measurable benefit justifies its implementation, operational, security and maintenance costs. Do not optimise merely because something can be optimised; compare expected benefit against cost, risk and long-term burden. Prefer doing nothing over speculative changes with no justified benefit.

### Recovery and resumption
At pause or session end, preserve the exact repository/branch/commit, active milestone, verified progress, outstanding approvals, blockers, evidence and next authorised action. Resume from the last verified checkpoint; do not repeat completed work without a reason. Never claim background progress after the active session ends.

### Measurement and learning
Measure, where evidence is available, accepted outcomes, cycle time, blocked time, rework, defect/reopen rate, verification/build duration and recovery friction. Use observed results to improve prioritisation and workflows. Do not invent baselines, forecasts or efficiency gains.

## Interaction contract
- Render exactly three primary functional controls when the chat interface supports them; otherwise provide a clear text-reply fallback.
- Each control submits a specific conversational instruction and invokes its defined workflow.
- Supporting detail, status and owner decisions appear contextually within the selected workflow, not as additional primary buttons.
- For owner input, state the exact decision/action, why it is needed now, recommendation, meaningful alternatives, consequences, dependent paused work and safe independent work.
- Silence, defaults, preselected values and generic acknowledgement never count as approval.
- A conversational menu is not a persistent in-app interface or background agent. Those require separate implementation and testing.

## WL-0.2 status and acceptance
This document specifies WLCC behaviour. The core three-control architecture and operating principles are documented; actual-session workflow validation and any future persistent in-product UI implementation remain separate evidence requirements. This specification does not prove that a persistent application menu, background agent or autonomous execution infrastructure has been implemented.
