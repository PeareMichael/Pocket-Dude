# World Lab: AI Sim — Master Technical Architecture Baseline

**Status:** Stage 0 logical architecture baseline; no engine or framework selected.  
**Purpose:** Establish boundaries and decision criteria before choosing implementation technology.

## 1. Architecture principles

1. The simulation is authoritative; rendering is a consumer of simulation state.
2. Simulation correctness and progression must not depend on render frame rate.
3. Keep domain logic testable without graphics, UI or device input.
4. Use explicit interfaces between subsystems and versioned persisted data.
5. Prefer the smallest architecture that supports approved milestones.
6. Measure before setting performance budgets or introducing complex optimisation.
7. Keep local simulation possible without mandatory cloud services.
8. Treat imported/generated content as untrusted input.

## 2. Logical subsystem boundaries

### Simulation kernel
Owns simulation lifecycle, clock/tick semantics, scheduling, event ordering and authoritative state transitions. Exposes controlled commands and read-only snapshots/events to adapters.

### World and spatial model
Owns world identity, coordinate system, terrain/environment data, entity identity, transforms, spatial queries and spatial interaction rules. It must not depend on scene objects or camera state.

### Entity and object model
Owns typed world entities, properties, lifecycle and interaction contracts. Visual assets are references/presentation data, not the source of simulation truth.

### Agent runtime
Owns agent lifecycle, observations, internal state/memory boundaries, decision interface, permitted actions and action outcomes. Agent decisions consume defined observations and submit validated actions; they do not directly mutate arbitrary world state.

### Persistence and data services
Owns versioned serialization, validation, save/load, migrations, snapshots and recovery. Persistence must not serialize transient renderer objects as authoritative state.

### Presentation/rendering adapter
Maps simulation snapshots and events to 3D scene presentation. It may interpolate visuals but must not change simulation outcomes.

### Camera, input and interaction
Translates user gestures and selections into presentation navigation or validated simulation commands. Camera transforms and touch state are not authoritative world state.

### Application shell and UI
Owns launch flow, world selection/loading, status, accessibility, settings and user-facing diagnostics.

### Diagnostics and profiling
Captures structured errors, simulation timings, frame timings, resource usage and test evidence without leaking secrets or unnecessary personal data.

## 3. Dependency direction

Preferred dependency flow:

- Domain types and simulation contracts sit at the centre.
- World/spatial and agent systems depend on domain contracts.
- Persistence reads/writes versioned domain data through explicit interfaces.
- Rendering, input and UI depend on domain-facing interfaces, not the reverse.
- Platform/engine adapters implement infrastructure interfaces at the edges.

Avoid circular dependencies and avoid allowing engine-specific scene nodes, UI widgets or frame callbacks into the authoritative simulation model.

## 4. Simulation and rendering lifecycle

Define a simulation clock and explicit update policy during Stage 0. Rendering may run at a variable frame rate; simulation advances according to its own controlled time-step/scheduling policy. The design must specify pause, resume, single-step, speed changes, backgrounding and save consistency.

If fixed-step simulation, interpolation or asynchronous processing is selected, document ordering, determinism limits and thread ownership. Do not claim determinism unless tests establish it.

## 5. Data and compatibility

- Assign stable identifiers to worlds and persistent entities.
- Include schema/version metadata in persisted packages.
- Validate required fields, ranges, references and resource limits before loading.
- Define migration behaviour before incompatible schema changes ship.
- Preserve unknown optional fields where safe and useful.
- Make import/export formats documented and portable.
- Keep agent memory, experiment records and user-authored world data distinguishable.
- Define corruption handling and recovery; never silently discard user data.

## 6. Engine selection gate

No engine is selected by this document. Stage 0 must compare candidate engines against:
- Android support, OS/API and graphics backend compatibility.
- Genuine 3D terrain/object rendering and mobile input.
- Performance and memory on representative devices, including the Xperia L3 feasibility check.
- Build/export reproducibility and development workflow.
- Licensing, maintenance, community/tooling and long-term viability.
- Testability of headless/domain simulation and automated builds.
- Data portability and ability to keep simulation logic engine-independent.
- Accessibility, diagnostics, profiling and asset pipeline.

Use a bounded prototype to answer material uncertainties. Record candidate evidence, trade-offs and final selection in the Technical Decision Log. Escalate material cost, licensing, platform reach or lock-in choices where required by the approval policy.

## 7. Security and reliability boundaries

Treat world packages, assets, scripts, generated configurations and extensions as untrusted. Validate sizes, paths, schemas and references; do not execute imported content by default. Keep secrets out of source and logs. Define backup, recovery and safe migration procedures before valuable user data is at risk.

## 8. Stage mapping

- **Stage 0:** validate boundaries, engine, platform, data strategy and feasibility.
- **Stage 1:** implement world/simulation lifecycle, spatial foundation and persistence.
- **Stage 2:** implement agent runtime, perception/action contracts and event records.
- **Stage 3:** implement renderer, camera, touch interaction and application shell integration.

## 9. Architecture decision status

This is a logical baseline, not a detailed component design or engine-specific implementation plan. Exact APIs, libraries, threading model, physics, renderer and data encoding remain open until Stage 0 evidence supports them.


## 2026-12-30 implementation-direction amendment

**Initial engine:** Godot 4.8 is accepted by the project owner as the initial engine direction. This replaces older statements that engine selection remained entirely open. The decision does not prove a renderer or device configuration is compatible; measure the actual Android target and record limitations.

**Engine boundary:** Godot scene nodes, rendering, camera, UI and input remain adapters. Authoritative world/simulation state, persistence contracts and future AI/domain logic must not depend on Godot-specific presentation objects. Preserve the option to replace the engine without rewriting core simulation logic.

**Generation One presentation contract:** one chair only; first-person viewpoint; no visible player body; Android touch movement; sitting interaction. Older top-down and house/garden diagrams or descriptions are historical context, not the current Generation One interface contract.
