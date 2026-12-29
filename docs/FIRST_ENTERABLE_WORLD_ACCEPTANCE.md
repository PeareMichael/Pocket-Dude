# World Lab: AI Sim — First Playable World Acceptance Criteria

**Target:** First Steps — the earliest genuine playable generation, delivered through the minimum compatible Stage 1 and Stage 3 increments.  
**Follow-on:** Living World — the second generation, adding autonomous agents.  
**Status:** Acceptance baseline to refine during WL-0; not evidence of implementation.

## Entry conditions

Normal production implementation begins only after the WL-0 readiness gate passes. First Steps depends on the minimum authoritative world/simulation and persistence foundations plus the minimum 3D presentation, mobile navigation and interaction slice. It does not depend on Stage 2 autonomous-agent completion. A static 3D scene, mock world state or renderer-only prototype does not satisfy this milestone.

## First Steps functional acceptance

| Acceptance criterion | Required evidence |
|---|---|
| App launches and provides a clear route into a valid new or saved world. | Physical-device launch and entry evidence |
| User can enter and navigate a genuine top-down 3D world using touch-friendly controls. | Device recording/screenshots and interaction test |
| Real 3D terrain and a small set of world entities are represented from authoritative simulation state. | Build and visual inspection tied to world-state evidence |
| User can inspect basic world entities. | Functional test |
| At least one meaningful interaction is validated by simulation rules and changes authoritative state. | Interaction test and before/after state evidence |
| Pause, resume, single-step and speed controls behave as specified. | Automated lifecycle tests and device check |
| Simulation state remains correct when rendering frame rate changes. | Frame-rate independence test |
| World can be saved and reloaded without losing essential supported state. | Persistence round-trip and recovery tests |
| Loading, errors and device/workload limitations are communicated clearly. | UX checks and failure-path tests |
| Build installs and runs on the selected physical Android target with measured stability and performance. | Device/build record, logs and measurements |

Autonomous agents, advanced intelligence, world editing, large populations and research tools are explicitly not required for First Steps.

## Living World follow-on acceptance

Living World inherits every accepted First Steps capability and adds a small population of autonomous agents operating in the same authoritative simulation world. Agents must demonstrate basic perception, decision-making and actions; their behaviour must be observable and inspectable. Include simple agent/environment interactions. Agent and world state must persist correctly, and the integrated experience must pass performance and regression checks.

## Quality and regression acceptance

- Required unit, component, integration and system tests for the included capabilities pass.
- Critical user journeys pass on representative target Android devices.
- Performance, memory, CPU/GPU, thermal and battery results are measured against documented baselines; no arbitrary threshold is invented before measurement.
- Supported device tiers and exclusions are explicit and evidence-based.
- Save/load, malformed data and interrupted lifecycle behaviour are tested.
- Accessibility and touch usability checks are recorded.
- Known defects, limitations and unresolved risks are visible in the progress tracker.

## Evidence pack

Retain the tested commit, build identifier, build configuration, device model/OS/API, test steps, expected and actual results, logs, screenshots/recordings, performance measurements, defects and retest results. Mark tests Not Run when no evidence exists.

## Acceptance authority

Engineering verification may recommend acceptance when all criteria and evidence are satisfied. Final milestone acceptance follows the owner review and approval process defined in the roadmap and Decision and Approval Policy. Public release, distribution or deployment remains a separate protected action.

## Generation continuity and compatibility

Every later generation must build on the accepted First Steps baseline rather than replace it with a disconnected demo. Retain a generation change record covering:
- User-visible improvements and newly available capabilities.
- Previous-generation behaviours and data formats that must remain compatible.
- Intentional behaviour or format changes, with migration and recovery checks.
- Tests proving the world remains enterable, navigable, interactive and persistent.
- Regression results for established simulation, camera, input, interaction and save/load behaviour; include agent behaviour from Living World onward.
- Device/performance results and known limitations.

A later generation is not accepted merely because its new feature works in isolation. The integrated playable world must pass inherited baseline checks, with justified changes explicitly documented and tested.

## Refinement rule

WL-0 may clarify measurable details and first-world interactions. It must not remove genuine 3D, real simulation, persistence or physical-device validation requirements without explicit owner approval. Autonomous-agent requirements belong to Living World, not First Steps.
