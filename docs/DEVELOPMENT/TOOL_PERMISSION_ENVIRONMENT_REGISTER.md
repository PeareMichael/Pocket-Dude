# WL-ADE — Tool, Permission, Environment and Fallback Register

**Work package:** WL-0.15 / ADE-G03  
**Priority:** P0  
**Status:** Partially evidenced — GitHub repository documentation read/write/read-back and isolated proof-branch inspection verified; full operational validation pending  
**Observed:** 2026-12-29

## 1. Purpose and safety

This register records which execution capabilities are actually exposed in the current development-assistant environment, what they can prove, their permission boundaries and the fallback when unavailable. It is an observation of this session's connected tools, not a permanent guarantee that the same account, installation or permission will be available in another session.

Before every consequential action, re-discover or verify the exact tool, target repository/branch, permission and returned result. Do not infer permission from the existence of a tool.

## 2. Observed capability register

| Capability | Observed availability | What it can establish | Boundary / limitation | Fallback |
|---|---|---|---|---|
| Repository file read | Available through connected GitHub file fetch | Read named files at a specified ref; inspect blob SHA | Does not prove local working-tree state or every repository file was inspected | Fetch exact paths; if unavailable, ask owner to reconnect or provide evidence |
| Repository file create/update | Available through connected GitHub contents operations | Commit text-file changes to a selected branch and return commit/blob SHA | No implicit code execution; require explicit target path/branch and read-back | Prepare patch for owner/manual application |
| Commit inspection | Available | Fetch commit metadata, changed files and diff for known SHA | A commit fetch does not alone prove branch currently points to it | Read files from branch after write and verify commit ancestry/ref when ref lookup is available |
| Branch discovery | Search branches available | Find branches matching query | Search results may be partial; no full branch inventory guaranteed | Search narrower or use repository UI |
| Issue/PR search and metadata | Available through connected GitHub actions | Search and inspect matching issues/PRs | Not proof of project-board synchronisation or task system | Keep canonical task ledger in repository until a verified integration exists |
| GitHub Actions status/run inspection | Available | Inspect commit status, workflow runs, jobs, steps and logs | Read-only observation; does not itself start a workflow | Record exact missing capability; owner/operator may dispatch via GitHub UI |
| Failed job retry | Tool exposed, permission-dependent | Re-run failed jobs for a known workflow run/job | Not a general new workflow dispatch; requires Actions write permission | Owner-triggered workflow run or documented manual CI path |
| Workflow artifact inspection/download | Available for known run/artifact IDs | Fetch artifact metadata and obtain artifact file reference | Does not prove artifact correctness without inspecting contents and provenance | Record artifact unavailable; rebuild through approved runner |
| Workflow dispatch / arbitrary new run | No dispatch action surfaced in the inspected connected GitHub tool list | No capability claim | Must not assume ability to start arbitrary CI workflows from this interface | Use repository's documented/manual GitHub Actions workflow trigger when authorised; record run URL and SHA |
| Local repository shell/build/test | Not established in this connected environment | No local project command execution claim | General Python/container runtime is not proof of a checked-out project workspace or configured engine/SDK | Use verified GitHub Actions workflow or owner-run local commands with exact logs |
| Physical Android device/emulator | Not available/established | No install, touch, graphics, thermal or battery proof | CI export is not device validation | Owner/device operator runs documented device matrix and attaches evidence |
| Persistent/background agent | Not established | No unattended execution claim | Current chat/tool session is bounded; no persistent worker/scheduler verified | Save checkpoint and resume in a later active session |
| Multi-agent orchestration | Not established | No parallel autonomous agent claim | No orchestration runtime/agent permissions verified | Parallelise only independent work through explicitly available bounded tools; otherwise sequence |
| External issue/project board sync | Not established | No external board synchronisation claim | GitHub issue actions alone do not prove board sync | Repository task ledger remains authoritative until a connector is verified |
| Secrets/signing credentials | Not available and must not be requested/stored in records | No signing/release credential claim | Secrets require approved secure handling and explicit owner authority | Owner-managed CI secret configuration and protected approval workflow |
| Release/deployment/publication | Not authorised by this register | No release capability/permission claim | Explicit owner approval required; credentials and target must be verified | Prepare release candidate and checklist only; stop before protected action |

## 3. Permission and operation contract

For every tool-backed task, record:

- Exact action/tool and version or connector identity where exposed.
- Repository/account/target resource and branch/ref.
- Required permission and whether it was actually granted.
- Inputs, scope and expected side effects.
- Whether action is read-only, reversible write, external, destructive or protected.
- Returned operation result, identifier, commit SHA or run/artifact reference.
- Independent read-back or verification.
- Failure mode, retry safety and manual fallback.

Use least privilege. Never place tokens, passwords, signing keys or private credentials in source files, issues, logs, prompts or checkpoints. Permission errors must be reported as blockers, not worked around by escalating access without approval.

## 4. Execution environment readiness

Before a build/test task is considered executable, identify and verify:

1. Repository checkout and exact commit.
2. Operating system and runtime.
3. Required SDK/engine/compiler versions.
4. Dependencies and lockfiles.
5. Environment variables and secret references (never secret values).
6. Available CPU/memory/storage and network constraints.
7. Test/build command and expected artifacts.
8. Logs, exit code and artifact provenance.
9. Cleanup and recovery behaviour.

If any prerequisite is unknown, mark the environment Not established and choose a safe alternative or request the minimum required owner action.

## 5. Operational fallback ladder

When a preferred tool is missing or permission is denied:

1. Retry discovery/read-only inspection once if a transient issue is plausible.
2. Check whether an already-authorised alternative tool provides the same operation.
3. Use a documented manual owner/operator path if safe and in scope.
4. Preserve inputs, exact error, affected task and expected evidence.
5. Continue independent authorised work.
6. Escalate only if the missing capability blocks a critical-path task and no safe fallback exists.

Do not bypass approval, broaden permissions, use undocumented credentials or claim a task complete through a weaker substitute.

## 6. ADE-G03 acceptance criteria

**Designed** when the current tool inventory, permissions, environments, boundaries and fallbacks are documented.

**Operationally verified** when:
- A representative read, controlled write, read-back and commit verification succeed on the intended branch.
- A permitted CI run can be observed from commit through jobs/logs/artifacts, or the unavailable dispatch capability is explicitly handled by an owner-operated manual path.
- A denied/unavailable capability is recorded and safely routed to fallback without privilege escalation.
- Local/device/background capabilities remain marked unavailable until directly evidenced.
- Tool permissions and results are recorded in the end-to-end proof evidence.

This register records current observed capabilities only. It does not grant permissions or authorise protected actions.


## 7. Session-specific capability evidence — 2026-12-29

**Repository and permission observation:**
- Repository: `PeareMichael/Pocket-Dude`.
- Default branch: `main`.
- Connected repository metadata reported read, push, maintain and admin permissions for the active connection at inspection time. Permissions must still be rechecked for each consequential operation.
- A documentation-only update to `main` was committed and independently read back. The resulting main commit was `521cfcde9debc6f2ac62b1060258e3785e262269`; the tracker blob SHA was `1848656e50b133b098fb60026a753418edaa7513`.
- The isolated proof branch `wl-ade/proof-repository-write-readback-2026-12-29` was inspected at checkpoint `22bbed5c0a80d80e27e261e7ea5c991c8666030f`. A documentation-only recovery/approval fixture was committed as `878d9132712f2096862d5b769dbf9d4c52c87933`, fetched back and verified. Its commit changed only `docs/DEVELOPMENT/PROOFS/fixtures/WL_ADE_RECOVERY_AND_APPROVAL.md`.

**Unavailable or unverified capabilities reaffirmed:**
- No repository checkout or project-specific local shell/SDK/engine environment was established by these operations.
- The inspected `main` tree has no `.github/workflows` directory; no workflow dispatch capability or push-triggered run for the proof commits was established.
- No physical device/emulator, persistent background worker, multi-agent runtime, release credentials or deployment capability was established.
- No permission escalation or protected action was attempted.

**Fallback handling:** unavailable CI dispatch and local project execution remain explicitly recorded with owner-operated/manual alternatives. Those alternatives were not executed in this session; therefore the CI/manual-path acceptance item is still outstanding.

**ADE-G03 assessment:** Partially evidenced, not Operationally Verified. The connected GitHub read/write/read-back path is demonstrated, but the full acceptance criteria—including CI observation or execution of the documented owner-operated fallback—are not met. This record is session-specific and must be refreshed when the environment changes.


## Session-specific Python execution evidence — 2026-12-30

A session-scoped Python 3.13.5 execution environment was available and used to execute the isolated WL-ADE proof validator, tests and sample fixture after reconstructing their exact GitHub committed contents. Before execution, local Git blob SHA-1 values matched the exact committed blob SHAs for the validator, test file and fixture. The run returned 12 tests passed and the sample CLI returned PASS.

**Capability classification:** isolated Python code execution and temporary workspace file creation are available within the active assistant session. This is not a fresh Git checkout, not a persistent project workspace, not proof of access to the user's local machine, and not a configured Godot/Android build environment. It does not establish a repeatable repository-native runner or CI dispatch. Session files are not a durable project source of truth.

**Fallback update:** for dependency-free proof code, exact committed files can be reconstructed and executed in the temporary Python workspace with blob-hash verification. Record this as exact-blob isolated execution only. Continue to prefer a fresh repository checkout or repository-native runner for reproducibility. Keep Godot/Android build and device capabilities marked Not established until directly tested.
