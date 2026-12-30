# World Lab: AI Sim — Installer and Update Foundation

**Status:** Installer/update design foundation prepared; implementation is planned alongside World Lab application development. No installer code has yet been implemented in World Lab and no signing key has been accessed or used. No installer code has been copied into World Lab and no signing key has been accessed or used.
**Source:** `PeareMichael/Syntax`, installer branch `feature/installer-full-ui-milestone`, observed head `b5a5f990b38d0d30a2abd3d17a523e3fb6159ed2`.
**Target:** `PeareMichael/Pocket-Dude` (World Lab: AI Sim), isolated branch `prereq/worldlab-installer-update-foundation`.

## Goal

Reuse and adapt the Syntax installer and update-template foundations for World Lab while building the application. Preserve Syntax unchanged. Installer implementation is not a separate blocker to beginning Generation One once WL-0 readiness passes. The World Lab delivery path must support verified APK delivery and genuine in-place updates across generations.

## Source audit — verified from GitHub

The Syntax source contains:
- Native Android installer/update dashboard in `InstallerActivity.java`.
- Update discovery/checking, signed manifest parsing and validation, APK download, SHA-256 verification, package/version checks, signer continuity checks and Android package-installer hand-off.
- `BrowserUpdateManifest.java`, `BrowserUpdateInstaller.java`, `BrowserUpdateChecker.java` and supporting result/state classes.
- JVM tests for manifest parsing, update checking and installer policy.
- `docs/UPDATE_MANIFEST_SPEC.md`, `docs/UPDATE_SYSTEM.md` and `docs/SIGNING_AND_KEY_CUSTODY.md`.
- A GitHub Actions personal-release workflow that validates signing configuration and produces a signed APK plus signed update-manifest artifact without publishing a GitHub release.

The manifest verifier is deliberately strict and fail-closed: it rejects unsupported fields, validates positive version codes, package identity, version-name syntax, SHA-256 format, HTTPS release origin/path, RSA public-key strength and the SHA256withRSA signature; the downloaded APK is separately size-limited and digest-checked. The installer then checks package and signing-certificate continuity before handing the verified APK to Android's user-confirmed package installer.

Syntax-specific values and paths must not be carried over unchanged: its package ID is `com.pearemichael.syntax`, and its manifest URL validator is hard-coded to the Syntax release path.

## Corrected World Lab platform finding

The previous draft incorrectly described World Lab `main` as a Godot project. Repository read-back shows:
- `main` is currently the planning/records baseline; its README says no production engine has been selected.
- `docs/MASTER_TECHNICAL_ARCHITECTURE.md` explicitly states that no engine is selected.
- `stage0/godot-feasibility-prototype` is a separate, disposable Godot experiment. Its `project.godot` and `export_presets.cfg` confirm Android export presets, but the branch and README explicitly state that this is feasibility evidence only and does not select Godot for production.
- The prototype presets use temporary feasibility package IDs `org.worldlab.aisim.feasibility.compat` and `org.worldlab.aisim.feasibility.mobile`. These are not approved production application IDs and must not be reused as release identity without an explicit decision.
- The production Android build/export integration therefore cannot yet be selected or implemented safely. A Godot-specific Android plugin/bridge, a native Android shell, or another engine-specific adapter would be premature before the engine gate is resolved.

The installer protocol, manifest contract, cryptographic policy, release evidence requirements and generic CI security pattern can be prepared independently of the production engine. The native in-app installer/update UI and engine-specific APK build workflow may now be planned against the approved Godot 4.8 engine. Production signing and release configuration still require a stable application identity and an approved World Lab signing/trust strategy.

## Product-direction reconciliation

The older repository README and feasibility notes describe top-down 3D. The owner's later accepted Generation One direction is first-person only, with no visible body/avatar/hands and no AI people/agents. The Generation One roadmap and implementation documents must be reconciled to the latest accepted direction during the planned Master Roadmap review. Installer development proceeds alongside the approved first-person Generation One scope and does not delay the start of production implementation after WL-0 readiness.

## Signing and key custody

The owner explicitly authorised investigating/reusing existing Syntax signing keys. This is not evidence that private key material is accessible to this session: GitHub repository APIs do not expose Actions secret values, and no secret values have been read.

The Syntax `docs/SIGNING_AND_KEY_CUSTODY.md` and release workflow document the Syntax development signing identity as project-specific and distinguish Android APK signing from updater-manifest publisher signing. The source policy says the Syntax identity is for Syntax and must not be reused as another project's signing identity. The owner's later explicit authorisation is acknowledged, but the safer engineering recommendation remains to create World Lab-specific identities rather than couple two unrelated apps' release trust or expand the impact of a compromised key.

Recommended boundary:
- Give World Lab its own stable production Android application ID.
- Use a dedicated World Lab APK signing identity and a separate World Lab update-manifest publisher key.
- Reuse the tested Syntax workflow structure, verification steps and manifest protocol, not the Syntax private-key material.
- Keep all secrets in GitHub Actions secret storage or another approved secret manager; never put them in chat, source, commits, logs or artifacts.

No key generation, export, copying, custody change, signing, build, release publication or installation is performed by this prerequisite record. Before a production release, the application ID and signing identity must be approved and frozen. No signing operation is inferred from the earlier general authorisation.

## World Lab adaptation requirements

- Freeze a World Lab production application ID distinct from Syntax and from the temporary feasibility IDs.
- Define monotonically increasing version codes and human-readable version names.
- Define a strict, versioned update manifest with package identity, version, HTTPS asset URL, SHA-256 digest and a pinned publisher signature.
- Restrict manifest and APK origins to the official World Lab release location; reject malformed metadata, unexpected redirects, wrong package IDs, downgrade candidates, digest/signature failures and signer mismatches.
- Preserve Android's normal package-installer confirmation. Never promise silent installation or bypass Android permissions.
- Stage downloads privately; verify before hand-off; clean temporary files safely.
- Preserve user/world saves across compatible updates; version and migrate persisted world data separately from the APK package.
- Report distinct states: discovered, downloaded, verified, handed off, installed and post-install verified.
- Include retry/cancel/recovery, process-death handling, storage checks and secret-free diagnostics.
- Keep release automation manual/approval-gated until the owner explicitly authorises a release action.
- Test manifest, cryptographic verification, package/version/signer policy, interruption/retry, install cancellation, upgrade-over-existing-install and save-data preservation.
- Integrate the process with WL Dev, generation acceptance evidence and regression testing.

## Dependency order

1. Complete source and signing-configuration audit without accessing secret values.
2. Prepare the engine-independent manifest contract, trust model, release evidence format and CI security template.
3. Complete the production engine/platform decision through the existing World Lab readiness gate.
4. Confirm the stable production application ID and World Lab signing/trust boundary before the first signed release.
5. Implement the engine-compatible native installer/update hand-off and production APK build workflow.
6. Run automated policy tests and CI verification; do not claim physical-device acceptance without device evidence.
7. Complete the Master Roadmap reconciliation and confirm Generation One acceptance criteria.
8. Once WL-0 readiness passes, build Generation One while implementing the installer/update system alongside it.
9. Verify first installation and genuine in-place update/save preservation before declaring delivery/update capability complete.

## Current evidence and limitations

- Syntax repository and installer branch were located and read.
- Syntax manifest verifier and release workflow were read; no secret values were accessed.
- World Lab prerequisite branch was created from `main`.
- This file is committed on the prerequisite branch; no production code has been copied.
- World Lab `main` is not a Godot app project. A separate Godot feasibility branch exists but does not establish the production engine.
- No production application ID or signing identity has been approved.
- No signing secret or private key has been accessed.
- No APK build, signing, release publication, installation or physical-device update test has been run as part of this work.


## Owner-approved Syntax UI and update-template reuse — 2026-12-30

The owner explicitly approved adapting the Syntax installer dashboard UI and update template for World Lab, in addition to reusing the installer/update implementation. The source UI audit and target integration design are recorded in `docs/DELIVERY/WORLD_LAB_INSTALLER_UI_ADAPTATION.md`; the World Lab-specific per-release template is `docs/templates/WORLD_LAB_UPDATE_TEMPLATE.md`.

The Syntax dashboard is a native Android Activity. World Lab's approved initial production engine is Godot 4.8, so the intended first integration is a native World Lab installer Activity behind a narrow Android/Godot bridge, not a GDScript reimplementation of APK trust or PackageInstaller logic. The dashboard can be opened independently of the running 3D scene.

This checkpoint records source inspection and design/template preparation only. It does not claim that World Lab installer code has been ported, compiled, connected to Godot, built, signed, installed or device-tested. Syntax remains unchanged. See the progress tracker for exact commits and verification boundary.
