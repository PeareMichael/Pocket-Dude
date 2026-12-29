# WL-ADE proof validator — prototype v1

**Status:** Isolated implementation prototype; not integrated into the project workflow or canonical task store.

## Purpose

Provide a small, dependency-free check for a JSON representation of WL-ADE work items, dependencies, lifecycle handoffs and approval records. It is intended to turn the current manual proof checks into repeatable checks.

## Run

Requires Python 3.10 or newer; no third-party packages are used.

```bash
python3 -m unittest discover -s tools/wl_ade/tests -v
python3 tools/wl_ade/validate_state.py path/to/manifest.json
```

The CLI returns exit code 0 for a valid manifest, 1 for validation errors and 2 when the manifest cannot be read or parsed.

## Checks in v1

- Required work-item and handoff fields.
- Supported lifecycle stages, work-item types and statuses.
- Unique work-item, handoff and approval IDs.
- Dependency endpoints, duplicate/self edges and blocking cycles.
- Separate approval states; an Approved record requires approver, timestamp and evidence.

## Deliberate limits

- This is a proof prototype, not an autonomous task engine, database, synchroniser, approval service or background worker.
- It validates a minimum manifest subset, not every field in the complete lifecycle handoff contract.
- It does not update GitHub issues, milestones, project boards, WLCC or WLDM records.
- It does not execute builds, tests, releases, deployments or protected actions.
- The manifest schema is provisional and must be reconciled with the canonical WLDM model before wider adoption.
- Tests run in an isolated scratch Python environment, not GitHub Actions or a checked-out project workspace. No CI workflow is added or changed by this prototype.
