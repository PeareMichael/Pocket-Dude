# World Lab: AI Sim — Testing and Quality Standard

## 1. Testing principle
Testing is continuous and risk-based. Test each component as soon as it becomes testable; do not defer all testing until the end of a stage. Simulation correctness must be testable independently of rendering and frame rate.

## 2. Test layers
- **Static checks:** formatting, linting, type checks, dependency/license checks and configuration validation where supported.
- **Unit tests:** pure logic, state transitions, spatial calculations, deterministic rules and serialization.
- **Component tests:** world, agent, persistence, input, rendering adapters and other isolated subsystems.
- **Integration tests:** interfaces and data flow between subsystems.
- **System tests:** end-to-end user journeys and complete simulation scenarios.
- **Acceptance tests:** explicit milestone criteria from the Master Roadmap.
- **Regression tests:** previously working behaviours affected by a change.
- **Device tests:** real target hardware for touch, rendering, performance, memory, thermals, battery, lifecycle and packaging.
- **Security/data tests:** malformed imports, untrusted generated content, permission boundaries, save corruption and recovery.

## 3. Per-change test cycle
1. Define expected behaviour and acceptance checks before implementation.
2. Run relevant fast checks before or during the change where useful.
3. Implement the smallest coherent change.
4. Run unit/component tests.
5. Run affected integration and regression tests.
6. Run build/package checks when applicable.
7. Run device/manual checks for hardware- or UX-dependent behaviour.
8. Record command/tool, environment, result, date, evidence and known limitations.
9. Fix failures and rerun affected checks; do not weaken or delete tests merely to obtain a pass.

## 4. 3D/mobile-specific quality
Validate the selected engine and rendering pipeline on representative mobile hardware early. Measure frame time, memory, CPU/GPU load, storage, thermal behaviour and battery impact under documented scenarios. Test camera zoom/rotation, touch targets, orientation/lifecycle, low-memory behaviour and asset loading. Establish budgets from measurements and user experience needs; do not invent passing thresholds before a baseline exists.

## 5. Simulation integrity
Test that simulation time and state progression do not accidentally depend on render frame rate. Test pause, resume, stepping, speed changes, save/load and repeatability claims. Distinguish deterministic guarantees from best-effort reproducibility and document nondeterministic systems.

## 6. Test evidence
For each result record: test ID, software commit, build/configuration, device/environment, steps or command, expected result, actual result, pass/fail, logs/screenshots/artifacts and limitations. A test that was not run is Not Run, not Passed. A build that was not produced is Not Built.

## 7. Release and stage gates
Run the complete relevant regression and acceptance suite before stage acceptance. Security, data integrity, compatibility and performance risks must be assessed and documented. Public release/deployment remains a separate owner-approval action.
