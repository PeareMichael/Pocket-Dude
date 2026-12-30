# World Lab: AI Sim — Signed Android Update Manifest Contract

**Status:** Engine-independent design baseline for review and implementation. This is not a production release configuration.
**Source pattern:** Adapted from the verified Syntax signed-manifest protocol. Per the owner's explicit decision, the existing Syntax update-manifest publisher key is reused as World Lab's pinned manifest-signing key; Syntax package IDs and release URLs remain excluded. No private key values are stored in this specification.

## Purpose

Define a small, strict, fail-closed contract that lets a World Lab Android installation discover a newer APK, authenticate the release metadata, verify the downloaded APK and hand it to Android's normal user-confirmed package installer.

The contract is independent of the game engine. Its Android implementation must be selected only after the production engine/platform decision.

## Manifest format

The initial format is UTF-8 JSON with exactly these fields:

- `schemaVersion`: integer; initially `1`.
- `keyId`: short identifier for the pinned publisher public key.
- `channel`: release channel, initially `stable`; the client must only accept its configured channel.
- `packageName`: exact, frozen World Lab production Android application ID.
- `versionCode`: positive integer, monotonically increasing for that package and channel.
- `versionName`: display version matching a conservative allow-list such as `[A-Za-z0-9][A-Za-z0-9._+-]{0,63}`.
- `apkUrl`: HTTPS URL for the APK release asset.
- `sha256`: 64-character hexadecimal SHA-256 digest of the exact APK bytes.
- `signature`: Base64-encoded RSA/SHA-256 signature over the canonical payload below.

Unknown fields, missing fields, wrong JSON types, duplicate keys, invalid encodings and out-of-range values must be rejected. The client must not silently coerce strings to numbers or accept fractional version codes.

## Canonical signed payload

To avoid JSON key-order and whitespace ambiguity, sign this exact UTF-8 text, with LF line endings and no trailing newline:

```text
schemaVersion
keyId
channel
packageName
versionCode
versionName
apkUrl
sha256
```

Each line contains the corresponding validated value in the order shown. The digest is lowercase hexadecimal. The signature algorithm is `Ed25519`; pin the owner's existing World Lab Ed25519 public key in the installed client. The Android APK certificate is independently pinned using its SHA-256 fingerprint. The publisher public key is pinned in the installed client or a separately authenticated trust store. A public key delivered only by the same unsigned manifest is not trusted.

The Android APK signing certificate is a separate trust role. It must never be substituted for the manifest publisher key. Both must be checked independently.

## Client validation sequence

1. Fetch the manifest only from the configured official World Lab update endpoint over HTTPS.
2. Enforce response size and time limits; reject redirects unless the redirect destination is independently validated against the same strict origin policy.
3. Parse strictly and reject unknown/duplicate fields and malformed values.
4. Require the configured schema version, key ID, channel and exact installed package identity.
5. Verify the manifest signature before trusting its version or APK URL.
6. Reject a version code less than or equal to the installed version; never offer a downgrade through the normal update path.
7. Validate the APK URL against the configured official release host and repository path. Reject user-info, unexpected ports, query strings, fragments, IP-literal hosts and non-HTTPS schemes.
8. Download into app-private staging with bounded size, timeout, cancellation and progress reporting.
9. Calculate SHA-256 over the complete APK and compare it in constant time with the signed manifest digest.
10. Inspect the APK package name and version; require exact package identity and expected version.
11. Verify the APK signing certificate against the World Lab release signer identity already trusted by the installed app.
12. Re-check the staged file and its digest immediately before installer hand-off.
13. Launch Android's standard package installer and leave the final installation decision to the user.
14. After return/relaunch, verify installed package/version/signer and report the result. Do not label installer hand-off as installation success.

Any validation failure must fail closed, retain the current installed application, provide a safe diagnostic and avoid executing or installing the candidate.

## Release-side requirements

- Build from an exact recorded source commit and approved release workflow.
- Run unit tests and package/build verification before signing.
- Use the owner's existing World Lab Android APK signing identity; verify its exact expected certificate fingerprint before signing. Do not use Syntax keys, generate or silently substitute another key.
- Compute the APK SHA-256 from the final signed APK bytes.
- Generate the manifest only after the APK is final.
- Sign the canonical payload with the owner-approved existing Syntax update-manifest publisher key; identify the pinned public key through a stable World Lab configuration key ID.
- Verify the generated signature against the public key pinned by the client.
- Verify the manifest fields, APK package/version/signer and digest as one release acceptance job.
- Upload APK and manifest as a matched pair. A manifest must never point to an asset that is absent or mutable.
- Keep publication manual/approval-gated until release publication is separately authorised.
- Keep private keys and passwords in secret storage only; never emit them in logs, artifacts, source or diagnostics.

## Compatibility, persistence and recovery

- Application ID and Android APK signing identity must remain stable for ordinary in-place updates.
- Version codes must increase monotonically; do not reset them between generations or release channels for the same package.
- World saves must be stored separately from replaceable application binaries.
- Save data requires its own schema version, validation, backup and migration policy. APK update success must not be treated as proof that save migration succeeded.
- A failed or cancelled update must leave the installed version and existing saves usable.
- Retain enough secret-free evidence to distinguish discovered, downloaded, verified, handed-off, installed and post-install-verified states.
- Support retry, cancellation, process death, insufficient storage and interrupted downloads without trusting partial files.

## Key rotation

The installed client trusts a pinned publisher key identified by `keyId`. Key rotation requires a separately designed authenticated transition, overlap period and recovery plan. Do not accept a replacement key merely because a manifest names it. No key rotation is included in the first implementation.

## Explicit non-goals

This contract does not provide silent installation, bypass Android's unknown-app installation controls, guarantee background installation, select the production engine, select the production package ID, create or access signing keys, publish a release, or establish physical-device compatibility.

## Acceptance tests

- Valid manifest and signature accepted.
- Unknown/missing/duplicate fields and wrong JSON types rejected.
- Wrong schema, key ID, channel or package rejected.
- Tampered payload and invalid signature rejected.
- Weak/invalid public key and malformed Base64 rejected.
- Invalid URL, unapproved host/path, redirect and insecure scheme rejected.
- Zero, negative, fractional, malformed and overflowing version codes rejected.
- Same-version and downgrade candidates rejected.
- Wrong APK digest, oversized APK, truncated download and interrupted download rejected.
- APK with wrong package, version or signing certificate rejected.
- Retained staged APK modified after initial verification rejected at hand-off.
- User cancellation and Android installer cancellation reported accurately.
- Update-over-existing-install preserves package identity and user saves.
- Post-install verification distinguishes installed success from installer hand-off.
