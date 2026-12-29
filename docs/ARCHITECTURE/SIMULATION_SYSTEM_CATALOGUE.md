# World Lab: AI Sim — Simulation System Catalogue

**Status:** Initial logical decomposition for WL-0.6; subject to evidence-led refinement.  
**Rule:** These are responsibility boundaries, not a requirement to create one code module per heading.

## System catalogue

| System | Responsibility and authoritative ownership | Inputs / outputs | Key dependencies |
|---|---|---|---|
| Simulation Kernel / World Core | Simulation lifecycle, clock/ticks, event ordering, authoritative state transitions and world identity | Commands/configuration in; state snapshots/events out | Domain model, time model |
| World Model / Spatial System | Coordinates, transforms, entity identity, spatial queries and world topology | Entity/world data in; spatial queries/results out | World Core, entity model |
| Environment | Terrain, climate and environmental fields/rules | World configuration and time; environment state/queries | World Model, time |
| Entity / Object / Building | Typed entities, properties, lifecycle, capabilities and interaction contracts | Validated definitions/actions; entity state/events | World Model, persistence |
| Physics / Interaction Resolution | Defined movement, collision, constraints and validated interaction outcomes | Proposed actions and world state; resolved outcomes | Spatial System, entity model |
| Agent Runtime | Agent lifecycle, observations, internal state boundaries, action requests and results | World observations; validated action requests/results | World Core, perception, action resolver |
| AI / Decision | Goals, motivations, policies, decision selection and pluggable strategy interface | Agent state/observations; proposed actions | Agent Runtime, Memory |
| Memory | Agent experience and memory storage/retrieval boundaries | Events/observations; bounded memory records | Agent Runtime, persistence |
| Social System | Agent relationships, communication and group interaction rules | Agent actions/events; social state | Agent Runtime, AI, Memory |
| Ecosystem / Resources | Resource creation, consumption, transfer and ecological rules | Environment and agent actions; resource state | Environment, entity, time |
| Time / Events | Simulation time, scheduled events and event provenance | Tick/configuration; ordered events | Simulation Kernel |
| Persistence / Data | Versioned serialization, save/load, migrations, integrity and recovery | Authoritative snapshots; validated restored state | All state-owning domains through contracts |
| Rendering / Presentation | Visual representation of world snapshots; no authority over simulation truth | Read-only snapshots/assets; rendered frames | Presentation adapters, world snapshots |
| Camera | View transform, pan/zoom/rotation/focus/follow modes | User input and presentation bounds; view state | Rendering, input; never simulation authority |
| Input / Interaction UI | Translate user intent into validated commands; show results and status | Touch/UI intent; command requests and feedback | Application shell, command APIs |
| Application Shell | Lifecycle, navigation, loading/error states and user-facing entry flow | User/application lifecycle; UI states | Persistence, rendering, UI |
| World Creator | Authoring and validation of world definitions/configuration | User-authored configuration; validated world package | World schema, content validation |
| Diagnostics / Observability | Logs, metrics, profiling, event inspection and error reporting | Events/metrics; diagnostic views | All systems through instrumentation |

## Boundary rules

1. Simulation state and rules remain authoritative outside the renderer.
2. Rendering consumes read-only snapshots and cannot directly mutate simulation state.
3. Camera state is presentation state; it never changes world coordinates or agent logic.
4. Agent policies propose actions; a validation/resolution boundary applies permitted changes.
5. Persisted data is versioned and validated before entering live state.
6. User-created/imported content is untrusted until validated and resource-limited.
7. Optional AI providers are adapters; local simulation and core rules must not require cloud availability.
8. Interfaces must be testable without a running renderer wherever practical.

## WL-0.6 exit evidence

For each retained system, record owner, responsibility, state/data ownership, public interfaces, dependencies, error/failure behaviour and independent test boundary. Merge or split categories only with a documented reason.
