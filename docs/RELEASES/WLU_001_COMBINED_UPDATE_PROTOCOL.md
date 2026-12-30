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
