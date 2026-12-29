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
