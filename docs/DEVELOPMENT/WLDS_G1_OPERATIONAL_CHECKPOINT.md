# WLDS-G1 — Minimal Operational Checkpoint

**Status:** Three-control menu and README links committed; initial workflow exercise completed; end-to-end acceptance remains in progress.  
**Repository:** `PeareMichael/Pocket-Dude`  
**Branch:** `wlds-g1-minimal-operational-menu`  
**Starting source commit:** `ef2f6913ae0cd7a254fbbc3aebe586b908c24ebf`

## Goal
Establish a minimal working WLDS-G1 with a functioning three-control WLCC menu.

## Scope
- Establish Auto Continue, Approval Sequence and Possible Future Problems & Fixes workflows.
- Use one shared state/evidence model.
- Preserve owner approval boundaries.
- Exercise repository-backed operation and record limitations.

## Task state

| Task | Status | Evidence / next action |
|---|---|---|
| Define three operational menu commands | Implemented | Operational menu document |
| Define shared state and lifecycle | Implemented | This checkpoint and canonical execution-state model |
| Expose functional session controls | Implemented for this session | Three controls are exposed in the active ChatGPT session and submit distinct workflow commands |
| Exercise Auto Continue | Verified (bounded) | Read current repository records, confirmed branch/source context, and added README links to the menu/checkpoint; commit `133d606ff5f71ee4a0999931db748f3faf716f97` |
| Exercise Approval Sequence | Verified (inspection only) | PR #3 remains open and unmerged; mergeability is true, but no merge approval exists. No protected action taken |
| Exercise risk review | Verified (initial) | Found stale progress-register statements that conflict with later installer CI evidence and WLI-G1; record for reconciliation, not silently changed in this sprint |
| Verify checkpoint resumption | In progress | Checkpoint was read back from the working branch; repeat at next session to prove cross-session recovery |

## Initial workflow findings

- PR #3, `Document World Lab shared development and installer baselines`, is open and mergeable but remains unmerged. This sprint does not authorise merging it.
- `docs/PROJECT_PROGRESS_AND_RISK_REGISTER.md` contains historical status text saying the actual installer is not implemented, while later CI evidence and WLI-G1 record successful installer builds. Treat this as a documentation reconciliation risk; do not rewrite the authoritative tracker without reviewing its context and current branch lineage.
- `docs/PROJECT_STATE_AND_RECOVERY.md` is not present at the expected path on this branch. Recovery state is therefore being recorded in this WLDS checkpoint for now.

## Approval boundary
No merge, release, publication, deployment, credential change, destructive action or product-scope change is authorised by this checkpoint.

## Limitations
This is a session-driven operator interface, not a persistent Android menu or background agent. Do not claim full operational acceptance until all three workflows have been exercised and evidence recorded.

## Next authorised action
Reconcile the project progress tracker with current installer evidence and establish the canonical recovery-record location, then repeat checkpoint resumption validation.
