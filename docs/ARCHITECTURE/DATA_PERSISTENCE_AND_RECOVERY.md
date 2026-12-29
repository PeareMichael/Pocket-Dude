# World Lab: AI Sim — Data, Persistence and Recovery Strategy

**Status:** WL-0.11/WL-0.12 design baseline; encoding and storage technology remain open until evidence-based selection.

## 1. Data ownership

Each domain owns its in-memory state and declares a versioned serialization contract. Other systems access it through defined interfaces. Rendering assets and camera state are not authoritative simulation data unless a later explicit product requirement says otherwise.

## 2. Data categories

- World identity, metadata and configuration.
- Terrain/environment definitions and state.
- Entity/object/building definitions and state.
- Agent identity, configuration, current state and supported memory.
- Simulation clock, seed, event/order metadata and run configuration.
- Resource/ecosystem state.
- User-authored world templates and content references.
- Experiment configuration, observations, measurements and provenance (later stages).
- Application preferences and presentation state, kept distinct from simulation truth.

## 3. Versioning and validation

- Every persisted package has a format identifier and schema version.
- Validate structure, required fields, ranges, references, sizes and resource limits before loading.
- Migrations are explicit, deterministic where possible, version-to-version and testable.
- Reject unsupported future versions safely; never partially overwrite a valid save.
- Record provenance needed to interpret a world: application/schema version, simulation configuration and random seed where applicable.
- Keep asset references separate from large binary assets and define missing-asset behaviour.

## 4. Save and recovery principles

- Use an atomic or recoverable save strategy appropriate to the selected platform/storage.
- Protect the last known-good save when writing a new version.
- Handle interrupted writes, insufficient storage, invalid data and application termination.
- Provide clear user-visible errors; do not silently discard data.
- Define backup/export/restore policy before user data becomes valuable.
- Do not promise cloud sync; initial local simulation must work without mandatory cloud services.

## 5. Required tests

Schema validation; round-trip serialization; migration from each supported prior version; invalid/malformed input; oversized/resource-exhausting input; interrupted save; restore from backup; unknown optional fields; missing assets; and compatibility between app and save versions.

## 6. WL-0 exit evidence

WL-0 must select a practical versioning/serialization approach, define ownership and package boundaries, prove a small save/load/migration/recovery path in the selected technology, and document backup/export limitations. This strategy does not select a specific library or file encoding prematurely.
