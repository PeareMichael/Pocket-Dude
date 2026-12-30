# World Lab Installer + Movement Baseline Candidate

**Status:** CI-verified candidate baseline — pending owner-device acceptance and explicit baseline promotion.  
**Prepared:** 2026-12-30  
**Purpose:** Establish one reproducible working baseline for the repaired World Lab Installer (WLI), its compatible signed combined-update template, and the WLS movement-control correction.

## Included baseline components

| Component | Candidate version | Package | Notes |
|---|---:|---|---|
| World Lab Simulation (WLS) | 0.2.2 / versionCode 4 | `org.worldlab.aisim` | Android touch movement/look correction; desktop WASD + mouse retained; chair interaction retained. |
| World Lab Installer (WLI) | 0.2.3 / versionCode 5 | `org.worldlab.aisim.installer` | Installer candidate with PackageInstaller stream closure before commit and verified install callback handling. |
| Combined update template | Schema v2 | WLS + WLI | Exactly two signed artifacts; package IDs, version codes/names, APK SHA-256, signer fingerprint, official release asset URLs and manifest signature verified. |

## Installation and recovery invariants

1. Close APK input/output streams before calling `PackageInstaller.Session.commit()`.
2. Keep the PackageInstaller session alive through commit; abandon a session if staging/commit setup fails.
3. Do not advance the persisted combined-update queue until Android reports success and the installed package version is independently read back and verified.
4. Reject stale, duplicate, out-of-order or mismatched install callbacks.
5. On a component failure, retain a recoverable queue/staging state and report the failure; do not claim the combined update completed.
6. Do not delete staged APKs while Android may still be consuming them.
7. Verify each artifact's package ID, version progression, SHA-256, and pinned signing certificate before staging it.
8. Preserve user app data and the existing World Lab release signing identity.

## Movement behavior

- Android: left-side touch drag controls movement; right-side touch drag controls looking.
- Desktop: WASD movement and mouse look remain available.
- Chair interaction remains available through the on-screen interaction control.
- Existing movement speed remains 3.8.
- Regression test exercises simulated Android touch press/drag/release events, platform-specific instructions, overlay touch pass-through, and chair sit/stand.

## Signing identity

The existing World Lab Android release signing identity is retained. Public certificate SHA-256 fingerprint:

`fffd658983c2149b881b69cd065324ef263664794d33c356ab1f56536876dfad`

Alias reference: `worldlabrelease`. Keystore filename reference: `worldlab-release.keystore`.

Secrets and keystore material must remain in GitHub Secrets/secure build environment; never commit them or include them in the downloadable bundle.

## Candidate build workflow

`.github/workflows/worldlab-installer-movement-recovery-candidate.yml`

The workflow is candidate-only. It builds and signs WLS and WLI, embeds the WLS APK in WLI, creates a schema-v2 signed manifest, runs regression/unit checks, and uploads a seven-day CI artifact. It does not publish a GitHub release, create a tag, merge, deploy, or install on an owner's device.

## Required bootstrap when upgrading from the previous installer

This candidate implements strict combined-manifest schema v2. It does not accept the earlier schema-v1 manifest format. Therefore, if the currently installed WLI predates schema-v2 support, it cannot use the combined updater to install this candidate: install the bundled `world-lab-generation-two-installer.apk` once through Android's normal APK installation confirmation first. This is an in-place update of package `org.worldlab.aisim.installer`, signed with the same pinned World Lab certificate; do not uninstall the existing installer or clear its data. After that bootstrap update is installed, the schema-v2 combined updater can handle subsequent WLI + WLS updates. The currently installed WLI version on the owner's phone has not yet been confirmed, so this bootstrap requirement must be checked during owner-device acceptance.

## Acceptance gates before promotion

- [x] CI build succeeds (run 52820180799; source `bf549d1bdc17b94acc563b7b62a2859f7e9e16ab`).
- [x] WLS touch/movement and chair-interaction regression tests pass in Godot 4.8 headless CI.
- [x] WLI Gradle unit tests pass (`testDebugUnitTest`); signed schema-v2 manifest generation and structural validation pass.
- [x] Both APKs pass Android package/signature verification and match the pinned original certificate fingerprint.
- [x] Candidate bundle contains WLS APK, WLI APK, signed update manifest, checksums, package metadata and signature verification reports.
- [ ] The exact WLI APK is confirmed compatible with the currently installed WLI package/version.
- [ ] Owner-device test confirms update detection, installation, correct movement controls, and preservation of WLS data.
- [ ] Owner explicitly approves promotion of this candidate to the accepted master baseline.

Until all acceptance gates pass, treat this document as a candidate baseline record, not a claim of a released or phone-verified baseline.
