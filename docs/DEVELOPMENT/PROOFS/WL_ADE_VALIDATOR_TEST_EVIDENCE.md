# WL-ADE Proof — Handoff and Dependency Validator Test Evidence

**Work package:** WL-0.15 / ADE-G02 and ADE-G06  
**Branch:** \`wl-ade/proof-repository-write-readback-2026-12-29\`  
**Baseline implementation commit:** \`0539aba5437acabc6def7f8a9a93711b6044407a\`  
**Status:** Proof-tool files implemented and read-back verified; bounded test execution passed in an isolated temporary Python workspace.  
**Scope:** Proof tooling only; no production simulation source, dependencies, workflows, secrets, release or deployment files changed.

## 1. Committed proof files

The following files were committed on the isolated proof branch and independently fetched back:

| File | Read-back blob SHA |
|---|---|
| \`docs/DEVELOPMENT/PROOFS/tools/wl_ade_validate.py\` | \`adcc5a5df0130ddbaf497e4cf78e6dbb3f46a52c\` |
| \`docs/DEVELOPMENT/PROOFS/tests/test_wl_ade_validate.py\` | \`deefcacbf4590076680bdcfee0246156b7c0e769\` |
| \`docs/DEVELOPMENT/PROOFS/fixtures/WL_ADE_VALIDATION_SAMPLE.json\` | \`eba84f21c4efac85c77aab77036a11f6ab257365\` |
| \`docs/DEVELOPMENT/PROOFS/VALIDATOR_README.md\` | \`0b7e08284c16c21833523a61154a2069941357d8\` |

The validator uses Python standard-library modules only. It checks required lifecycle handoff fields, required task/dependency fields, duplicate IDs, unresolved dependency endpoints and cycles in blocking dependencies.

## 2. Test execution

**Executed in an isolated temporary Python workspace** using a temporary copy of the validator logic, test cases and sample JSON record corresponding to the committed proof files. This environment was not a checkout of the GitHub repository; the GitHub files were separately read back and their blob SHAs recorded above.

Commands exercised:
- \`python -m unittest discover -s tests -p 'test_*.py' -v\`
- \`python tools/wl_ade_validate.py fixtures/WL_ADE_VALIDATION_SAMPLE.json\`

**Unit test result: 5 passed, 0 failed.**

| Test | Result |
|---|---|
| Valid handoff and dependency graph accepted | Passed |
| Missing required handoff field rejected | Passed |
| Orphan dependency endpoint rejected | Passed |
| Duplicate task ID rejected | Passed |
| Blocking dependency cycle rejected | Passed |

**CLI sample result:** \`PASS: WL-ADE handoff schema and dependency graph are valid\`.

An initial test attempt exposed a validator defect: empty arrays were incorrectly treated as missing required fields. The validator was corrected so empty collections are valid where the contract allows an empty list, and the five checks then passed. The test module import path was also made self-contained so the documented unittest command can discover the validator without a custom PYTHONPATH.

## 3. Evidence classification and limits

- **Implemented:** proof-only validator, sample record, automated test cases and usage documentation are committed.
- **Read-back verified:** all four committed files were fetched from the named branch and their blob SHAs recorded.
- **Tested:** the validator logic and five test cases passed in an isolated temporary Python workspace.
- **Not yet directly verified:** execution from a fresh checkout of the GitHub branch using the exact committed files. A repository checkout/project-specific runner is not available in this environment; repeat the documented commands from a normal checkout before treating this as reproducible repository-runner evidence.
- **Not implemented/proven:** automatic GitHub task-state synchronisation, lifecycle orchestration, live approval enforcement, automated checkpoint restoration, CI dispatch, Godot/Android build execution, physical-device validation or background autonomy.

This is a **partial ADE-G02/ADE-G06 proof increment**, not full WL-0.15 completion or WL-0 readiness. The branch remains unmerged. Protected actions remain unauthorised.


## 4. Exact committed-blob execution rerun — 2026-12-29

The three executable proof inputs were reconstructed in a fresh isolated temporary workspace from the exact file contents independently fetched from the named GitHub proof branch. Git blob SHA-1 values were calculated locally and matched the recorded committed blob SHAs exactly:

| File | Expected blob SHA | Local exact-byte match |
|---|---|---|
| `tools/wl_ade_validate.py` | `adcc5a5df0130ddbaf497e4cf78e6dbb3f46a52c` | Pass |
| `tests/test_wl_ade_validate.py` | `deefcacbf4590076680bdcfee0246156b7c0e769` | Pass |
| `fixtures/WL_ADE_VALIDATION_SAMPLE.json` | `eba84f21c4efac85c77aab77036a11f6ab257365` | Pass |

**Environment:** Python 3.13.5; isolated temporary workspace; no repository checkout, Godot SDK or Android SDK was used.

**Executed commands:**
- `python -m unittest discover -s docs/DEVELOPMENT/PROOFS/tests -p 'test_*.py' -v`
- `python docs/DEVELOPMENT/PROOFS/tools/wl_ade_validate.py docs/DEVELOPMENT/PROOFS/fixtures/WL_ADE_VALIDATION_SAMPLE.json`

**Observed result:** 5 unit tests passed, 0 failed; sample CLI validator returned `PASS: WL-ADE handoff schema and dependency graph are valid`.

**Evidence classification:** This verifies execution of byte-for-byte copies matching the exact committed Git blobs in an isolated workspace. It is stronger than re-testing a manually altered approximation, but it is still **not** a fresh Git checkout or a repository-native runner/CI execution. Keep that distinction explicit. The proof branch remains unmerged; no production orchestration, task-state synchronisation, live approval enforcement or automatic checkpoint restoration is established.


## 5. Expanded schema and dependency validation — 2026-12-29

**Implementation:** Strengthened the proof-only validator to enforce non-empty string fields, typed string arrays, supported task lifecycle statuses, supported dependency relationship types, unique handoff/task/dependency identifiers, valid dependency endpoints, blocking-cycle detection and strict integer schema-version validation.

**Updated committed file blob SHAs:**
- Validator: `7934901a66ac7a58462fb2ca5caeb50456988c77`.
- Tests: `27bc6e9d372b020661f4327761620e19bb381747`.
- Sample fixture remains: `eba84f21c4efac85c77aab77036a11f6ab257365`.

**Exact-content verification:** The local validator and test files were reconstructed in an isolated temporary workspace and their calculated Git blob SHA-1 values matched the exact committed SHAs above. The fixture also remains byte-for-byte matched to its committed blob.

**Environment and commands:** Python 3.13.5; isolated temporary workspace; no repository checkout or CI runner.
- `python -m unittest discover -s docs/DEVELOPMENT/PROOFS/tests -p 'test_*.py' -v`
- `python docs/DEVELOPMENT/PROOFS/tools/wl_ade_validate.py docs/DEVELOPMENT/PROOFS/fixtures/WL_ADE_VALIDATION_SAMPLE.json`

**Result:** 12 tests passed, 0 failed. CLI sample returned `PASS: WL-ADE handoff schema and dependency graph are valid`.

**Limits:** This is still proof-only validation of a supplied record. It does not select or execute tasks, synchronise GitHub state, enforce live approvals, restore checkpoints, dispatch CI, build the simulator or provide background autonomy. Fresh Git checkout/repository-native execution and the complete WL-0.15 operating loop remain outstanding. The branch remains unmerged.


## 6. Exact committed-blob execution rerun — 2026-12-30

**Purpose:** Repeat the validator test suite using files reconstructed from the exact GitHub committed contents, with local Git blob verification before execution.

**Source branch:** `wl-ade/proof-repository-write-readback-2026-12-29`.

**Exact committed-file checks:**
- Validator `docs/DEVELOPMENT/PROOFS/tools/wl_ade_validate.py`: expected and calculated blob SHA both `7934901a66ac7a58462fb2ca5caeb50456988c77` — PASS.
- Tests `docs/DEVELOPMENT/PROOFS/tests/test_wl_ade_validate.py`: expected and calculated blob SHA both `27bc6e9d372b020661f4327761620e19bb381747` — PASS.
- Fixture `docs/DEVELOPMENT/PROOFS/fixtures/WL_ADE_VALIDATION_SAMPLE.json`: expected and calculated blob SHA both `eba84f21c4efac85c77aab77036a11f6ab257365` — PASS.

**Execution environment:** Python 3.13.5 in an isolated temporary workspace. The exact committed file bytes were reconstructed from GitHub read-back; this was not a fresh Git checkout and not a repository-native runner.

**Commands executed:**
- `python -m unittest discover -s docs/DEVELOPMENT/PROOFS/tests -p 'test_*.py' -v`
- `python docs/DEVELOPMENT/PROOFS/tools/wl_ade_validate.py docs/DEVELOPMENT/PROOFS/fixtures/WL_ADE_VALIDATION_SAMPLE.json`

**Observed results:** 12 tests passed, 0 failed. CLI returned `PASS: WL-ADE handoff schema and dependency graph are valid`.

**Classification:** Exact committed-blob execution — PASS. Fresh Git checkout execution — NOT RUN. Repository-native CI — NOT RUN. This does not prove production WLDM execution state, automatic task selection/synchronisation, live approval enforcement, checkpoint restoration, CI dispatch, Godot/Android builds, device validation or background autonomy.

**Next action:** establish a safe reproducible checkout/runner route for this proof-only validator, then extend the bounded end-to-end scenario to exercise real dependency state transitions, a failed check, checkpoint recovery and a genuine protected-action pause. Keep the proof branch isolated and unmerged.


## 7. Injected invalid dependency and temporary fixture recovery — 2026-12-30

Using the exact-blob-verified validator in the same isolated Python workspace:

1. Saved a copy of the valid committed sample fixture as a temporary recovery checkpoint.
2. Injected a blocking dependency whose predecessor task ID did not exist.
3. Ran the committed validator against the modified fixture.
4. Observed exit code `1` and the expected diagnostic: `unknown predecessor task 'TASK-NOT-IN-RECORD'`.
5. Restored the fixture from the saved valid checkpoint.
6. Re-ran the validator and observed exit code `0` with `PASS: WL-ADE handoff schema and dependency graph are valid`.

**Result:** injected invalid dependency detected; temporary fixture restored; validator returned to PASS.

**Limit:** this proves failure detection and recovery of a temporary proof fixture only. It does not prove restoration of a Git repository checkpoint, live WLDM task state, application data, or automated recovery orchestration. The test remains isolated from production files and the proof branch remains unmerged.


## 8. Task transition and approval-binding proof — 2026-12-30

**Proof-only additions:**
- `docs/DEVELOPMENT/PROOFS/tools/wl_ade_state.py` — pure task-transition and approval-binding validator; blob SHA `38929b1c9005a0fa68a85b123c01ecd7903a089c`.
- `docs/DEVELOPMENT/PROOFS/tests/test_wl_ade_state.py` — eight unit tests; blob SHA `cf1b4ba02ffdcf5b3fc9a6c348857187ff483ad3`.

**Checks covered:** valid Planned → Ready transition; illegal state jump; Blocked task resumption; exact approved action/target; Pending approval blocks protected execution; missing approval blocks; mismatched target does not authorise; Accepted is terminal.

**Execution:** Both files were fetched back from the proof branch. Their local Git blob SHA-1 values matched the exact committed blob SHAs. Python 3.13.5 isolated-workspace execution returned **8 passed, 0 failed**.

**Defects found and corrected during the test cycle:**
- Initial test discovery could not import the helper module; the test path was made self-contained.
- Initial protected-action tests used an invalid Planned → In Progress transition; the fixtures were corrected to begin from Ready.
- The validator initially returned early on an invalid status transition before also checking the protected approval. Approval validation was separated from transition errors so missing/pending/mismatched approvals are still reported and cannot be masked by another error.

**Important boundary:** This is a pure validation helper, not a canonical task engine, state store or approval service. It does not mutate tasks, persist approvals, authenticate the approver, check expiry, bind branch/version/limits, or execute protected actions. The proof does not constitute live approval enforcement.

**Next action:** run both WL-ADE proof suites together from exact committed blobs; then connect this pure validation to a repository-backed state-transition/checkpoint proof without introducing production dependencies or a premature database.
