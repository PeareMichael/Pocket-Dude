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

## WLDS-G1 minimal operational menu

- [Minimal operational WLCC command menu](docs/DEVELOPMENT/WLDS_G1_MINIMAL_OPERATIONAL_MENU.md)
- [WLDS-G1 operational checkpoint](docs/DEVELOPMENT/WLDS_G1_OPERATIONAL_CHECKPOINT.md)

The three session-driven controls are Auto Continue, Approval Sequence, and Possible Future Problems & Fixes. This is the initial operational menu, not a persistent in-app screen or unattended agent.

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

Godot 4.8 is approved, but approval is not proof of physical-device compatibility or release readiness. The shared World Lab installer has passed native installer validation and a bundled Generation Two installer CI build (see runs [#52752952214](https://github.com/PeareMichael/Pocket-Dude/actions/runs/52752952214) and [#52752952300](https://github.com/PeareMichael/Pocket-Dude/actions/runs/52752952300)). These are CI artifacts, not a production release or proof of physical-device installation, in-place update, retained app data/settings or recovery. The Master Roadmap still requires full cross-document reconciliation and the applicable WL-0 readiness gate remains separate. No Generation One production build, physical-device installation or accepted playable generation is claimed by this README.

See the [Master Roadmap Reconciliation Review](docs/DELIVERY/MASTER_ROADMAP_RECONCILIATION_REVIEW.md) and [Project Progress and Risk Register](docs/PROJECT_PROGRESS_AND_RISK_REGISTER.md) for current gaps, evidence and next actions.
