# World Lab: AI Sim — Architecture Dependency Map

**Status:** Initial logical dependency model for WL-0.7; validate and refine during technology and interface evaluation.

## Dependency direction

```text
Application Shell
  ├── Input / Interaction UI
  ├── Rendering / Camera
  ├── Persistence adapters
  └── Diagnostics

Rendering / Camera  <── read-only snapshots ──  Simulation Kernel / World Core
                                                     │
                  ┌──────────────────────────────────┼──────────────────────┐
                  ▼                                  ▼                      ▼
            World / Spatial                    Time / Events          Entity Model
                  │                                  │                      │
                  └──────────────┬───────────────────┴──────────────┬───────┘
                                 ▼                                  ▼
                           Environment                     Agent Runtime
                                 │                                  │
                                 ▼                                  ▼
                         Ecosystem / Resources        Perception / Memory / AI
                                                                    │
                                                                    ▼
                                                          Validated Action API
                                                                    │
                                                                    ▼
                                                      Interaction / Physics Resolver

Persistence serializes validated state through versioned contracts owned by each domain.
World Creator produces validated world definitions consumed by World Core.
Diagnostics observes systems through explicit instrumentation, not hidden state mutation.
```

## Dependency rules

- Domain/simulation systems must not depend on rendering, camera, UI or device input.
- Rendering and camera depend on published world snapshots and presentation interfaces only.
- Agent decision code depends on observations and action contracts, not arbitrary mutable world internals.
- The action resolver owns validation and application of state-changing actions.
- Persistence depends on stable versioned serialization contracts; no subsystem may bypass migration/validation.
- World Creator produces validated configuration, not direct mutation of live internal state.
- Diagnostics is observational and must not change simulation outcomes.
- Optional AI/model/provider adapters sit behind the AI decision interface.

## Interface contract checklist

For each edge, specify: data schema/version; ownership and mutability; synchronous/asynchronous semantics; ordering; error states; resource limits; lifecycle; test fixtures; compatibility/migration policy.

## WL-0.7 exit evidence

Produce a reviewed diagram and interface register with no unresolved critical circular dependency, ambiguous state ownership or renderer-to-domain dependency. Record assumptions and decisions in the technical decision log.
