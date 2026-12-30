# WLU-001 and Generation Two Integration Audit

**Audit date:** 2026-12-30  
**Working branch:** `feature/wlu-001-combined-wls-wli-update`  
**Status:** Implementation in progress; not release-ready.

## WLU-001 scope and trust model

WLU-001 contains exactly two Android packages:

- WLS: `org.worldlab.aisim`
- WLI: `org.worldlab.aisim.installer`

WLDS remains a separate system with independent versioning and release lifecycle. It is not packaged into WLU-001.

The schema-v2 manifest contains both package identities, version codes/names, official GitHub release asset URLs, APK SHA-256 checksums and the pinned signer fingerprint. The manifest signature covers a canonical payload with deterministic WLS-then-WLI ordering. The manifest parser rejects missing/duplicate/unknown packages, unsupported schema/fields, invalid release URLs, malformed digests, mismatched signer pins and invalid signatures.

The build path signs WLS using the existing World Lab release identity before embedding that exact signed APK in WLI. The publishing path verifies the embedded WLS bytes match the standalone WLS artifact, signs WLI with the same identity, verifies both package IDs/version codes/signers and creates the combined manifest. No Syntax signing material is referenced and no key is generated or replaced.

## Installer behavior

The installer checks the latest official GitHub release, validates the combined manifest, downloads both APKs into app-private staging, verifies exact package/version metadata, SHA-256 and pinned signer continuity, and only then starts installation.

WLI is installed first, followed by WLS. This updates the installer before the simulation payload so the newer installer can recover/retry the WLS stage. Android user confirmation is retained for each package. The install queue and staging data are stored in WLI app-private data; Android in-place package updates are expected to preserve that data. The manifest now declares package visibility for both WLS and WLI, which is required for reliable installed-version checks on modern Android.

## CI evidence and blockers

- Standalone native installer validation runs `52767795127` and `52767922441` succeeded on commits `5b9410041e78a623c06b0b7333361dfa42f31a64` and `cfd284462e3ebc029584709539839091a8572c3a`. These cover Gradle unit tests and installer APK assembly; they do not validate release signing or phone installation.
- Generation Two workflow run `52767795186` failed during the existing keystore restoration step. Its safe diagnostic reported a decoded file header of `bb7fbb40`, whereas the documented existing World Lab JKS format is expected to begin `feedfeed00000002`. The signing step therefore did not run. The credential value was not printed.
- The Base64 decoder was hardened to normalize whitespace, tolerate surrounding quotes/data-URI wrappers and URL-safe Base64, and to reject data that does not decode to the expected JKS container. Generation Two run `52768080224` still failed closed at keystore restoration on commit `8dfa61d7e1cb5a69033a03c350d7fd0256ed7967`; the decoder reported that the existing secret did not decode to the expected JKS container. No signing, bundle build or upload steps ran.
- The publishing workflow is manual-only and requires a successful source run ID. It is not triggered automatically by CI. The workflow now passes the validated keystore type to both APK signing and manifest signing. No release was created.

**Credential boundary:** CI evidence currently indicates that the value supplied by the existing `WORLDLAB_ANDROID_KEYSTORE_BASE64` secret does not decode to the documented JKS container. Do not generate, replace, or rotate the key. If the corrected decoder still rejects it, the owner must verify/re-enter the Base64 encoding of the already-existing World Lab keystore in that secret, without sharing the keystore or password in chat.

## WLS functional audit

Generation Two automated checks exercise the first-person camera/controller, touch movement/look, the single-chair world scope, interaction prompt and sit/stand behavior. The project uses Godot 4.8 and the Android GL Compatibility renderer.

The Generation Two source branch descends from the recorded movement-fix patch commit `b9584d5eb6b7bab0a84a41307ed31a577153e397`; GitHub's commit comparison confirms that patch is an ancestor of the current Generation Two branch. The current Generation Two scope is still a small playable starter world, not a full simulation platform. This audit has not found evidence of implemented persistent simulation saves, agent population/AI, long-duration thermal/performance validation or physical-device acceptance. Those are not prerequisites for WLU-001's two-package update protocol unless required by the specific update acceptance criteria.

## WLDS separation and status

WLDS-G1 remains independent of WLU-001. Its operational branch has successful menu-contract/recovery CI runs `52758151708` and `52758143592` on `8dc268ee03eb1a63c82fc1568b73040b6b1c6dcd`. The accepted working baseline reference remains `ec8eb29e4df486b1a33c71cdc29d41220532aee4`; do not imply that this audit created a Git tag or promoted a new formal baseline.

WLDS currently provides repository-backed state, lifecycle/evidence/approval guards, dependency readiness, graph validation/cycle detection and atomic persistence/recovery. It remains session-driven; no unattended worker or cross-process/multi-writer coordination is claimed.

## Remaining acceptance evidence

1. Successful latest WLS export and signing with the existing World Lab certificate.
2. Successful WLI build with the exact signed WLS APK embedded.
3. Successful unit tests and metadata/checksum/signer validation for both APKs.
4. Successful signed manifest generation and independent parse/verification tests.
5. Only after the above, explicit owner approval to publish the release.
6. Physical-device update test confirming both packages update in place and their app data/settings remain intact.

No publication, installation or physical-device/data-retention acceptance is claimed by this audit.
