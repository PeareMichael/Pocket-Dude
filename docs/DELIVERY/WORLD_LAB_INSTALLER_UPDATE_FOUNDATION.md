# World Lab: AI Sim — Installer and Update Foundation

**Status:** Prerequisite in progress; source audit started. No installer code has been copied into World Lab and no signing key has been accessed or used.
**Source:** `PeareMichael/Syntax`, installer branch `feature/installer-full-ui-milestone`, observed head `b5a5f990b38d0d30a2abd3d17a523e3fb6159ed2`.
**Target:** `PeareMichael/Pocket-Dude` (World Lab: AI Sim), isolated branch `prereq/worldlab-installer-update-foundation`.

## Goal

Reuse and adapt the Syntax installer and update-template foundations for World Lab before the Master Roadmap review and Generation One playable sprint. Preserve Syntax unchanged. The World Lab delivery path must support verified APK delivery and genuine in-place updates across generations.

## Source audit — verified from GitHub

The Syntax source contains:
- Native Android installer/update dashboard in `InstallerActivity.java`.
- Update discovery/checking, signed manifest parsing and validation, APK download, SHA-256 verification, package/version checks, signer continuity checks and Android package-installer hand-off.
- `BrowserUpdateManifest.java`, `BrowserUpdateInstaller.java`, `BrowserUpdateChecker.java` and supporting result/state classes.
- JVM tests for manifest parsing, update checking and installer policy.
- `docs/UPDATE_MANIFEST_SPEC.md`, `docs/UPDATE_SYSTEM.md` and `docs/SIGNING_AND_KEY_CUSTODY.md`.
- A GitHub Actions personal-release workflow that validates signing configuration and produces a signed APK plus signed update-manifest artifact without publishing a GitHub release.

Source review confirms the Syntax Android package ID is `com.pearemichael.syntax`; its Android release signing identity and updater-manifest publisher trust key are distinct cryptographic roles.

## Important compatibility finding

World Lab's current main branch is a Godot project, not a native Android Java application. The Syntax `InstallerActivity` and Android app shell therefore cannot be copied verbatim into the Godot project and assumed to work. Reuse the protocol, verification rules, release-template workflow and relevant platform-independent logic; adapt the Android hand-off as a carefully bounded native integration or a separate companion installer if that proves the cleanest supported design. Do not introduce an unnecessary second app or a large new runtime without evidence.

The current World Lab main branch also records an earlier top-down camera direction, while the owner's later accepted Generation One direction is first-person only with no visible avatar and no AI people. The Master Roadmap preparation must reconcile this newer decision before production implementation.

## Signing and key custody

The owner explicitly authorised investigating reuse of existing Syntax signing keys. This is not evidence that the private key material is accessible to this session: GitHub repository APIs do not expose Actions secret values, and no secret values have been read.

Do not copy private keys, passwords, recovery codes or secret values into World Lab, chat, commits, artifacts or logs. Do not assume that the Android APK signing key and update-manifest publisher key are interchangeable; they are separate trust roles.

Technical recommendation for approval at implementation: give World Lab its own stable Android application ID and dedicated APK signing identity, and its own updater publisher trust identity. Reusing one private key across unrelated applications expands compromise impact and couples their release security. Reuse the proven signing workflow and manifest template, not necessarily the same private key bytes. If the owner still prefers cross-project key reuse after reviewing this risk, document the exact scope and safeguards before any signing operation. No key generation, rotation, export, custody change, signing, build, release publication or installation is performed by this prerequisite record.

## World Lab adaptation requirements

- Freeze a World Lab application ID distinct from Syntax before the first signed APK.
- Define monotonically increasing version codes and human-readable version names.
- Define a strict, versioned update manifest with package identity, version, HTTPS asset URL, SHA-256 digest and a pinned publisher signature.
- Restrict manifest and APK origins; reject malformed metadata, unexpected redirects, wrong package IDs, downgrade candidates, digest/signature failures and signer mismatches.
- Preserve Android's normal package-installer confirmation. Never promise silent installation or bypass Android permissions.
- Stage downloads privately; verify before hand-off; clean temporary files safely.
- Preserve user/world saves across compatible updates; version and migrate persisted world data separately from the APK package.
- Report distinct states: discovered, downloaded, verified, handed off, installed and post-install verified.
- Include retry/cancel/recovery, process-death handling, storage checks and secret-free diagnostics.
- Keep release automation manual/approval-gated until the owner explicitly authorises a release action.
- Test manifest, cryptographic verification, package/version/signer policy, interruption/retry, install cancellation, upgrade-over-existing-install and save-data preservation.
- Integrate the process with WL Dev, generation acceptance evidence and regression testing.

## Dependency order

1. Complete source and signing-configuration audit.
2. Agree World Lab app identity and per-project signing/trust boundaries.
3. Design the engine-compatible delivery integration and update template.
4. Port/adapt implementation and tests on this isolated branch.
5. Verify CI build and update-policy tests; do not claim physical-device acceptance without device evidence.
6. Complete the Master Roadmap review, reconciling first-person Generation One.
7. Start the bounded Generation One playable sprint only after the delivery foundation is sufficiently ready.

## Current evidence and limitations

- Syntax repository and installer branch were located and read.
- World Lab prerequisite branch was created from `main`.
- No World Lab files have yet been committed on this branch.
- No Syntax source files have yet been copied or modified.
- No signing secret or private key has been accessed.
- No APK build, signing, release publication, installation or physical-device update test has been run as part of this work.
