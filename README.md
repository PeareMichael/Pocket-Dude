# World Lab: AI Sim

An open-ended, mobile-first AI simulation platform for creating, entering, observing and experimenting with living digital worlds populated by autonomous agents.

**Project identity:** World Lab: AI Sim. The current GitHub repository slug is temporary and will be renamed; it is not a product name.

## Accepted product direction

- Build a genuine top-down 3D simulation from the beginning, not a 2D simulation intended for later conversion.
- Keep authoritative simulation logic independent from rendering, camera, UI and input.
- Build mobile-first and local-first foundations; cloud services are not mandatory for the initial local simulation.
- Use end-state-first, progressive development: design for the long-term capability, implement only the minimum compatible current-stage slice.
- Deliver ten successive playable world generations, with First Steps as the earliest physical-device playable build and Living World with autonomous agents immediately after.
- The minimum WL-0 readiness and development-system core are required, but advanced automation and later-stage simulation features must not delay the first two generations.

## Authoritative project records

- [Project Master Record](docs/PROJECT_MASTER_RECORD.md) — consolidated verified baseline, owner decisions, WLU-001 release and phone acceptance evidence.
- [Master Product Specification](docs/MASTER_PRODUCT_SPECIFICATION.md)
- [Master Roadmap and Delivery Timeline](docs/MASTER_ROADMAP_DRAFT.md)
- [Master Technical Architecture](docs/MASTER_TECHNICAL_ARCHITECTURE.md)
- [Project Progress and Risk Register](docs/PROJECT_PROGRESS_AND_RISK_REGISTER.md)
- [World Lab Development Framework and WL-0](docs/WORLD_LAB_DEVELOPMENT_FRAMEWORK.md)
- [First Playable World Acceptance Criteria](docs/FIRST_ENTERABLE_WORLD_ACCEPTANCE.md)
- [First Steps Playable Implementation Slice](docs/FIRST_PLAYABLE_VERTICAL_SLICE.md)
- [3D Engine and Android Feasibility Review](docs/STAGE_0_ENGINE_AND_ANDROID_FEASIBILITY.md)

## Development operating systems

- **WL Dev — World Lab Development Standard:** [Development rules](docs/DEVELOPMENT/WORLD_LAB_DEVELOPMENT_RULES.md)
- **WLCC — World Lab Command Centre:** [Smart development menu](docs/DEVELOPMENT/SMART_DEVELOPMENT_MENU.md)
- **WLEAS — World Lab Engineering Assurance System:** risk and engineering assurance framework in the [development framework](docs/WORLD_LAB_DEVELOPMENT_FRAMEWORK.md)
- **WLDM — World Lab Development Management:** task, dependency, milestone and continuity coordination in the [development framework](docs/WORLD_LAB_DEVELOPMENT_FRAMEWORK.md)

Supporting procedures: [Autonomous workflow](docs/DEVELOPMENT/AUTONOMOUS_DEVELOPMENT_WORKFLOW.md), [Decision and approval policy](docs/DEVELOPMENT/DECISION_AND_APPROVAL_POLICY.md), [Milestone execution](docs/DEVELOPMENT/MILESTONE_EXECUTION_SYSTEM.md), [Testing and quality](docs/DEVELOPMENT/TESTING_AND_QUALITY_STANDARD.md), [Project recovery](docs/DEVELOPMENT/PROJECT_STATE_AND_RECOVERY.md), [Technical decision log](docs/DEVELOPMENT/TECHNICAL_DECISION_LOG.md), [Development efficiency](docs/DEVELOPMENT/DEVELOPMENT_EFFICIENCY_STANDARD.md).


- **WL-ADE — Full End-to-End Autonomous Development System:** [System specification](docs/DEVELOPMENT/FULL_END_TO_END_AUTONOMOUS_DEVELOPMENT_SYSTEM.md) and [WL-0.15 capability audit](docs/DEVELOPMENT/WL_0_15_CAPABILITY_AUDIT.md).

## Current readiness

WL-0 — Project Foundation & Development Readiness — is the active preparation milestone. Normal production simulation implementation must not begin until WL-0 exit criteria pass. A separate `stage0/godot-feasibility-prototype` branch contains a bounded genuine 3D feasibility prototype and a successful CI run that exported Android Compatibility and Mobile debug APKs. This is feasibility evidence only: Godot is not selected as the production engine, and physical-device installation, visual/touch validation and performance remain outstanding. The prototype branch is isolated from `main`.

See the [Progress and Risk Register](docs/PROJECT_PROGRESS_AND_RISK_REGISTER.md) for verified evidence, remaining prerequisites, blockers and next actions. No milestone is accepted merely because its documentation exists.
