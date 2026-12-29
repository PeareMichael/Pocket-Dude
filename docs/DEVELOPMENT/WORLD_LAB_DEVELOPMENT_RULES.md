# World Lab: AI Sim — Development Rules

**Status:** Project operating standard proposed for adoption; owner approval of product-level changes remains required.  
**Applies to:** All World Lab: AI Sim planning, implementation, testing and maintenance.  
**Product baseline:** Genuine top-down 3D simulation from the beginning; mobile-first interaction; simulation logic independent of rendering.

## 1. Mission and focus
Deliver a reliable, extensible, enterable 3D simulation world as early as practical, then expand capability through the approved roadmap. The active milestone is the primary source of work. Do not divert effort to later-stage features unless they are necessary to unblock or protect the active milestone.

## 2. Core rules
1. **Milestone-first:** Every task maps to an approved milestone, acceptance criterion, or explicitly authorised maintenance need.
2. **Small verified increments:** Prefer the smallest useful change that can be built, tested and reviewed.
3. **Test as you build:** Test each component when it becomes testable; integrate and regression-test continuously.
4. **Evidence before completion:** A task is not complete merely because code was written. Record test/build/device evidence and known limitations.
5. **Simulation integrity:** Authoritative simulation state and rules must not depend on renderer frame rate, camera, UI or input presentation.
6. **3D from day one:** Build a genuine spatial 3D world, not a 2D simulation disguised with 3D artwork or a later conversion plan.
7. **Mobile-first feasibility:** Validate engine, build/export path, performance, memory, thermals, battery and controls on representative target devices early.
8. **Future-proof, not overbuilt:** Establish clean interfaces and versioned data where justified; do not implement speculative future systems before needed.
9. **Security and data safety:** Validate imported/generated data, protect user data, avoid secret leakage, and preserve recoverability.
10. **Transparent records:** Record material decisions, progress, blockers, tests, approvals and commits in repository records.
11. **No false progress:** Never claim a change, test, build, deployment or save succeeded without observing its result.
12. **No scope drift:** New features and material changes require owner approval and roadmap impact assessment.

## 3. Technical quality principles
- Modular boundaries with explicit ownership and interfaces.
- Reproducible builds and documented toolchain versions where practical.
- Versioned save formats and migration strategy before persistent formats become entrenched.
- Observability through structured logs, diagnostics and useful error messages.
- Performance budgets established from measured device baselines, not guesses.
- Accessibility and usable touch controls included in interaction design.
- Dependencies kept minimal, maintained and license-checked.
- Avoid premature abstraction, unnecessary frameworks and large speculative subsystems.

## 4. Definition of Done
A task is Done only when:
- Its scope and acceptance criteria are clear.
- Implementation is complete and reviewed against project rules.
- Relevant automated tests pass; manual/device checks are recorded when required.
- Build/package checks pass where applicable.
- Regressions and known limitations are documented.
- Evidence, changed files and commit are recorded.
- The project tracker is updated from verified facts.

Milestone acceptance additionally requires all milestone acceptance criteria, integration and regression checks, documentation, risks and owner review where the roadmap requires it.

## 5. Protected boundaries
Routine reversible engineering decisions may be made autonomously under the decision policy. Do not spend money, expose credentials, change external services, publish/deploy/release, perform destructive irreversible operations, or expand product scope without the required explicit approval.

## 6. Session behaviour
At session start, recover repository state and the active milestone. During work, keep the task queue current and continue through dependency-ready authorised tasks. At a natural pause, report verified accomplishments, remaining work, blockers and the exact next task. Do not imply background execution after the active session ends.
