# WLCC — Core Architecture and Operating Contract

**Status:** Accepted design direction for WL-0.2; operational validation pending.  
**Parent milestone:** WL-0 — Project Foundation & Development Readiness.  
**Work package:** WL-0.2 — Specify/establish World Lab Command Centre.  
**Authority:** WLCC owns the operator-facing control and decision workflow. It does not replace WL Dev, WLDM or WLEAS.

## 1. Design decision

WLCC presents exactly three primary colour-coded controls:

- **Green — Auto Continue:** Continue advancing the current approved goal automatically through the fastest safe, dependency-aware route.
- **Amber — Approval Sequence:** Coordinate owner decisions and approvals in the correct order, prepare safe work while waiting and resume after explicit approval.
- **Red — Possible Future Problems & Fixes:** Predict emerging risks, analyse potential problems and prepare proportionate preventative/corrective fixes.

The three controls are the complete primary menu. Supporting capabilities are contextual functions inside these workflows, not additional top-level buttons.

## 2. Shared operating core

All three controls use one shared intelligence layer and one canonical task/dependency/approval/evidence state. They must not create separate task queues, competing status stores or duplicate progress trackers.

Shared capabilities include:
- Approved-goal and active-milestone tracking.
- Dependency mapping, critical-path prioritisation and safe parallelism.
- Canonical task queue and evidence-backed state transitions.
- Owner-decision and approval dependency tracking.
- Risk detection, impact analysis, root-cause analysis and fix tracking.
- Verified session checkpoints, recovery and resumption.
- Bottleneck/duplicate-work detection and resource/efficiency management.
- Proportional verification, regression prevention and evidence freshness.
- Outcome measurement and a feedback loop based on observed results.

## 3. Workflow contracts

### 3.1 Green — Auto Continue
1. Recover the latest verified project and session state.
2. Confirm the current approved goal, active milestone and scope boundaries.
3. Reconcile tasks, dependencies, risks, evidence and pending approvals.
4. Select the highest-priority authorised dependency-ready task.
5. Execute within verified tools, permissions and environments.
6. Verify proportionately to impact and applicable standards.
7. Record results, evidence, changed files and checkpoint.
8. Replan and continue while authorised work remains.

Prioritise mandatory safety/correctness requirements, critical-path blockers, active-milestone acceptance criteria, high-impact uncertainty and then useful independent work. Parallelise only where interfaces and ownership are clear.

### 3.2 Amber — Approval Sequence
1. Detect owner decisions and protected actions before reaching the execution boundary.
2. Map approval dependencies and order decisions to avoid repeated interruptions.
3. Prepare safe documentation, analysis and independent work before asking.
4. Batch related non-urgent decisions where this improves clarity.
5. Present exact scope, why now, recommendation, alternatives, consequences, dependent paused work and independent work.
6. Pause only the work dependent on the decision.
7. Resume automatically after explicit approval and revalidate that approval still matches the scope and conditions.

Silence, defaults, preselected values and generic acknowledgement are never approval. Do not bypass owner gates for spending, credentials, destructive changes, external services, material product changes, merge, release, publication or deployment. Re-request approval if material conditions change.

### 3.3 Red — Possible Future Problems & Fixes
1. Monitor evidence, dependencies, changes, assumptions and known limitations for emerging risk.
2. Distinguish possible risk, confirmed defect, urgent hazard and preventative improvement.
3. Assess likelihood, impact, urgency, evidence quality and downstream dependency effects.
4. Identify root causes rather than masking symptoms.
5. Prepare the smallest proportionate mitigation or fix.
6. Assess side effects, compatibility and regression risk.
7. Verify any authorised change and record residual risk.
8. Escalate protected, destructive or material scope changes for approval.

A speculative improvement is not automatically valuable. Doing nothing is preferable when expected benefit does not justify cost, risk and maintenance burden.

## 4. Cross-cutting operating constraints

- **Minimum Necessary Complexity:** choose the simplest reliable method that satisfies the requirement. Add complexity only for a demonstrated need or measurable benefit.
- **Goal integrity:** do not silently change the user's goal, accepted product direction or active milestone.
- **Interruption discipline:** resolve routine reversible in-scope problems autonomously where capability and permission are verified; batch non-urgent decisions; interrupt promptly for urgent safety/security/data-loss risks or required protected actions.
- **Independent progress:** continue safe, independent work while an approval is pending.
- **Proportional verification:** scale checks to impact and risk, but never below WL Dev, WLEAS, task or milestone requirements. Reuse evidence only while it remains applicable; invalidate stale evidence when inputs/dependencies change.
- **Honest state:** distinguish planned, implemented, tested, verified and accepted; never claim unrun checks or unavailable capabilities.
- **Recovery:** preserve exact repository, branch, commit, milestone, progress, evidence, blockers, approvals and next authorised action. Resume from the last verified checkpoint.
- **No fictitious background work:** do not claim work continues after the active session ends unless a real, verified background capability exists.
- **Efficiency measurement:** use observed accepted outcomes, cycle time, blocked time, rework, defect/reopen rate, verification/build duration and recovery friction. Do not invent baselines or gains.
- **Approval integrity:** no workflow may override owner-reserved approvals or infer consent.

## 5. Authority boundaries

| Authority | Owns |
|---|---|
| WL Dev | Engineering/development rules and quality expectations |
| WLDM | Tasks, dependencies, milestone orchestration, status and checkpoints |
| WLEAS | Engineering assurance, risk and control requirements |
| WLCC | Operator interaction, three primary controls and decision workflow |

WLCC coordinates the other authorities; it does not absorb or override them. The canonical execution-state model remains the source for task and dependency semantics.

## 6. WL-0.2 scope and non-goals

**In scope now:** specify the three-control interaction model, shared operating core, workflow contracts, interruption/approval handling, risk-prevention workflow, efficiency constraints and recovery behaviour; cross-link the design into WL-0 records.

**Not claimed or implied:** persistent in-app menu implementation, background agents, autonomous execution infrastructure, new database/task engine, workflow dispatch, device integration or any unverified connector permission. Those require separate capability evidence, design and acceptance work.

## 7. WL-0.2 acceptance evidence

1. Exactly three primary controls and their labels/meanings are consistent across WLCC records.
2. Each control has a defined workflow and shares one canonical task/dependency/approval/evidence state.
3. Authority boundaries with WL Dev, WLDM and WLEAS are explicit and non-conflicting.
4. Approval gates, interruption rules, independent progress and recovery behaviour are testable.
5. Minimum Necessary Complexity and proportional verification prevent overengineering and unsafe shortcuts.
6. WLCC design is linked from the WL-0 tracker and the relevant governance records.
7. Actual-session validation demonstrates the conversational workflow without claiming a persistent app UI or background execution.
8. Any future in-product interface has its own implementation, accessibility, integration and device acceptance evidence.

**Current status:** design specification recorded; actual-session validation and future UI implementation evidence remain pending. No implementation, test, build, device check, background execution or WL-0 acceptance is claimed by this design record.
