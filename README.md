# World Lab: AI Sim

A mobile-first 3D world simulation project, developed through small, complete, user-testable generations.

**Project identity:** World Lab: AI Sim. The current GitHub repository slug `Pocket-Dude` is temporary and will be renamed separately.

## Current approved direction

- **Generation One:** a small first-person 3D property: one basic house containing a bed and sofa, plus one basic garden outside.
- First-person walking and looking only; no visible player body, avatar or hands.
- No AI people or agents in Generation One.
- **Production engine:** Godot 4.8 is approved as the initial production engine.
- Preserve portable simulation/domain logic, world data, save schemas/migrations and delivery/update contracts; isolate engine-specific functionality where practical.
- **Generation Two:** primarily debug and improve Generation One using the owner's testing feedback. Generations Three and Four continue the same test-and-improve cycle.
- Develop the installer/update system alongside the application; verify first installation and later genuine in-place updates.

## Authoritative project records

- [Master Product Specification](docs/MASTER_PRODUCT_SPECIFICATION.md)
- [Master Roadmap and Delivery Timeline](docs/MASTER_ROADMAP_DRAFT.md)
- [Master Roadmap Reconciliation Review](docs/DELIVERY/MASTER_ROADMAP_RECONCILIATION_REVIEW.md)
- [Master Technical Architecture](docs/MASTER_TECHNICAL_ARCHITECTURE.md)
- [Project Progress and Risk Register](docs/PROJECT_PROGRESS_AND_RISK_REGISTER.md)
- [World Lab Development Framework and WL-0](docs/WORLD_LAB_DEVELOPMENT_FRAMEWORK.md)
- [Generation One Playable Implementation Slice](docs/FIRST_PLAYABLE_VERTICAL_SLICE.md)
- [Generation One Playable Acceptance Criteria](docs/FIRST_ENTERABLE_WORLD_ACCEPTANCE.md)
- [Approved Production Engine and Portability Decision](docs/DELIVERY/PRODUCTION_ENGINE_AND_ENGINE_PORTABILITY_DECISION.md)
- [Installer and Update Foundation](docs/DELIVERY/WORLD_LAB_INSTALLER_UPDATE_FOUNDATION.md)

## Development operating systems

- **WL Dev — World Lab Development Standard:** [Development rules](docs/DEVELOPMENT/WORLD_LAB_DEVELOPMENT_RULES.md)
- **WLCC — World Lab Command Centre:** [Smart development menu](docs/DEVELOPMENT/SMART_DEVELOPMENT_MENU.md)
- **WLEAS — World Lab Engineering Assurance System:** risk and engineering assurance framework in the [development framework](docs/WORLD_LAB_DEVELOPMENT_FRAMEWORK.md)
- **WLDM — World Lab Development Management:** task, dependency, milestone and continuity coordination in the [development framework](docs/WORLD_LAB_DEVELOPMENT_FRAMEWORK.md)

## Verified status boundary

Godot 4.8 is approved, but approval is not proof of physical-device compatibility or release readiness. The installer/update protocol, release blueprint, validation matrix and recovery design are documented; the actual World Lab installer is not yet implemented or verified. The Master Roadmap still requires full cross-document reconciliation and the applicable WL-0 readiness gate remains separate. No Generation One production build, physical-device installation or accepted playable generation is claimed by this README.

See the [Master Roadmap Reconciliation Review](docs/DELIVERY/MASTER_ROADMAP_RECONCILIATION_REVIEW.md) and [Project Progress and Risk Register](docs/PROJECT_PROGRESS_AND_RISK_REGISTER.md) for current gaps, evidence and next actions.
