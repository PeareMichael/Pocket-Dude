# World Lab: AI Sim — End-State Feature Catalogue and Traceability

**Status:** Initial WL-0.8 catalogue; refine acceptance criteria with Master Product Specification and roadmap.

| Feature area | Intended end-state | Minimum foundation now | Progressive stages | Verification focus |
|---|---|---|---|---|
| 3D World | Rich editable, persistent spatial world | Genuine 3D world model, coordinates and terrain/object representation | Stages 1–4+ | Spatial correctness, rendering consistency, save/load |
| Autonomous agents | Multiple agents with perception, goals, decisions, actions and memory | Agent lifecycle, observation/action contracts, bounded baseline policy | Stages 2, 5+ | Controlled scenarios, action validity, resource use |
| Simulation time | Controllable, inspectable progression | Fixed-step/tick semantics, pause/step/speed model | Stages 1–3 | Frame-rate independence, ordering and repeatability |
| Camera/view | Expandable observation modes | Top-down pan/zoom/rotation and clean presentation boundary | Stage 3 then later viewpoints progressively | Touch controls, view transforms, no simulation side effects |
| Interaction | User can inspect and affect world through validated actions | Command API and feedback model | Stage 3–4 | Action validation and observable outcomes |
| World creation | User-authored worlds and configurable rules | Versioned world definition schema | Stage 4 | Validation, import/export and migration |
| Memory/social | Persistent agent experience and relationships | Explicit bounded state/memory interfaces | Stages 2, 5+ | Recall boundaries, consistency, storage growth |
| Ecosystem/resources | Interacting environmental/resource processes | Resource/entity model and time/events | Stages 2, 5+ | Conservation/rule invariants where defined, load tests |
| Persistence | Durable worlds and supported agent state | Versioned schema, atomic save strategy and migration plan | Stage 1 onward | Round trips, corruption, interruption, restore |
| Experimentation | Configurable repeatable trials and comparisons | Configuration/seed/version provenance | Stage 6 | Reproducibility and metadata integrity |
| Scientific analysis | Traceable measures and responsible reporting | Event provenance and data-quality boundaries | Stage 7 | Known fixtures, units, uncertainty and lineage |
| Scale/extensions | Large measured worlds and safe third-party extensions | Modular interfaces, metrics and resource boundaries | Stages 8–9 | Load, isolation, compatibility and failure recovery |

## Traceability rule

Each implementation task must link a feature row to: system owner; interface/dependencies; roadmap stage; current slice; deferred end-state items; acceptance criteria; tests; evidence; risks; and next expansion.

## Scope control

This catalogue describes intended future capability, not a promise to implement all capabilities in the first release. Do not turn a future-state item into a current milestone deliverable without explicit roadmap change approval.

## WL-0.8 exit evidence

All material end-state features must be mapped to system boundaries, staged delivery, dependencies and observable acceptance criteria. Unresolved product questions must be recorded for owner decision rather than silently assumed.
