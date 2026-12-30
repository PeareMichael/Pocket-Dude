# World Lab: AI Sim

A mobile-first simulation platform for creating, entering, observing and experimenting with living digital worlds.

**Project identity:** World Lab: AI Sim. The current GitHub repository slug is temporary and will be renamed separately; it is not a product name.

## Current owner-approved product direction

- Genuine 3D simulation from the beginning.
- **Generation One:** one chair only; first-person viewpoint; no visible player body; Android touch movement; the user can sit on the chair.
- **Generation Two:** owner-feedback-led debugging and general improvements, preserving working Generation One behaviour.
- **Initial engine:** Godot 4.8, with simulation/world/save/AI logic kept engine-independent behind adapters.
- WLDS remains separate and independently versioned; WLU-001 is the combined WLS + WLI update.
- End-state-first, progressive development: design for the long-term capability, implement only the minimum compatible current-stage slice.

The older top-down, house, bed, sofa and garden descriptions are historical and superseded for Generation One.

## Authoritative project records

- [Project Master Record](docs/PROJECT_MASTER_RECORD.md) — verified baselines, accepted decisions, WLU-001 release and phone acceptance evidence.
- [Master Product Specification](docs/MASTER_PRODUCT_SPECIFICATION.md)
- [Master Roadmap and Delivery Timeline](docs/MASTER_ROADMAP_DRAFT.md)
- [Master Technical Architecture](docs/MASTER_TECHNICAL_ARCHITECTURE.md)
- [Project Progress and Risk Register](docs/PROJECT_PROGRESS_AND_RISK_REGISTER.md)
- [World Lab Development Framework](docs/WORLD_LAB_DEVELOPMENT_FRAMEWORK.md)
- [First Playable Implementation Slice](docs/FIRST_PLAYABLE_VERTICAL_SLICE.md)
- [Generation One Acceptance Criteria](docs/FIRST_ENTERABLE_WORLD_ACCEPTANCE.md)
- [Technical Decision Log](docs/DEVELOPMENT/TECHNICAL_DECISION_LOG.md)
- [Project State and Recovery](docs/DEVELOPMENT/PROJECT_STATE_AND_RECOVERY.md)
- [Stage 0 Engine and Android Feasibility Review](docs/STAGE_0_ENGINE_AND_ANDROID_FEASIBILITY.md)

## Development operating systems

- **WL Dev — World Lab Development Standard:** [Development rules](docs/DEVELOPMENT/WORLD_LAB_DEVELOPMENT_RULES.md)
- **WLCC — World Lab Command Centre:** [Smart development menu](docs/DEVELOPMENT/SMART_DEVELOPMENT_MENU.md)
- **WLEAS — World Lab Engineering Assurance System:** risk and engineering assurance framework in the [development framework](docs/WORLD_LAB_DEVELOPMENT_FRAMEWORK.md)
- **WLDM — World Lab Development Management:** task, dependency, milestone and continuity coordination in the [development framework](docs/WORLD_LAB_DEVELOPMENT_FRAMEWORK.md)
- **WL-ADE — Full End-to-End Autonomous Development System:** [System specification](docs/DEVELOPMENT/FULL_END_TO_END_AUTONOMOUS_DEVELOPMENT_SYSTEM.md) and [WL-0.15 capability audit](docs/DEVELOPMENT/WL_0_15_CAPABILITY_AUDIT.md)

## Current readiness and delivery policy

WL-0 remains tracked as an enabling project-foundation workstream. The owner has narrowed the former blanket prerequisite: do not wait for every WL-0 package, the full WL-0.15 capability set or WL-0.14 final review before useful Generation One work. Complete essential foundations for each increment, including stable interfaces, build/install integrity, signing/update safeguards, data safety, relevant tests, recovery and evidence. Continue other WL-0/WL-0.15 work progressively alongside playable development. Do not mark WL-0 complete without evidence.

WLU-001 (combined WLS + WLI) was published as release `v0.2.3`, installed on the owner's phone, and reported by WLI as having all required components and versions verified. The owner confirmed that movement and sitting work perfectly. This is functional evidence, not full Generation One acceptance or a performance/multi-device claim. See the [Project Master Record](docs/PROJECT_MASTER_RECORD.md).

See the [Progress and Risk Register](docs/PROJECT_PROGRESS_AND_RISK_REGISTER.md) for current verified evidence, open risks and next actions. No milestone is accepted merely because its documentation exists.
