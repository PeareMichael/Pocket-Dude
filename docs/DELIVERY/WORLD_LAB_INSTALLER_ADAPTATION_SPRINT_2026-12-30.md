# World Lab Installer Adaptation Sprint — 2026-12-30

**Sprint duration:** 20 minutes  
**Progress model:** 100 weighted points; only work newly completed in this sprint counts.  
**Working repository:** `PeareMichael/Pocket-Dude`  
**Working branch:** `prereq/worldlab-syntax-installer-adaptation`  
**Base branch/commit:** `generation-one/installer-playable-sprint` at `35217607e190b8723655bbc2f74b080f731808a9`  
**Syntax source:** `PeareMichael/Syntax`, branch `feature/installer-full-ui-milestone`

## Sprint objective

Adapt the Syntax installer dashboard, update services and update/release template for World Lab. Keep Syntax unchanged. Deliver a real Android installer/update path, with authenticated metadata, APK integrity and signer checks, Android's user-confirmed installer hand-off, save-data safety, diagnostics and regression evidence. Keep signing, publication, deployment and device-acceptance approval boundaries intact.

## Explicit exclusion from this sprint's percentage

Do not count any work completed before this sprint, including:
- Initial Syntax source inspection and the existing World Lab UI/installer design, release blueprint, validation matrix and update template.
- The existing Generation One chair-world implementation.
- The earlier Generation One branch's native installer skeleton, successful CI build, APK bundling and artifact upload.
- The earlier Generation One sprint's 85/100 score.

The existing Generation One CI run is prior evidence, not work completed in this 20-minute installer-adaptation sprint. Its installer is a basic bundled-APK installer, not the complete Syntax-style signed remote-update system.

## Weighted work plan

| Work item | Points |
|---|---:|
| Locate the real World Lab project/installer and audit the current installer gaps | 10 |
| Port the strict World Lab signed-manifest verifier | 20 |
| Adapt authenticated release discovery, bounded download/staging and APK package/version/signer checks | 20 |
| Adapt the installer dashboard, PackageInstaller hand-off, lifecycle/recovery and diagnostics | 15 |
| Integrate the World Lab release workflow and per-release update template | 15 |
| Add and execute focused regression/security tests and build verification | 10 |
| Read back exact branch/commit and record evidence/limitations | 10 |
| **Total** | **100** |

## Newly completed work

### 1. Locate the real project and audit the existing installer — 10/10

Located the actual Godot 4.8 project on `generation-one/installer-playable-sprint`. Read its Android export preset and the native installer module under `installer/`.

The existing installer has a real Android Activity and PackageInstaller session hand-off. Its CI run `52652646750` passed on source commit `99239f494d1d8dae07d8e8383bc1ac349bae9ab6` and uploaded artifact `18199018361`. This prior work is excluded from the sprint score.

The new audit found the current installer verifies a SHA-256 file bundled beside the APK, checks the target package name and that a signing certificate exists, then submits the package to Android. It does not yet establish authenticated remote update discovery, a pinned manifest publisher signature, an authenticated release channel/version policy, comparison against the installed game's signer, or the full retry/update/recovery model. A checksum shipped beside the APK is not by itself an authenticated publisher trust mechanism.

Created the isolated adaptation branch from the existing Generation One branch. The Generation One branch itself was not modified.

### 2. Port the strict signed-manifest verifier — 15/20

Added `installer/app/src/main/java/org/worldlab/installer/WorldLabUpdateManifest.java`.

The new World Lab verifier implements the existing World Lab manifest contract:
- Exact schema fields: schema version, key ID, channel, package name, version code/name, APK URL, SHA-256 and signature.
- Caller-supplied expected key ID, channel, package ID and allowed release path. The implementation does not select or freeze a production application ID or publisher key.
- Fail-closed checks for unsupported/missing fields, malformed values, invalid package/channel/key identity, unsupported schema, non-positive/non-integer version codes, unsafe HTTPS release paths, invalid digest and weak/invalid RSA keys.
- RSA/SHA-256 verification over the documented canonical payload.
- Bounded APK digest verification using SHA-256.

The source is committed but has not yet been compiled or executed; the remaining 5 points for this work item are withheld until build/test evidence exists.

### 3. Add tests and an isolated CI test workflow — 5/10

Added `WorldLabUpdateManifestTest.java` with positive and negative test cases for valid signatures, missing trust configuration, missing/unknown fields, wrong package/channel/key ID, tampering, untrusted URL, fractional version codes, weak RSA keys and APK digest verification.

Added `.github/workflows/worldlab-installer-adaptation-tests.yml` to run `gradle -p installer --no-daemon testDebugUnitTest assembleDebug` on changes to the isolated adaptation branch.

The test source and workflow are committed, but no run has yet been returned for this branch. These points cover authored test coverage/workflow only, not passing tests.

### Existing documents included in the working branch — not newly credited

The already-prepared `WORLD_LAB_SIGNED_UPDATE_MANIFEST_SPEC.md` and `WORLD_LAB_UPDATE_TEMPLATE.md` have been included in this isolated working branch. Their earlier preparation is not counted as new sprint progress.

## Current progress

**35/100 = 35%**

| Work item | Completed |
|---|---:|
| Project/installer discovery and gap audit | 10/10 |
| Signed-manifest verifier | 15/20 |
| Release discovery/download/APK signer continuity | 0/20 |
| Dashboard, installation lifecycle and recovery | 0/15 |
| Release workflow/template integration | 0/15 |
| Regression tests/build verification | 5/10 |
| Read-back evidence and final record | 5/10 |
| **Total** | **35/100** |

Only newly completed work is counted. Previously finished planning, source inspection, template preparation, chair-world implementation and the prior CI installer build are excluded.

## Remaining blockers and next actions

1. Read back all newly added files and confirm the exact branch head.
2. Obtain a CI run for the new JVM tests and debug build. The workflow file is committed, but a run has not yet been observed.
3. Adapt the Syntax update checker to World Lab's configured release endpoint, pinned publisher key, key ID, channel and package identity.
4. Adapt bounded download/staging, APK metadata checks, installed-game signer continuity and final re-verification before PackageInstaller hand-off.
5. Adapt the native dashboard and state handling so it offers update check/download/cancel/retry and accurately distinguishes verified, handed-off, installed and post-install-verified.
6. Integrate the approved update template and manual release pipeline without publishing anything.

The Generation One branch currently uses `org.worldlab.aisim` in its export preset and installer test fixture. This has not been treated as a separately approved/frozen production identity. The verifier accepts the expected package as configuration and fails closed when configuration is absent.

## Security and approval boundaries

- The owner previously authorised reuse of the existing Syntax signing keys for this World Lab purpose. No key material, private key, password or Actions secret was accessed, copied, printed or changed in this sprint.
- Do not embed secrets in source, logs, templates or artifacts.
- Do not generate or rotate keys, sign production APKs/manifests, publish a release, deploy or install on the owner's device without the applicable approval.
- Android's normal user confirmation remains mandatory.
- Preserve world saves outside installer staging/cache and do not delete user data during update recovery.

## Evidence and non-claims

- Existing World Lab CI run: `52652646750`, success, prior source commit `99239f494d1d8dae07d8e8383bc1ac349bae9ab6`.
- Existing artifact: `18199018361`, prior work, not created by this sprint.
- New adaptation branch: `prereq/worldlab-syntax-installer-adaptation`.
- New verifier, test source, Gradle test dependencies, isolated CI workflow, manifest spec and update template have been added on the adaptation branch.
- No new test/build run has been observed for the adaptation branch yet.
- No physical-device installation or in-place update test has been performed in this sprint.
- Syntax repository has not been modified.

## Sprint outcome

**Status: In progress — 35/100.** The real integration project has been located and the first World Lab-specific signed-manifest verifier and tests have been added. The authenticated update/distribution path and dashboard integration remain incomplete. Do not treat the installer prerequisite as complete, and do not start the next Generation One playable-world sprint or Master Roadmap review on this partial result.
