# WLU-001 Combined Update Protocol

## Scope and version boundaries

WLU-001 is one signed release containing exactly two Android packages:

- WLS — `org.worldlab.aisim` (World Lab Simulation)
- WLI — `org.worldlab.aisim.installer` (World Lab Installer)

WLDS (World Lab Development System) is independent, separately versioned and is not included in WLU-001.

## Build and signing order

1. Export WLS from the Generation Two Godot project.
2. Sign WLS with the existing World Lab Android release keystore and verify the pinned certificate fingerprint.
3. Embed that exact signed WLS APK in WLI and write its SHA-256 checksum asset.
4. Build WLI, then sign the WLI APK with the same existing World Lab release identity.
5. Verify both package IDs, version codes/names and certificate fingerprints.
6. Generate schema-v2 `world-lab-update.json`, containing both artifacts and one signature over the canonical payload.
7. Publish both APK assets and the signed manifest together only after the build/validation workflow succeeds.

The signing identity is pinned to SHA-256 certificate fingerprint
`fffd658983c2149b881b69cd065324ef263664794d33c356ab1f56536876dfad`.
No key generation, replacement, or Syntax signing material is permitted.

## Manifest contract

The manifest has schema version 2 and exactly two artifact records. Each record contains:

- packageName
- versionCode
- versionName
- apkUrl
- sha256
- signerSha256

The parser rejects unknown or duplicate packages, missing WLS/WLI entries, untrusted release URLs, invalid checksums, mismatched signer fingerprints, extra fields, unsupported schema versions and invalid signatures. Canonical signing order is WLS first, then WLI.

## Paired-update and no-op companion rule

The paired WLS/WLI protocol is a core product and development-system contract, not an optional release convenience. Every release manifest accounts for both package identities in one signed update. A change to either component must be accompanied by a compatible descriptor and verified artifact for the other component.

When one component has no code change, its companion is a **no-op** at the exact already-installed version and version name. It is not a fabricated version bump. Under schema v2, the no-op companion remains represented by its normal signed APK descriptor; the installer downloads and validates its package identity, checksum, pinned signer and version metadata, then skips reinstalling it when the installed version code and name already match. A lower version is always rejected, and an equal version code with a different version name is rejected. If the installed companion is newer than the candidate, the pair is rejected rather than overwritten.

The complete pair must be authenticated and staged before installation starts. Both descriptors must be present and valid before either package is changed. The installer then queues only components whose signed target version is newer. This preserves one coherent update decision while avoiding needless replacement of an unchanged component. A no-op companion must not be used to bypass signer, checksum, package-identity or compatibility checks.

Development and CI must exercise WLS-only change/WLI no-op, WLI-only change/WLS no-op, both changed, equal-version skip, stale-version rejection, checksum/signature mismatch and interrupted-install recovery. Any future schema that represents no-op entries without an APK must explicitly bind the no-op to the installed package ID, exact version and verified installed signer identity, and must be introduced as a separately tested schema migration.

## Installation behavior

The installer authenticates the manifest using the installed pinned World Lab certificate. It downloads both APKs before starting installation and verifies each APK's package ID, version, SHA-256 digest, pinned signer and (when already installed) signer continuity.

Installation uses Android PackageInstaller sessions with explicit user confirmation. To support the project's API 26 minimum, packages are installed sequentially rather than requiring API 29 multi-package sessions. WLI is installed first; WLS is installed second. This replaces the updater before the simulation payload, so the new installer can retry WLS if the second stage fails. If WLI installation fails, WLS has not yet been changed. The install receiver persists the queue in WLI app-private storage and continues after each Android confirmation. A failure stops the sequence safely; the other installed package is not silently removed or downgraded. A subsequent check can retry the remaining newer component.

Normal in-place Android package updates preserve that package's app data. This is a platform behavior and is not a substitute for physical-device verification.

## Validation boundaries

CI can verify compilation, unit tests, manifest signature rules, package metadata, release signer continuity, bundled WLS identity and release asset composition. It cannot prove that a particular phone accepts the update or retains its local data.

Physical-device acceptance must verify:

1. The installed WLI can discover the WLU-001 manifest.
2. Both downloaded APKs pass checksum and signer validation.
3. Android presents the expected package installation confirmations.
4. Both installed package versions match the signed manifest.
5. WLS simulation data and WLI preferences/status survive their in-place updates.

Do not claim device acceptance until those checks are observed on the owner's device.

## Signing identity gate — 2026-12-30

The WLU-001 branch currently pins APK signer SHA-256
`fffd658983c2149b881b69cd065324ef263664794d33c356ab1f56536876dfad`.
A separate repository signing-setup record on
`worldlab/release-signing-setup` documents the dedicated World Lab JKS
certificate as
`6365439970415AC4E704D0EF133B8A0451115DC8318FF0C0F2C595C3E18F54B5`.
These values must not be treated as interchangeable. The correct identity
must be reconciled against the already-created owner keystore and any
previously installed World Lab APKs before changing the WLU-001 trust pin.

The original owner-held `WORLDLAB-GITHUB-SECRETS.txt` file was safely
validated locally without exposing its secret values: its Base64 keystore
restores a 3,843-byte JKS, alias `worldlabrelease`, a valid `PrivateKeyEntry`,
and the WLU-001 pinned certificate fingerprint
`fffd658983c2149b881b69cd065324ef263664794d33c356ab1f56536876dfad`.
This confirms the original saved keystore is valid and matches the current
WLU-001 pin.

The GitHub Actions secret currently configured under
`WORLDLAB_ANDROID_KEYSTORE_BASE64` decodes in CI to a 3,842-byte binary
with header `bb7fbb4000000080`, not the JKS magic `feedfeed`. Comparing
the safe decode metadata showed this is exactly what happens when the first
Base64 character is missing from the original saved value. This isolates the
credential-binding defect: the original saved keystore is valid, but the
Actions secret is truncated at its leading character.

A narrowly constrained workflow recovery now tries to restore one leading
Base64 character only when the standard JKS magic is recovered by that exact
correction. The workflow still must open the keystore with the existing
password and alias and verify the pinned certificate before any APK signing;
the APK and manifest signature checks remain mandatory. No key was
generated, replaced, or modified. If the constrained recovery fails, the
Actions secret must be restored from the original owner-held file.

**Release blocker:** do not sign, publish, or install WLU-001 until the
existing World Lab keystore secret can be restored and its certificate
fingerprint reconciled with the installed package identity and manifest pin.
Do not work around this by generating a new key or changing the pin to make
CI pass.

The installer security/unit-test workflow passed on commit
`910a72b050640507efb777b1291b9bd0029048b7` (run `52769407219`).
The Generation Two Android export/signing workflow failed at the keystore
restore gate (run `52769407275`); its Godot project export completed, but
signed APK production was not validated.

## Actions password-binding diagnosis — 2026-12-30

The owner-held original APK signing credential record has a 64-character JKS store/key password and was independently validated against the matching JKS and pinned APK certificate. The Generation Two Actions runner currently receives only 32 characters from the direct expression `secrets.WORLDLAB_ANDROID_KEYSTORE_PASSWORD`. The decoded JKS is valid, but Java rejects it with the keystore password/integrity error.

The build workflow now has an early, non-secret diagnostic gate requiring the expected 64-character value; the manual publish workflow has the same gate. It prints only the observed character count and fails before signing when the Actions value is inconsistent. This is a guard, not a credential repair.

The job does not declare a GitHub Actions `environment:`, so an environment-scoped secret is not being selected by this workflow. The workflow expression itself names the documented secret correctly. The remaining correction is to restore the existing `WORLDLAB_ANDROID_KEYSTORE_PASSWORD` Actions secret from the original owner-held record in the repository's Actions secret configuration. Do not change the keystore, alias, certificate pin, installed app identity, or generate a replacement key.

The available GitHub connection cannot read or write Actions secret values. Therefore repository code changes cannot restore that external secret value. Keep WLU-001 signing and publication blocked until a subsequent run reports the expected length and successfully opens the keystore and verifies the pinned certificate.
