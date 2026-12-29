# WL-ADE Proof Failure Injection — Deliberately Invalid Dependency

**Fixture state:** Deliberately invalid; isolated to the unmerged proof branch. Do not copy this record into the main project task ledger.

## Injected state

- **Fixture ID:** FAIL-WLADE-001
- **Entity:** Dependency edge
- **From task:** TASK-WLADE-PROOF-001
- **To task:** TASK-WLADE-PROOF-DOES-NOT-EXIST
- **Relationship:** blocks
- **Blocking:** true
- **Expected invariant:** Both dependency endpoints must resolve to existing work-item IDs.
- **Injected defect:** The successor ID is intentionally absent from the proof fixture.
- **Expected disposition:** Reject this state transition; do not mark any dependent task Ready or Verified.

## Manual detection record

- **Method:** Compare the dependency endpoint against the declared task IDs in the proof fixture.
- **Finding:** `TASK-WLADE-PROOF-DOES-NOT-EXIST` is not declared. The edge is orphaned.
- **Disposition:** Failed invariant / Blocked transition.
- **Automation:** None. This is a manual review of a deliberately malformed documentation fixture, not an automated validator test.
- **Recovery action:** Replace the missing endpoint with the existing prerequisite record reference or remove the invalid edge; preserve this failed fixture as evidence.
