# WL-ADE Proof Validator

**Scope:** isolated proof tooling for WL-0.15 / ADE-G02 and ADE-G06.  
**Status:** implementation candidate; test evidence must be recorded separately.  
**Not:** the production WLDM task engine, a CI workflow, or an autonomous agent.

## Purpose

The dependency-free Python validator checks a machine-readable proof record for:
- required, correctly typed lifecycle handoff fields and string-array contents;
- required task fields, supported task statuses and duplicate task identifiers;
- dependency record fields, supported relationship types and unique dependency identifiers;
- missing predecessor/successor task endpoints;
- cycles in blocking dependency edges;
- strict integer schema version handling (including rejection of boolean values).

It intentionally does not write to the repository, change task state, approve actions, restore checkpoints, execute builds, or interact with production simulation code.

## Run

From the repository root, with Python 3.10 or later:

\`\`\`sh
python docs/DEVELOPMENT/PROOFS/tools/wl_ade_validate.py docs/DEVELOPMENT/PROOFS/fixtures/WL_ADE_VALIDATION_SAMPLE.json
python -m unittest discover -s docs/DEVELOPMENT/PROOFS/tests -p 'test_*.py'
\`\`\`

No third-party packages are required. The test suite covers valid/empty collections, missing handoff fields, malformed array types/items, invalid task status, orphan dependency endpoints, duplicate task/handoff IDs, invalid dependency relationships, blocking cycles and invalid schema-version types.

## Boundaries and limitations

- All files remain under \`docs/DEVELOPMENT/PROOFS\`; this is a proof-only increment on the isolated, unmerged proof branch.
- No production source, dependency manifest, CI workflow, secret, signing configuration, release or deployment file is changed.
- The JSON schema is a minimal validation contract for this proof. It does not yet claim complete conformance to every lifecycle stage in the full WL-ADE specification.
- Passing these checks validates only the supplied record against these implemented invariants. It does not establish automated task orchestration, GitHub synchronization, approval enforcement, checkpoint restoration, local Godot/Android builds or physical-device compatibility.


## Task state and approval checks

The companion proof-only module `tools/wl_ade_state.py` validates allowed task-status transitions and checks that a protected task has an approval record whose status is Approved and whose action and target match exactly.

Run its tests from the repository root:

```sh
python -m unittest discover -s docs/DEVELOPMENT/PROOFS/tests -p 'test_wl_ade_state.py' -v
```

This helper does not persist state, authenticate approval, enforce expiry, bind branch/version/limits, or execute an action. It is a pure validation function, not an approval service or production task engine.
