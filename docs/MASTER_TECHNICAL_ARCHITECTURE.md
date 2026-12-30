# World Lab: AI Sim — Master Technical Architecture Baseline

**Status:** Logical architecture baseline with Godot 4.8 approved as the initial production engine.  
**Purpose:** Define engine-independent system boundaries and the practical boundary around the initial engine implementation.

## 1. Architecture principles

1. The simulation/domain model is authoritative; rendering is a consumer of its state.
2. Simulation correctness and progression must not depend on render frame rate.
3. Keep domain logic testable without graphics, UI or device input.
4. Use explicit interfaces between subsystems and versioned persisted data.
5. Prefer the smallest architecture that supports approved milestones.
6. Measure before setting performance budgets or introducing complex optimisation.
7. Keep local simulation possible without mandatory cloud services.
8. Treat imported/generated content as untrusted input.
9. Keep reusable foundations engine-independent wherever technically practical; do not overengineer Generation One to achieve theoretical portability.

## 2. Logical subsystem boundaries

### Simulation and domain core
Owns authoritative world/property state, simulation lifecycle where required, domain rules, validated state transitions and stable identifiers. It must not depend on Godot scene nodes, renderer objects, camera state or UI widgets.

### World and spatial model
Owns world identity, coordinate system, spatial data, entity identity, transforms, spatial queries and spatial interaction rules. It must not depend on scene objects or camera state.

### Entity and object model
Owns typed world entities, properties, lifecycle and interaction contracts. Visual assets are references/presentation data, not the source of simulation truth.

### Future agent runtime
Owns future agent lifecycle, observations, internal state/memory boundaries, decision interface, permitted actions and action outcomes. It is not part of Generation One; do not implement AI people or agents in the first generation.

### Persistence and data services
Owns versioned serialization, validation, save/load, migrations, snapshots and recovery. Persistence must not serialize transient renderer objects as authoritative state.

### Presentation/rendering adapter
Maps domain/world state to Godot 4.8 scene presentation. It may interpolate visuals but must not change simulation outcomes. Keep Godot-specific scenes, materials, shaders and rendering logic behind this practical boundary.

### Camera, input and navigation
Translates user input into first-person navigation and, only where approved, validated domain commands. Generation One uses first-person walking and looking with no visible player body, avatar or hands. Camera transforms and input state are not authoritative world state.

### Application shell and UI
Owns launch flow, property entry/loading, status, settings and user-facing diagnostics.

### Diagnostics and profiling
Captures structured errors, timings, frame timings, resource usage and test evidence without leaking secrets or unnecessary personal data.

### Installer and update integration
Owns update discovery, signed metadata verification, APK integrity checks, download/recovery state and Android user-confirmed installer hand-off. Keep the manifest contract and release metadata engine-independent. Implement engine/platform-specific integration against the approved Godot/Android delivery path; develop this alongside the application.

## 3. Dependency direction

Preferred dependency flow:

- Domain types and simulation contracts sit at the centre.
- World/spatial systems depend on domain contracts.
- Persistence reads/writes versioned domain data through explicit interfaces.
- Godot rendering, camera, input and UI depend on domain-facing interfaces, not the reverse.
- Platform/engine adapters implement infrastructure interfaces at the edges.
- Installer/update protocols and signed manifest validation remain independent from scene/rendering code.

Avoid circular dependencies and avoid allowing engine-specific scene nodes, UI widgets or frame callbacks into the authoritative domain model.

## 4. Simulation and rendering lifecycle

Define only the lifecycle and clock semantics required by the approved current generation. Generation One is a small static property experience; do not add a complex simulation clock, pause/step/speed controls or agent scheduling without an approved need. Rendering may run at a variable frame rate and must not corrupt authoritative state.

If fixed-step simulation, interpolation or asynchronous processing becomes necessary in a later generation, document ordering, determinism limits and thread ownership. Do not claim determinism unless tests establish it.

## 5. Data and compatibility

- Assign stable identifiers to worlds and persistent entities.
- Include schema/version metadata in persisted packages.
- Validate required fields, ranges, references and resource limits before loading.
- Define migration behaviour before incompatible schema changes ship.
- Preserve unknown optional fields where safe and useful.
- Make import/export formats documented and portable.
- Keep future agent memory, experiment records and user-authored world data distinguishable.
- Define corruption handling and recovery; never silently discard user data.
- Keep save data separate from APK installation/update operations.

## 6. Approved production engine

Godot 4.8 is approved as the initial production engine. Use the approved Android export/rendering path, then establish real compatibility through physical-device testing. Engine approval does not prove runtime performance, graphics-driver compatibility or release readiness.

The project must preserve reusable foundations and make the engine replaceable wherever technically practical:

- Keep core simulation/domain rules, world data/object definitions, save schemas/migrations, future AI logic, asset source/metadata, installer/update contracts and stable interfaces engine-independent where reasonable.
- Place Godot-specific rendering, physics, scenes, input integration and plugins behind practical adapters/boundaries.
- Do not build generic abstraction layers without a current need.
- A future engine migration may require adapting/rebuilding scenes, rendering, physics, shaders, plugins, editor tooling and integrations, converting assets and rerunning compatibility tests.
- Revisit the engine only if evidence shows Godot no longer meets requirements.

See [Production Engine and Engine Portability Decision](DELIVERY/PRODUCTION_ENGINE_AND_ENGINE_PORTABILITY_DECISION.md).

## 7. Security and reliability boundaries

Treat world packages, assets, scripts, generated configurations and extensions as untrusted. Validate sizes, paths, schemas and references; do not execute imported content by default. Keep secrets out of source and logs. Define backup, recovery and safe migration procedures before valuable user data is at risk. Android installation must retain the normal user-confirmed package-installer flow.

## 8. Generation One mapping

Generation One is a first-person 3D property containing one basic house, a bed and sofa inside, and a basic garden outside. No visible body/avatar/hands and no AI people/agents. Use Godot 4.8 for presentation and platform delivery while keeping portable property data and domain logic separate where practical. Exact house layout, interaction details and any simulation clock remain open unless confirmed in the Master Product Specification.

The installer/update system is developed alongside the application. First install, genuine in-place update, supported save-data preservation/migration and interrupted-update recovery require separate evidence.

## 9. Architecture status

This is a logical baseline and engine-boundary decision, not a completed implementation design. Exact APIs, libraries, threading model, physics, renderer settings, Android package identity and signing configuration remain subject to implementation evidence and their own approval gates.
