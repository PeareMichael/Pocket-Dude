# World Lab: AI Sim — Development Efficiency Standard

**Goal:** Maximise verified milestone progress per unit of effort without trading away correctness, maintainability, security or owner control.

## 1. Optimise outcomes, not activity
Measure completed and accepted capability, not lines of code, commit count or hours of apparent activity. Prioritise removing uncertainty, unblocking dependencies and delivering milestone acceptance criteria.

## 2. Intelligent prioritisation
Rank ready work by:
1. Safety, security, data-loss and correctness risk.
2. Critical dependencies that unblock multiple tasks.
3. Active-milestone acceptance requirements.
4. High-impact technical uncertainty that can be tested cheaply.
5. User-visible value relative to effort and integration risk.
6. Necessary documentation, maintenance and test infrastructure.
Reassess when new evidence changes priority.

## 3. Early risk-reducing vertical slice
Validate the riskiest end-to-end path early. For World Lab, establish a small genuine 3D mobile feasibility slice during Stage 0: toolchain/build viability, basic 3D rendering on representative hardware, input/camera feasibility and a clear simulation/presentation boundary. It is a prototype and evidence input, not a claim that the first world is complete.

## 4. Controlled parallelism
Parallelise independent tasks only after interfaces and ownership are clear. Avoid concurrent edits to the same files. Keep work-in-progress limited, integrate frequently and run combined tests. Compare coordination and merge cost against expected time saved. Never parallelise across an unresolved architectural dependency merely to appear faster.

## 5. Reduce feedback and build time
Where supported and safe:
- Use incremental builds and targeted test selection during development.
- Cache dependencies and generated outputs with clear invalidation rules.
- Reuse test fixtures, scripts and repeatable environments.
- Run fast checks early, broader suites at integration and milestone gates.
- Automate formatting, linting, static checks and reproducible packaging.
- Avoid repeated full rebuilds when affected-scope checks are sufficient.
Do not skip required full verification before acceptance.

## 6. Defect and blocker flow
Detect failures early, preserve logs and reproduce them. Fix root causes rather than masking symptoms. Do not repeat an identical failed attempt without new evidence. While blocked, select a safe independent task in the active milestone and record the retry condition.

## 7. Avoid rework and overengineering
Build only what the active milestone requires, but protect future extension through appropriate interfaces, data versioning and modular boundaries. Prefer proven dependencies, small changes and explicit contracts. Put future ideas in the backlog pending approval rather than implementing them speculatively.

## 8. Measure throughput and friction
Track, where data is available:
- Task cycle time and milestone throughput.
- Time blocked and reasons.
- Defect escape/reopen rate and rework.
- Test and build duration.
- Integration/merge friction.
- Acceptance criteria completed with evidence.
Use measurements to improve the process; do not set arbitrary targets before a baseline exists.

## 9. No artificial stopping points
After a routine check, test, commit or subtask, inspect the result and continue to the next authorised dependency-ready task. Do not hand back control after every minor checkpoint. Stop only for a genuine owner decision, protected action, material risk, unresolved blocker with no safe work, exhausted authorised work or end of active session.

## 10. Efficiency must not weaken quality
Never disable tests, lower security, ignore failures, skip data migrations, bypass stage gates or misrepresent evidence to improve apparent speed. A fast, verified, maintainable result is the objective.
