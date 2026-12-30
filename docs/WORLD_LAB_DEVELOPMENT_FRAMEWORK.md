# World Lab: AI Sim — Development Framework and WL-0 Foundation

**Project identity:** World Lab: AI Sim (the only project identity in this repository).  
**Temporary repository slug:** `Pocket-Dude`; rename planned separately.  
**Status:** Accepted development framework baseline; implementation status is tracked separately.  
**Preparation milestone:** WL-0 — Project Foundation & Development Readiness.

## 1. Authority and scope

The Master Product Specification is authoritative for product intent. The Master Roadmap is authoritative for staged delivery. This document defines the development operating framework and WL-0 readiness requirements. Supporting records may elaborate these authorities but must not silently contradict them.

WL-0 expands the existing Stage 0 preparation work without renumbering the ten delivery stages or erasing existing S0.x evidence. WL-0 is a finite, dependency-aware readiness milestone. Work packages may run in parallel when their dependencies permit.

## 2. Four coordinated development systems

### 2.1 WL Dev — World Lab Development Standard

Formal name: **World Lab Development Standard**; short name: **WL Dev**.

Core principle: **End-State-First, Progressive Development — design for the destination; build for the current stage.**

For each material capability:
1. Define the intended end-state and user outcome.
2. Identify foundations, dependencies, interfaces, constraints and risks.
3. Build small, sound foundations that can be extended; avoid disposable prototypes where a modest production-quality foundation is practical.
4. Implement only the minimum compatible capability required by the current stage.
5. Develop interconnected systems together when dependency and interface contracts require it.
6. Expand progressively as surrounding systems become ready.
7. Test components, integration and complete user-visible outcomes as soon as they become testable.
8. Preserve working functionality and user data; replace foundations only when evidence justifies it.
9. Keep end goals, staged path, acceptance criteria and limitations visible.

Additional rules:
- Use modular architecture, explicit responsibilities, stable interfaces and clear data ownership.
- Map dependencies and sequence work correctly to prevent circular dependencies and avoidable rework.
- Design for future expansion without prematurely implementing future features.
- Keep authoritative simulation logic independent from rendering, camera, UI and input.
- Preserve compatibility and migrate persisted data deliberately.
- Measure performance on representative devices; never invent capacity claims.
- Record decisions, rationale, assumptions, limitations, tests and evidence.
- Keep preparation finite: resolve high-impact, hard-to-reverse decisions early; defer reversible detail until evidence makes it relevant.
- Distinguish bounded feasibility experiments from production implementation. A throwaway experiment must not silently become production code.

### 2.2 WLCC — World Lab Command Centre

Formal name: **World Lab Command Centre**; short name: **WLCC**.

WLCC is the smart development menu and central operator interface for development control, status, recommendations, decisions, approvals, blockers and automation preferences.

Required workflows:
- **NEXT STEP:** highest-priority dependency-ready task, reason, acceptance checks and blockers.
- **RECOMMENDATIONS:** evidence-based improvements and roadmap impact.
- **REALIGN ROADMAP:** review scope, sequencing, dependencies and priorities; material product changes remain owner-controlled.
- **SMART CONTINUE:** continue safe, authorised, dependency-ready work in the active session.
- **DECISIONS FOR YOU:** exact owner decisions and approvals, recommendation and alternatives.
- **PROJECT PROGRESS:** verified milestone, task, test, risk and blocker status.
- **ROADMAP:** stage and milestone overview.
- **PAUSE / STOP:** stop the specified work and preserve a recovery checkpoint.

Interaction requirements:
- Use functional selectable controls when the conversation interface supports them; provide a clear text-reply fallback otherwise.
- State the exact action/input needed, why now, recommendation, alternatives, consequences, dependent paused work and independent work.
- Ask only for essential owner input. Do not interrupt for routine reversible decisions or already-authorised work.
- Silence, defaults and generic acknowledgement never constitute approval.
- Automation preferences (AUTO SPEED, FULL AUTO, FOCUS) are separate settings. A toggle changes a preference only; it does not authorise protected work or execute a task.
- Do not claim a persistent in-app menu, unattended background execution or automation exists until separately implemented and tested.

### 2.3 WLEAS — World Lab Engineering Assurance System

WLEAS is permanent and cross-cutting across every roadmap stage. It proactively identifies, assesses, prevents, mitigates, integrates, verifies and monitors risks.

Every material risk records: unique ID; affected system/feature; description; likelihood and impact with rationale; mitigation and fallback; residual risk; roadmap stage/workstream; acceptance criteria; verification method/evidence; status; review trigger.

Coverage includes:
- Architecture drift, coupling, interface contracts, data ownership and dependency failures.
- Mobile fragmentation, graphics API compatibility, CPU/GPU, memory, battery, thermal and sustained-load limits.
- Agent population, AI latency/cost, scheduling, nondeterminism, unsafe actions, memory growth and provider failure.
- Simulation correctness, time/tick semantics, spatial consistency, physics and emergent interactions.
- Persistence, corruption, schema migration, backup, restore and interrupted operations.
- Simulation/rendering separation, camera expansion, UI and input.
- User-created/imported content, validation, resource exhaustion, security, privacy, permissions and future networking.
- Dependencies, licences, supply-chain integrity, maintenance and engine/tool longevity.
- Testing, observability, reproducible builds, accessibility, recovery, scope creep, technical debt, roadmap gaps and continuity.

Apply proportionate practices: architecture fitness checks; dependency/interface contract tests; measured performance baselines and staged load tests; failure-mode and recovery exercises; data integrity/migration tests; end-to-end and regression tests; diagnostics/profiling; roadmap traceability; technical-debt reviews; milestone risk reviews.

WLEAS must prevent avoidable failures without bureaucracy or blocking progress over speculative low risks. Prioritise high-impact and hard-to-reverse risks; defer low-impact reversible detail until evidence exists.

### 2.4 WLDM — World Lab Development Management

WLDM coordinates execution across WL Dev, WLCC, WLEAS, Master Specs, roadmap, architecture, tasks, dependencies, milestones, decisions and evidence.

WLDM maintains:
- Milestones, work packages, tasks, priority and status.
- Dependency graph, readiness and critical path.
- Task workstream/ownership and acceptance criteria.
- Decisions, approvals and change history.
- Risks, blockers, mitigations and technical debt.
- Test/build/device evidence and commit references.
- End-goal-to-feature traceability.
- Session handoff and recovery checkpoints.

WLDM is a coordination layer, not a competing source of truth. Product intent remains in the Master Product Specification; delivery sequencing in the Master Roadmap; development rules in WL Dev; assurance in WLEAS; operator controls in WLCC.

## 3. Feature traceability

Every major capability is traceable through:

**End goal → system/module → dependencies/interfaces → roadmap stage → current implementation slice → acceptance criteria → tests → evidence → next expansion.**

Record end-state capability, current-stage minimum, foundations needed now, deferred stages, dependencies, performance/security/data implications and verification evidence. Designing for a future capability does not authorise implementing it prematurely.

## 4. Decisions, experiments and technical debt

Material architecture decisions use an ADR or the Technical Decision Log. Record context, decision, alternatives, rationale/evidence, consequences, reversibility, approval status and reconsideration triggers.

Use bounded practical experiments to answer material uncertainties before locking expensive choices. Record test conditions and results. Track temporary compromises in a technical-debt register with severity, consequence, reason, workstream/owner, target resolution stage and exit criteria.

## 5. WL-0 — Project Foundation & Development Readiness

Purpose: establish the complete product, engineering and delivery foundations before normal simulation implementation begins. Work packages may run in parallel where dependencies permit.

| ID | Work package | Required deliverable / exit evidence |
|---|---|---|
| WL-0.1 | Finalise WL Dev | Reviewed, consistent standard and adoption record |
| WL-0.2 | Specify and establish WLCC | Menu, controls, states, decision/approval workflows and truthful implementation boundaries |
| WL-0.3 | Establish WLEAS | Assurance workflow, initial risk register, review cadence and verification mapping |
| WL-0.4 | Establish WLDM | Task/dependency/status model, traceability and continuity records |
| WL-0.5 | Complete Master Specs and roadmap | Consistent product scope, accepted decisions, staged outcomes, milestones and links |
| WL-0.6 | Define simulation systems/modules | Responsibilities, ownership, inputs/outputs and boundaries |
| WL-0.7 | Map architecture, dependencies and interfaces | Logical architecture, contracts, data ownership and dependency graph |
| WL-0.8 | Define end-state feature requirements | End-state and staged capabilities, traceability and acceptance criteria |
| WL-0.9 | Evaluate and select technology | Evidence-based engine/tool comparison, bounded prototypes and required owner decision |
| WL-0.10 | Mobile feasibility and performance | Device/OS/graphics matrix, measured baselines, budgets and limitations |
| WL-0.11 | Development/build/test/data infrastructure | Reproducible setup, build/export/test path, versioned data, migration and recovery |
| WL-0.12 | Security, quality, continuity and governance | Security/privacy, licensing/dependency, quality, backup/recovery, ADR and session protocols |
| WL-0.13 | Define first playable implementation milestone | Vertical-slice scope, dependencies, acceptance criteria, test plan and evidence template |
| WL-0.15 | Minimum Complete End-to-End Development System | Shared task/dependency/approval/evidence state; three WLCC workflows; safe pause/resume and recovery; one bounded verified development loop |
| WL-0.14 | Final readiness review | Read-back verified documents, proven tooling path, risk disposition and readiness decision |

Bounded feasibility prototypes are permitted to answer material technical questions. They do not bypass owner approval or automatically count as production simulation implementation.

### WL-0.15 ordering clarification

WL-0.15 is a P0 prerequisite to the WL-0.14 final readiness review. The identifiers remain unchanged for traceability, but execution order is WL-0.15 before WL-0.14. Do not run or pass the final readiness review until WL-0.15 and all other required WL-0 packages have their exit evidence.

### WL-0 exit gate

WL-0 is ready only when:
1. WL Dev is finalised and adopted.
2. WLCC is specified and its operating workflow is usable.
3. WLEAS and the initial risk register are established.
4. WLDM and continuity records are established.
5. Master Specs and roadmap are consistent and read-back verified.
6. Major simulation systems/modules are defined.
7. Architecture, dependencies, interfaces and data ownership are mapped.
8. End-state requirements and feature traceability are established.
9. Technology selection is evidence-based and required owner approval is recorded.
10. Mobile feasibility/performance are assessed with explicit limitations.
11. Build, test, development and data infrastructure are prepared and the relevant path is proven.
12. Security, quality, licensing, continuity, backup/recovery and governance procedures are established.
13. The first playable implementation milestone and acceptance criteria are defined.
14. The Full End-to-End Autonomous Development System is specified, integrated with WL Dev/WLCC/WLEAS/WLDM without merging their authorities, and supported by a dependency-ordered implementation plan plus an evidence-backed bounded end-to-end workflow. This is WL-0.15 and has P0 priority; it must be complete before the final review.
15. Final readiness review (WL-0.14) is passed, critical risks resolved or explicitly dispositioned, and authoritative records committed and read-back verified.

WL-0.15 is deliberately appended to preserve the existing WL-0.13 and WL-0.14 identifiers, but it is a prerequisite to WL-0.14. Only after all WL-0 packages, including WL-0.15, pass the WL-0.14 final review should normal simulation implementation proceed under WL Dev. This gate does not prohibit bounded feasibility experiments needed to complete WL-0.

## 6. Initial system catalogue

These are architectural categories to refine during WL-0, not a frozen implementation decomposition:
- World Core and Simulation Kernel.
- World Environment (terrain, climate and surroundings).
- World Objects, Buildings and Resources.
- Spatial/Physics System; Time and Events.
- Agent System; AI/Decision System; Memory System; Social System.
- Ecosystem and resource systems.
- Persistence and Data.
- Rendering; Camera; Input and Interaction; Application UI.
- World Creator; Diagnostics and Observability.

Define boundaries based on responsibility, ownership, dependency and testability. Avoid separate modules where that adds needless coupling or overhead.

## 7. Authoritative supporting records

- `docs/MASTER_PRODUCT_SPECIFICATION.md` — product intent and scope.
- `docs/MASTER_ROADMAP_DRAFT.md` — staged delivery and milestones.
- `docs/MASTER_TECHNICAL_ARCHITECTURE.md` — logical architecture and interfaces.
- `docs/PROJECT_PROGRESS_AND_RISK_REGISTER.md` — status, risks, evidence and next actions.
- `docs/DEVELOPMENT/WORLD_LAB_DEVELOPMENT_RULES.md` — WL Dev.
- `docs/DEVELOPMENT/SMART_DEVELOPMENT_MENU.md` — WLCC.
- `docs/DEVELOPMENT/TECHNICAL_DECISION_LOG.md` — material decisions.
- `docs/DEVELOPMENT/PROJECT_STATE_AND_RECOVERY.md` — continuity and recovery.
- `docs/FIRST_ENTERABLE_WORLD_ACCEPTANCE.md` — Stage 3 acceptance target.

## 8. Governance and truthful status

Use statuses Proposed, Planned, In progress, Blocked, Implemented, Tested, Verified, Accepted, Deferred and Superseded. Do not conflate implementation with testing, verification or owner acceptance. Record exact branches, commits, commands, environments, results and limitations. Never claim repository persistence without read-back verification.

The repository slug is temporary. A future repository rename must not change product identity or erase useful project history.
