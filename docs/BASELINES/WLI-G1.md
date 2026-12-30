# WLI-G1 — World Lab Installer Baseline

**Identifier:** `WLI-G1`  
**Name:** World Lab Installer, Generation 1 baseline  
**Baseline source commit:** `ef2f6913ae0cd7a254fbbc3aebe586b908c24ebf`  
**Baseline recorded:** 2026-12-30  
**Status:** CI-verified installer build baseline; physical-device and in-place update acceptance remain outstanding.

## Purpose

Record the first reusable World Lab installer baseline. The installer and update system are shared infrastructure: later generations extend and maintain this implementation rather than creating a separate installer for each generation.

## Included scope

- Native Android installer application and its build/test path.
- Bundled installer package containing the exact Generation Two game APK.
- APK integrity/checksum handling and the current update/install hand-off implementation.
- World Lab-specific package and signing configuration.
- Automated installer security/unit validation and CI artifact production.

The implementation and workflow are the source of truth for exact behaviour; this document does not imply that every planned updater capability is complete.

## Verified evidence at baseline

### Native installer validation

GitHub Actions run `52752952214` completed successfully. The workflow passed keystore-backed manifest signer/script validation, update-security tests and installer APK build. Artifact `world-lab-installer-debug-apk` was uploaded (artifact ID `18242426291`).

### Bundled Generation Two installer

GitHub Actions run `52752952300` completed successfully at source commit `ef2f6913ae0cd7a254fbbc3aebe586b908c24ebf`. It passed the interaction and scene checks, exported the game APK, bundled it, tested and built the single installer APK, and uploaded both installer and standalone game APK artifacts.

- Bundled installer artifact: `world-lab-generation-two-installer-apk` (artifact ID `18242576054`).
- Standalone game artifact: `world-lab-generation-two-debug-apk` (artifact ID `18241802086`).

These are CI build artifacts, not a published release. A successful CI build does not prove installation or update success on the owner's phone.

## Signing and security boundaries

- Use only World Lab's existing signing identity and configured World Lab secrets.
- Never use, copy, replace or modify Syntax signing keys for World Lab.
- Never expose private key material, passwords or secret values in source, logs, chat or artifacts.
- Fail closed on missing or mismatched signing material.
- Keep the installed app's signing identity and package identity stable across updates.
- Preserve user data; installation/update operations must not silently wipe application data.

## Acceptance still outstanding

1. Owner installs the installer on the target Android device.
2. Verify the installer detects and installs the intended World Lab package.
3. Verify an update over an existing compatible installation, rather than only a fresh install.
4. Verify app data/settings remain intact after update.
5. Record device model, Android version, package/version codes, signer continuity, test result and any recovery behaviour.
6. Confirm the published release path separately; CI artifact upload is not publication.

## Evolution

- `WLI-G1`: first recorded reusable installer baseline.
- `WLI-G2` and later: accepted snapshots of the same shared installer/update infrastructure as it evolves to support later World Lab generations.

A new generation must not fork or duplicate the installer. Changes should preserve backward compatibility where required, include migration/recovery tests and be recorded in the next baseline review.
