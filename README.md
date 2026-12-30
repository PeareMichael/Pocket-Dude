# World Lab: AI Sim

A mobile-first 3D world simulation project, developed through small, complete, user-testable generations.

**Project identity:** World Lab: AI Sim. The current GitHub repository slug `Pocket-Dude` is temporary and will be renamed separately.

## Current approved direction

- Build World Lab in distinct generations, each with its own scope, version/patch history, tests and accepted product baseline.
- Keep the development system and installer/update infrastructure shared across generations; do not duplicate them per generation.
- **Production engine:** Godot 4.8 is approved as the initial production engine.
- Preserve portable simulation/domain logic, world data, save schemas/migrations and delivery/update contracts; isolate engine-specific functionality where practical.
- Generation Two work currently includes the small chair-world interaction slice and bundled Android installer. Generation-specific scope remains governed by the master product specification and current owner decisions.
- Verify first installation and genuine in-place updates on the target device before claiming device acceptance or data retention.

## Baseline records

- [WLDS-G1 — World Lab Development System baseline](docs/BASELINES/WLDS-G1.md)
- [WLI-G1 — World Lab Installer baseline](docs/BASELINES/WLI-G1.md)

The G1 identifiers record the first baseline snapshots of the shared systems. They do not create separate generation-specific copies. Future accepted snapshots use G2, G3 and so on.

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

## End-to-end development operation

- [Full End-to-End Autonomous Development System (WL-ADE)](docs/DEVELOPMENT/FULL_END_TO_END_AUTONOMOUS_DEVELOPMENT_SYSTEM.md)
- [WL-0.15 Capability Audit](docs/DEVELOPMENT/WL_0_15_CAPABILITY_AUDIT.md)
- [WL-ADE Bounded Workflow Run — 2026-12-30](docs/DEVELOPMENT/PROOFS/WL_ADE_BOUNDED_WORKFLOW_RUN_2026-12-30.md)
- [WL-ADE Validator and Approval Test Evidence](https://github.com/PeareMichael/Pocket-Dude/blob/wl-ade/proof-repository-write-readback-2026-12-29/docs/DEVELOPMENT/PROOFS/WL_ADE_VALIDATOR_TEST_EVIDENCE.md)
- [Lifecycle Handoff Contracts](docs/DEVELOPMENT/LIFECYCLE_HANDOFF_CONTRACTS.md)
- [Tool, Permission, Environment and Fallback Register](docs/DEVELOPMENT/TOOL_PERMISSION_ENVIRONMENT_REGISTER.md)
- [Canonical Execution State and Dependency Model](docs/DEVELOPMENT/CANONICAL_EXECUTION_STATE_AND_DEPENDENCY_MODEL.md)

## Development operating systems

- **WL Dev — World Lab Development Standard:** [Development rules](docs/DEVELOPMENT/WORLD_LAB_DEVELOPMENT_RULES.md)
- **WLCC — World Lab Command Centre:** [Smart development menu](docs/DEVELOPMENT/SMART_DEVELOPMENT_MENU.md)
- **WLEAS — World Lab Engineering Assurance System:** risk and engineering assurance framework in the [development framework](docs/WORLD_LAB_DEVELOPMENT_FRAMEWORK.md)
- **WLDM — World Lab Development Management:** task, dependency, milestone and continuity coordination in the [development framework](docs/WORLD_LAB_DEVELOPMENT_FRAMEWORK.md)

## Verified status boundary

The Generation Two interaction and bundled-installer workflow at baseline source commit `ef2f6913ae0cd7a254fbbc3aebe586b908c24ebf` completed successfully. The native installer validation workflow also passed and uploaded its debug APK. These results establish CI build/test evidence only: no physical-device installation, in-place update, retained app-data/settings check or published release is claimed. The development-system and installer baseline records distinguish documented foundations and CI evidence from outstanding operational/device acceptance.

See the [Master Roadmap Reconciliation Review](docs/DELIVERY/MASTER_ROADMAP_RECONCILIATION_REVIEW.md), [Project Progress and Risk Register](docs/PROJECT_PROGRESS_AND_RISK_REGISTER.md), and the baseline records for current evidence and limitations.
