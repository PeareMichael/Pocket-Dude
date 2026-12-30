# World Lab — Master Update / Android Release Template

> Copy this document for each World Lab app update, installer change or release candidate. Replace every bracketed field. Keep all security, compatibility, verification and approval sections. Mark genuinely inapplicable items with a reason; never convert missing evidence into a pass.

## Identity and scope

- Change/release name: [name]
- Issue/PR/change reference: [link or reference]
- Source repository and branch: [repository/branch]
- Exact base commit SHA: [SHA]
- Candidate source commit SHA: [SHA]
- Current installed baseline: [versionCode, versionName, tag, source SHA]
- Candidate version: [versionCode, versionName, channel]
- Change owner: [owner]
- Status: [proposed / approved for implementation / implemented / tested / signed / published / installed / accepted]

### Objective
[User-visible outcome and reason.]

### Included
- [item]

### Explicitly excluded
- [item]

## Product and platform identity

- Product: World Lab: AI Sim
- Production engine and exact version: [approved engine/toolchain]
- Android application ID: [frozen World Lab application ID]
- minSdk / targetSdk / compileSdk: [values]
- Android Gradle Plugin / JDK / build-tools: [pinned versions]
- Supported Android/device matrix: [matrix]
- Release channel: [internal / beta / stable]
- Version-code policy: [monotonic rule]
- World Lab APK signer identity reference: [public certificate fingerprint/key ID; no secret]
- World Lab manifest publisher key ID: [key ID]
- Manifest schema version: [version]

Owner-approved signing decision (2026-12-30): reuse the existing Syntax Android APK signing identity and Syntax update-manifest publisher key for World Lab, after CI verifies that the exact existing key material is accessible and matches the pinned certificate/public-key fingerprints. Never expose private key material. Do not use Syntax's application ID, release URL, or package identity; World Lab package identity, manifest endpoints and release assets remain World Lab-specific. Do not use temporary feasibility package IDs as production identity.

## Compatibility and data impact

- Godot project/runtime compatibility: [details]
- Android package/signature continuity: [details]
- Save-data schema before/after: [versions]
- Migration required: [no / details]
- Backup/restore strategy: [details]
- World/save/settings preservation tests: [evidence]
- Installer/update cache separation: [details]
- Rollback compatibility and constraints: [details]
- Previous known-good artifact: [exact identity]

## Architecture and implementation

- Affected modules/files: [paths]
- Syntax components adapted: [components and source revision]
- World Lab-specific changes: [details]
- Android/Godot bridge contract: [operations/events]
- New dependencies: [why needed, pinned versions and licences]
- State transitions: [before → after]
- Failure, cancellation and process-death behaviour: [details]
- Diagnostics and recovery: [details]
- Resource/performance implications: [details]

## Security and privacy review

- Untrusted inputs and threat cases: [list]
- Manifest HTTPS origin/redirect policy: [details]
- Package ID, channel and version validation: [details]
- Manifest signature algorithm and pinned key ID: [details]
- APK SHA-256 and source of expected digest: [details]
- APK package/version metadata validation: [details]
- APK signing-certificate continuity: [public fingerprint reference]
- Android permissions, exported components and FileProvider paths: [review]
- Secret storage reference (never secret values): [details]
- User-data/privacy implications: [details]
- Fail-closed cases: [list]
- Security decision/reviewer: [reference]

Never paste keystore bytes, passwords, private keys, tokens or secret values into this record, source, logs or artifacts.

## Test plan and evidence

| Requirement | Test/command | Exact source SHA | Run/artifact | Result | Limitation |
|---|---|---|---|---|---|
| [requirement] | [test] | [SHA] | [URL/ID] | [pass/fail/not run] | [detail] |

Minimum relevant checks:
- [ ] Static/source validation and dependency/licence review.
- [ ] Manifest schema, duplicate-field, type and canonicalisation tests.
- [ ] Publisher signature and key-policy positive/negative tests.
- [ ] APK digest, package, version and signer positive/negative tests.
- [ ] Downgrade, wrong-channel, invalid-origin and redirect rejection.
- [ ] Download interruption, cancellation, retry, low-storage and process-death tests.
- [ ] Android instrumentation tests for dashboard, state transitions and installer handoff.
- [ ] Clean Godot Android export/build and APK metadata verification.
- [ ] Save preservation, migration, backup/restore and rollback tests.
- [ ] Exact logs/artifacts inspected; checksums and toolchain recorded.
- [ ] Physical-device first-install and in-place-update tests, if a device is available.

Skipped tests are not passed. Distinguish product failure from unavailable infrastructure. CI export is not physical-device acceptance.

## Release pipeline

- Workflow path and trigger: [path/trigger]
- Protected branch/environment: [details]
- Exact source SHA and run ID: [details]
- Toolchain versions: [details]
- Quality/test results: [results]
- APK artifact name, size and SHA-256: [details]
- APK package/version/signer verification: [details]
- Signed manifest artifact and key ID: [details]
- Staged download/read-back verification: [details]
- Previous release retained: [details]
- Rollback target and procedure: [details]

Production signing, publication and deployment remain subject to their separate explicit approval gates. This template does not grant those approvals.

## Installation and device acceptance

- Installer UI version/source: [details]
- Installer handoff: Android system package installer
- User confirmation required: yes
- Device model / Android version: [only if owner supplies]
- Installed prior version and signer: [evidence]
- Candidate version and signer: [evidence]
- First install result: [evidence]
- In-place update result: [evidence]
- Save/world preservation: [evidence]
- Post-install package/version/signer verification: [evidence]
- Recovery/failure behaviour: [evidence]
- Owner acceptance and date: [exact record]

If no physical-device test occurred, state: **Not performed — no owner-device acceptance claimed.**

## Rollback and recovery

- Trigger conditions: [list]
- Previous known-good APK and manifest: [exact identities]
- Save-schema compatibility: [details]
- Recovery steps: [steps]
- Backup/restore and rollback tests: [evidence]
- User-visible error and support guidance: [details]

## Approval gates

| Action | Required authority | Status/evidence |
|---|---|---|
| Source implementation | Active milestone approval | [status] |
| CI build/test | Existing project policy | [status] |
| Production APK signing | Explicit owner-approved gate | [status] |
| Manifest signing | Explicit owner-approved gate | [status] |
| Publication | Separate release approval | [status] |
| Deployment/distribution | Separate explicit approval | [status] |
| Owner-device installation | Owner action | [status] |
| Final acceptance | Owner | [status] |

## Completion report

- Verified outcome: [facts]
- Exact source branch/commit: [details]
- Exact APK/manifest artifact: [identities]
- Tests and evidence: [counts/links]
- Known limitations: [list]
- Unresolved risks: [list]
- Follow-up work: [links]
- Final state: [implemented / tested / signed / published / installed / accepted — choose only evidenced states]
