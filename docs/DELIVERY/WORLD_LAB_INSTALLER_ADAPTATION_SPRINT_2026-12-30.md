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

Do not count work completed before this sprint, including:
- Initial Syntax source inspection and the existing World Lab installer/UI design, release blueprint, validation matrix and update template.
- The existing Generation One chair-world implementation.
- The earlier Generation One branch's native installer skeleton, successful CI build, APK bundling and artifact upload.
- The earlier Generation One sprint's 85/100 score.

The existing Generation One CI run is prior evidence, not work completed in this 20-minute installer-adaptation sprint. Its installer was a basic bundled-APK installer, not the complete Syntax-style signed remote-update system.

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

The existing installer has a real Android Activity and PackageInstaller session hand-off. Its CI run `52652646750` passed on source commit `99239f494d1d8dae07d8e8383bc1ac349bae9ab6` and uploaded artifact `18199018361`. This prior work is excluded from this sprint score.

The audit found that the earlier installer only verified a checksum file bundled beside the APK, checked the target package name and checked that a signing certificate existed. It did not provide authenticated remote update discovery, a pinned manifest publisher signature, a channel/version policy, comparison against the installed game's signer, or the complete retry/update/recovery model. A checksum shipped beside an APK is not by itself an authenticated publisher trust mechanism.

Created the isolated adaptation branch from the existing Generation One branch. The Generation One branch itself was not modified.

### 2. Port the strict signed-manifest verifier — 20/20

Added `installer/app/src/main/java/org/worldlab/installer/WorldLabUpdateManifest.java`.

It implements the World Lab manifest contract:
- Exact schema fields: schema version, key ID, channel, package name, version code/name, APK URL, SHA-256 and signature.
- Caller-supplied expected key ID, channel, package ID and allowed release path. It does not select or freeze a production application ID or publisher key.
- Fail-closed checks for unsupported/missing fields, malformed values, wrong package/channel/key identity, unsupported schema, non-positive/non-integer version codes, unsafe HTTPS release paths, invalid digest and weak/invalid RSA keys.
- RSA/SHA-256 verification over the documented canonical payload.
- Bounded APK digest verification using SHA-256.

Manifest parser tests and debug build passed in GitHub Actions run `52654741250` (source commit `a0dd5cf37dfa7a20d66577feb73a61d81d70be0e`).

### 3. Add authenticated update discovery and APK staging — 15/20

Added:
- `WorldLabUpdateChecker.java`: official GitHub latest-release discovery, bounded manifest fetch, strict HTTPS/redirect host policy, exact manifest asset validation, repository/path consistency and signed manifest verification.
- `WorldLabUpdateInstaller.java`: bounded private APK download, cancellation/progress callback contract, SHA-256 verification, APK package/version checks, pinned signer fingerprint check and comparison with the installed game's signer. It re-verifies the staged APK immediately before PackageInstaller hand-off.
- Signer fingerprint normalization and first-install APK signer verification.

URL policy and manifest tests passed in CI run `52655370623` (source commit `59f38f6e03f5bc68c70a1241a351592dcd41f5a2`). The downloader, APK package/version checks, first-install signer pin, installed-signer continuity check and final staged-file re-verification have since been added. The latest integration build passed; the remaining points are withheld because no real published release or device update has been exercised.

### 4. Adapt the dashboard and Android installation flow — 10/15

Updated `MainActivity.java` with a World Lab installer dashboard, installed-version status, bundled first-install action, signed-update check action, verified update download/install action and safe user-facing status.

Added post-install verification in `InstallStatusReceiver.java`. Android's PackageInstaller callback now carries the expected package, version and signer; the receiver distinguishes the user-confirmation stage from success and checks the actually installed package/version/signer before reporting post-install verification.

Added non-secret update configuration in `installer/app/src/main/res/values/world_lab_update_config.xml` and the Android `INTERNET` permission with cleartext traffic disabled.

Not yet complete: cancellation is not wired to a dashboard control; retained-update recovery/process-death handling and full diagnostic export remain outstanding. The bundled APK path now fails closed unless its signer matches the owner-authorised Syntax APK-signing certificate.

### 5. Update template and trust documentation — 5/15

Included the already-prepared World Lab manifest specification and release/update template in the isolated working branch. Updated both to reflect the owner's prior explicit authorisation to reuse the existing Syntax APK-signing key and separate Syntax manifest-publisher key for World Lab. The two keys remain separate trust roles; no private key or secret value was accessed or copied.

The actual World Lab production release workflow has not yet been adapted. It still needs to build/sign the game APK with the owner-authorised APK signer, generate/sign the World Lab manifest, verify the matched artifact pair and remain approval-gated.

### 6. Tests and build evidence — 10/10

Added `WorldLabUpdateManifestTest.java` and `WorldLabUpdateCheckerTest.java` covering valid and invalid manifests, signature/tampering, package/channel/key identity, unsafe URLs/redirect hosts, mismatched API/release repository paths, weak keys, fractional version codes, APK digest and signer fingerprint normalization.

- CI run `52654741250`: passed `testDebugUnitTest` and `assembleDebug` for the manifest verifier.
- CI run `52655370623`: passed `testDebugUnitTest` and `assembleDebug` for manifest and update-checker policy tests.
- CI run `52656679825` passed `testDebugUnitTest` and `assembleDebug` on source commit `8f80c35e8e02b2fc95a8409e126255c53656366f` after the downloader, dashboard, receiver and manifest permission changes. The latest branch-head update after that run only updated the sprint evidence document.

### 7. Read-back and record — 10/10

The new adaptation branch, core source files, test files, Gradle configuration, workflow, update configuration, manifest permission, template/spec and sprint record have been read back. Exact branch-head commit and the latest successful integration run have been verified.

## Current progress

**80/100 = 80%**

| Work item | Completed |
|---|---:|
| Project/installer discovery and gap audit | 10/10 |
| Signed-manifest verifier | 20/20 |
| Release discovery/download/APK signer continuity | 15/20 |
| Dashboard, PackageInstaller hand-off and recovery | 10/15 |
| Release workflow/template integration | 5/15 |
| Regression tests/build verification | 10/10 |
| Read-back evidence and final record | 10/10 |
| **Total** | **80/100** |

Only newly completed work is counted. Previously finished planning, source inspection, template preparation, chair-world implementation and the prior CI installer build are excluded.

## Current blockers

1. **Production game package identity:** the existing Generation One export preset uses `org.worldlab.aisim`, but it has not been frozen as the production identity. Remote update checking is intentionally disabled by leaving `world_lab_update_game_package` empty until that identity is approved.
2. **Release signing:** the current Generation One CI game APK is a debug build. The new installer pins the owner-authorised Syntax APK-signing certificate and will reject an APK signed with a different/debug certificate. The World Lab release workflow must build the game APK with the authorised signing identity before the first-install installer can accept it.
3. **Release workflow:** no World Lab signed APK/manifest release pipeline has been implemented or run yet. The existing Syntax private keys/secrets were not accessed or copied. The owner-authorised keys must be supplied through secure World Lab repository secret configuration, never source or chat.
4. **Full update lifecycle:** cancellation UI, retained-update recovery after process death, save-preservation regression tests and physical-device install/update tests remain outstanding.

## Security and approval boundaries

- The owner previously authorised reuse of the existing Syntax signing keys for this World Lab purpose. No key material, private key, password or Actions secret was accessed, copied, printed or changed.
- The Android APK signing key and manifest-publisher key remain separate trust roles.
- Do not embed secrets in source, logs, templates or artifacts.
- Do not generate or rotate keys, sign production APKs/manifests, publish a release, deploy or install on the owner's device without the applicable approval.
- Android's normal user confirmation remains mandatory.
- Preserve world saves outside installer staging/cache and do not delete user data during update recovery.

## Evidence and non-claims

- Existing World Lab CI run: `52652646750`, success, prior source commit `99239f494d1d8dae07d8e8383bc1ac349bae9ab6`; excluded from this sprint score.
- New manifest CI run: `52654741250`, success.
- New manifest/checker CI run: `52655370623`, success.
- Latest integration CI run: `52656679825`, success; `testDebugUnitTest` and `assembleDebug` passed on source commit `8f80c35e8e02b2fc95a8409e126255c53656366f`.
- No production-signed World Lab game APK or signed update manifest has been generated.
- No release has been published.
- No physical-device installation or in-place update test has been performed in this sprint.
- Syntax repository has not been modified.

## Sprint outcome

**Status: In progress — 80/100.** The World Lab manifest verifier, update discovery, download/signer validation, installer dashboard and PackageInstaller/post-install verification path have been added. The release signing workflow, final integration build, cancellation/recovery and device acceptance remain. Do not treat the installer prerequisite as complete, and do not start the next Generation One playable-world sprint or Master Roadmap review on this partial result.
