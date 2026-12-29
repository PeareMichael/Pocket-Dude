# World Lab: AI Sim — Milestone Execution System

## 1. Single active milestone
Maintain one primary active milestone at a time. Work may support a dependency or risk-reduction task in another stage only when it directly protects or unblocks the active milestone and is recorded. Do not start the next stage merely because coding on the current stage appears finished; satisfy its gate.

## 2. Task structure
Every task should include:
- Unique ID and title.
- Parent stage/milestone.
- User or engineering outcome.
- Scope and explicit non-goals.
- Dependencies and interface contracts.
- Acceptance criteria that can be observed.
- Test plan and required evidence.
- Risk/priority and status.
- Owner decision or approval dependency, if any.

Keep tasks small enough to implement and verify independently where practical.

## 3. Status lifecycle
Use: Planned → Ready → In Progress → Implemented → Tested → Verified → Accepted. Also allow Blocked, Deferred and Superseded. Do not collapse implementation, testing and acceptance into one status. A failed test returns the task to In Progress or Blocked with defect details.

## 4. Milestone lifecycle
1. Recover and confirm the milestone baseline.
2. Break deliverables into work phases and testable tasks.
3. Confirm dependencies and owner decisions.
4. Implement in priority order.
5. Test components as soon as they are ready.
6. Integrate compatible components frequently.
7. Fix and retest defects.
8. Run milestone acceptance and regression suite.
9. Record evidence, risks, limitations and remaining work.
10. Obtain owner acceptance where required by the roadmap.
11. Update the roadmap and prepare the next milestone.

## 5. Focus rules
- The active milestone's acceptance criteria outrank attractive future features.
- Keep a visible Now / Next / Blocked / Later queue.
- Limit work in progress; finish or explicitly block tasks before starting more.
- Avoid context switching and duplicate implementation.
- A task may be interrupted for a higher-priority safety, data-loss or dependency issue.
- Future ideas go to a backlog, not into active scope without approval.

## 6. Vertical-slice strategy
Prove the riskiest end-to-end path early. For this project, Stage 0 should plan and validate a small genuine 3D mobile vertical slice, subject to engine/device feasibility. It should demonstrate the selected toolchain can render a simple 3D environment on a representative target device and establish how simulation state remains independent of presentation. Do not confuse a feasibility prototype with a completed product milestone.

## 7. Stage gate
A stage is ready for acceptance only when all required deliverables and acceptance criteria are met, relevant tests pass, regressions are assessed, documentation and evidence are available, risks/limitations are recorded, and required owner decisions are resolved. The gate cannot be bypassed by schedule pressure.
