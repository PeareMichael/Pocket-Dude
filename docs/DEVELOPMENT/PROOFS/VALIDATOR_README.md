# WL-ADE Proof Validator

**Scope:** isolated proof tooling for WL-0.15 / ADE-G02 and ADE-G06.  
**Status:** implementation candidate; test evidence must be recorded separately.  
**Not:** the production WLDM task engine, a CI workflow, or an autonomous agent.

## Purpose

The dependency-free Python validator checks a machine-readable proof record for:
- required lifecycle handoff fields;
- required task fields and duplicate task identifiers;
- dependency record fields and unique dependency identifiers;
- missing predecessor/successor task endpoints;
- cycles in blocking dependency edges.

It intentionally does not write to the repository, change task state, approve actions, restore checkpoints, execute builds, or interact with production simulation code.

## Run

From the repository root, with Python 3.10 or later:

\`\`\`sh
python docs/DEVELOPMENT/PROOFS/tools/wl_ade_validate.py docs/DEVELOPMENT/PROOFS/fixtures/WL_ADE_VALIDATION_SAMPLE.json
python -m unittest discover -s docs/DEVELOPMENT/PROOFS/tests -p 'test_*.py'
\`\`\`

No third-party packages are required. The test suite covers a valid record, a missing handoff field, an orphan dependency endpoint, a duplicate task ID and a blocking dependency cycle.

## Boundaries and limitations

- All files remain under \`docs/DEVELOPMENT/PROOFS\`; this is a proof-only increment on the isolated, unmerged proof branch.
- No production source, dependency manifest, CI workflow, secret, signing configuration, release or deployment file is changed.
- The JSON schema is a minimal validation contract for this proof. It does not yet claim complete conformance to every lifecycle stage in the full WL-ADE specification.
- Passing these checks validates only the supplied record against these implemented invariants. It does not establish automated task orchestration, GitHub synchronization, approval enforcement, checkpoint restoration, local Godot/Android builds or physical-device compatibility.
