# World Lab: AI Sim — First Enterable World Acceptance Criteria

**Target:** First Living World — the first playable generation, delivered through the Stage 3 interactive simulator milestone.  
**Status:** Acceptance baseline to refine during Stage 0; not evidence of implementation.

## 1. Entry conditions

Stage 3 acceptance depends on verified Stage 1 simulation foundations and Stage 2 autonomous-agent foundations. A static 3D scene, mock agents or renderer-only prototype does not satisfy the first enterable-world milestone.

## 2. Functional acceptance

| ID | Acceptance criterion | Required evidence |
|---|---|---|
| FEW-01 | App launches and provides a clear route into a valid saved or new world. | Device test and launch evidence |
| FEW-02 | User can enter and navigate a genuine 3D world using touch-friendly top-down controls. | Device recording/screenshots and interaction test |
| FEW-03 | Terrain, buildings/structures, objects and agents are represented as 3D world elements. | Build and visual inspection |
| FEW-04 | Multiple autonomous agents operate in the same authoritative simulation world. | Controlled scenario and event/state evidence |
| FEW-05 | User can inspect relevant world entities and agent state. | Functional test |
| FEW-06 | Agreed basic interactions are validated by simulation rules and produce observable outcomes. | Interaction tests |
| FEW-07 | Pause, resume, single-step and speed controls behave as specified. | Automated lifecycle tests and device check |
| FEW-08 | Simulation state remains correct when rendering frame rate changes. | Frame-rate independence test |
| FEW-09 | World can be saved and reloaded without losing essential supported state. | Persistence round-trip and recovery tests |
| FEW-10 | Errors, loading state and device/workload limitations are communicated clearly. | UX checks and failure-path tests |

## 3. Quality and regression acceptance

- All required unit, component, integration and system tests for Stages 1–3 pass.
- Critical user journeys pass on representative target Android devices.
- Performance, memory, CPU/GPU, thermal and battery results are measured and compared with documented baselines; no arbitrary threshold is invented before measurement.
- Supported device tiers and any exclusions are explicit and evidence-based.
- Save/load, malformed data and interrupted lifecycle behaviour are tested.
- Accessibility and touch usability checks are recorded.
- Known defects, limitations and unresolved risks are visible in the progress tracker.

## 4. Evidence pack

Retain the tested commit, build identifier, build configuration, device model/OS/API, test steps, expected and actual results, logs, screenshots/recordings, performance measurements, defects and retest results. Mark tests Not Run when no evidence exists.

## 5. Acceptance authority

Engineering verification may recommend acceptance when all criteria and evidence are satisfied. Final milestone acceptance follows the owner review and approval process defined in the roadmap and Decision and Approval Policy. Public release, distribution or deployment remains a separate protected action.

## 6. First-generation baseline and future-generation compatibility

This acceptance record defines the minimum baseline for the First Living World. Later playable generations must build on this baseline rather than replace it with disconnected demos.

For every later generation, retain a generation change record covering:
- The user-visible improvements and newly available capabilities.
- The previous-generation behaviours and data formats that must remain compatible.
- Any intentional behaviour or format changes, with migration and recovery checks.
- Tests proving the world remains enterable, navigable, interactive and persistent.
- Regression results for established simulation, agent, camera, input and save/load behaviour.
- Device/performance results and known limitations.

A later generation is not accepted merely because its new feature works in isolation. The integrated playable world must still pass its inherited baseline checks, with any justified changes explicitly documented and tested.

## 7. Refinement rule

Stage 0 may clarify measurable details and first-world interactions. It must not remove the genuine 3D, real simulation, autonomous-agent or persistence requirements without explicit owner approval.
