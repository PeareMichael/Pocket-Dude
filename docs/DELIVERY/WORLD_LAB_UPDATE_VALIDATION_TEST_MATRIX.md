# World Lab Signed Update Validation Test Matrix

Status: test design; tests have not yet been implemented or executed.
Related contract: WORLD_LAB_SIGNED_UPDATE_MANIFEST_SPEC.md

## Test objectives

Prove that an update is accepted only when the manifest, publisher signature, release channel, package identity, version policy, download origin, APK hash, APK package metadata and APK signing certificate all match trusted policy.

The implementation must fail closed for malformed, ambiguous, stale, tampered or incompatible inputs.

## Manifest parsing tests

- Accept a valid UTF-8 manifest containing exactly the specified fields.
- Reject missing required fields.
- Reject unknown fields.
- Reject duplicate JSON keys rather than silently accepting first/last value.
- Reject invalid UTF-8, malformed JSON, trailing unexpected data and unsupported schema versions.
- Reject wrong JSON types, nulls, empty strings and whitespace-only values.
- Reject invalid package names, channel names, key IDs, version codes and version names.
- Reject non-positive, overflowed or out-of-range version codes.
- Reject malformed SHA-256 values and non-canonical encodings.
- Reject malformed URLs, non-HTTPS URLs, user-info URLs, fragments where disallowed, unexpected ports and unapproved origins/paths.

## Canonical signature tests

- Accept a valid RSA/SHA-256 signature over the exact canonical payload.
- Reject a signature over pretty-printed JSON instead of the canonical payload.
- Reject altered field values, altered field order, CRLF substitution, extra newline, omitted newline rules or changed UTF-8 bytes.
- Reject invalid Base64 and malformed signature lengths.
- Reject unknown key IDs and keys below the minimum strength.
- Reject signatures verified against an unpinned or unauthenticated public key.
- Verify key rotation using an explicit trusted-key transition policy before enabling rotation.

## Policy and compatibility tests

- Accept the configured package ID and channel.
- Reject a different package ID or channel.
- Accept a strictly newer permitted version code.
- Reject equal, lower, rollback, overflowed and policy-prohibited version codes.
- Reject an update when installed signing certificate differs from the trusted APK signer.
- Reject an APK whose embedded package ID/version differs from the signed manifest.
- Reject a URL outside the configured origin/path allow-list.
- Reject unsafe redirects and redirects that leave the allow-list.
- Enforce configured download size, timeout and retry limits.

## Download and integrity tests

- Accept an APK whose SHA-256 matches the signed manifest.
- Reject a one-byte alteration.
- Reject truncated, oversized, empty and substituted files.
- Recompute hash after download completion and immediately before install handoff.
- Ensure temporary/partial downloads cannot be mistaken for complete artifacts.
- Ensure cancellation and retry do not reuse stale or unverified state.

## Installer policy tests

- A valid update reaches a ready-for-user-confirmation state.
- Invalid or unverified artifacts never reach the Android package-installer handoff.
- The user can cancel installation.
- Android's normal package installer handles confirmation; no silent install or bypass.
- Installer activity/process death can recover safely without skipping validation.
- Repeated taps cannot trigger duplicate concurrent installation sessions.
- Installation failure preserves the currently installed app and usable saved data.
- After installation, verify the installed package/version/signer before reporting success.
- If post-install verification fails, report an indeterminate/failed outcome accurately; do not claim success.

## Saved-data and migration tests

- Existing user data remains outside the replaceable APK payload.
- Upgrade with no schema change preserves data byte-for-byte or semantically equivalently.
- Each migration is versioned, deterministic, and idempotent or safely checkpointed.
- Backup/restore is tested before destructive migration.
- Interrupted migration can resume or restore from backup.
- Downgrade/rollback policy is explicit; incompatible downgrade must not corrupt data.
- Unknown future data schema is preserved and not destructively rewritten by an older app.
- Migration failures produce actionable diagnostics without exposing private user content.

## Diagnostics and observability tests

- Each failure maps to a stable, user-safe error category and actionable recovery guidance.
- Logs include state, non-secret error code, app version and correlation identifier.
- Logs never include private keys, passwords, tokens, complete secret-bearing URLs, or unnecessary personal data.
- Diagnostic export is opt-in and reviewed for sensitive data.
- Network, storage, signature, package-installer and migration failures are distinguishable.

## Test execution gates

- Unit tests for parser, canonicalization, signature verification, policy and state machine.
- Integration tests with generated test-only keys and test APKs.
- Negative/security tests for tampering, malformed input and rollback.
- Android instrumentation tests on supported API levels.
- Physical-device installation and in-place update tests across the declared support range.
- Regression suite after every fix.
- CI evidence must include exact commit, toolchain, test command, exit status and retained logs.

## Test-key policy

Use disposable test-only keys for automated tests. Never place production private keys in fixtures, source, test reports or CI logs. Production key custody and release signing are separate from test signing.

## Current evidence status

This document defines intended coverage only. No World Lab implementation tests, CI run, APK build, signing operation, install, or device update has been performed by this specification.
