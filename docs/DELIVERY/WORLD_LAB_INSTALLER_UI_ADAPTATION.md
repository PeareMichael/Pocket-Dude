# World Lab Installer Dashboard — UI Adaptation Specification

**Status:** Adaptation-ready UI specification; native implementation and Android/Godot integration are not yet implemented or tested.
**Target:** World Lab: AI Sim, Android delivery surface.
**Reuse source:** `PeareMichael/Syntax`, `app/src/main/java/com/pearemichael/syntax/InstallerActivity.java`.
**Target branch:** `prereq/worldlab-installer-update-foundation`.

## Owner-approved reuse

The project owner explicitly approved reuse and adaptation of the existing Syntax installer UI, as well as its installer/update implementation and update template. Preserve the Syntax repository unchanged. Copy/adapt only the required implementation into World Lab when its Android host/integration module is ready. Do not retain Syntax branding, package identifiers, release endpoints, signing identities, or Syntax-specific wording.

## Source UI audit

The inspected Syntax `InstallerActivity` is a native Android Activity and provides:
- A dedicated installer/update dashboard with a dark surface, header and tabbed panels.
- Overview information for installed version, update status and installer state.
- Package details and security information panels.
- Update check, download, cancel, install/retry and recovery actions.
- Download progress and status reporting.
- Retained download-session handling across Activity recreation.
- Verified-update persistence and recovery checks.
- Android system package-installer handoff and post-install outcome verification.
- Disabled/busy control states to prevent conflicting operations.

The dashboard is functional Android UI code, not merely a screenshot or design mock-up. Its existing colours are black/green with high-contrast green accents. World Lab may retain the proven compact dashboard structure and interaction model while applying World Lab branding and accessible visual styling.

## World Lab adaptation

### Product identity and presentation
- App/product label: World Lab: AI Sim.
- Remove all SYNTAX/SYSTEM CONTROL branding and Syntax-specific copy.
- Use a restrained dark interface with clear readable text, calm green success/progress accents, neutral surfaces and distinct warning/error states.
- Preserve compact layout, touch-sized controls, visible progress and clear recovery messages.
- Do not add decorative panels or unrelated settings.

### Dashboard information architecture
- **Overview:** installed World Lab version, update availability, current installer state and last operation result.
- **Update:** check, release notes, download progress, cancel and verified-ready state.
- **Package:** World Lab package identity, installed/candidate version and compatibility information.
- **Security:** manifest trust, APK digest, package identity and signer verification result. Show public fingerprints/identifiers only; never expose secret material.
- **Recovery:** resume/retry safe operations, clear stale temporary update data only when safe, and show actionable diagnostics.

### Required interaction behaviour
- Check for updates only against the configured World Lab endpoint and selected release channel.
- Show a candidate only after the signed manifest passes validation.
- Download to app-private staging and show progress where available.
- Cancellation must not alter the installed application or world saves.
- Enable installation only after APK digest, package, version and signer checks pass.
- Launch Android's normal user-confirmed package installer; never imply silent installation.
- Distinguish download complete, verified, handed to Android, installed and post-install verified.
- Reconcile state after Activity recreation/process death; do not infer success from the app disappearing.
- Prevent duplicate concurrent update/install sessions.
- Provide stable, non-secret error codes and a safe retry path.

## Integration boundary

The inspected Syntax screen extends Android `Activity`; it is not a Godot Control scene. World Lab's approved initial production engine is Godot 4.8. Therefore:

1. Keep the installer/update state machine and verification services in a small Android-facing delivery module, independent of game scenes and simulation logic.
2. Expose only narrow, typed operations/events between Godot and the Android delivery module: open dashboard, read status, request update check, start/cancel download, request install handoff, and receive state/result updates.
3. Keep APK verification and Android PackageInstaller/FileProvider work on the native Android side. Do not reimplement trust decisions in GDScript or trust UI-provided metadata.
4. Keep the dashboard as a native Android Activity initially, launched from a deliberate World Lab menu entry. This reuses the working Syntax interaction model and avoids forcing a complex installer into the 3D game scene.
5. Add Godot plugin/bridge packaging only when the Android export project and stable World Lab application identity are present. Pin and test the Godot 4.8 Android build/export toolchain.
6. Keep all simulation saves in their own versioned persistent-data area. Installer cache cleanup must never delete user worlds or saves.

This boundary allows the installer dashboard to operate even when the 3D world is not running, and keeps future engine replacement practical.

## Adaptation inventory

| Syntax source component | World Lab adaptation |
|---|---|
| `InstallerActivity.java` | `WorldLabInstallerActivity` in the World Lab Android delivery module; rebrand, update labels/panels and route to World Lab services |
| `BrowserUpdateChecker.java` | World Lab update checker; World Lab endpoint, channel and manifest policy |
| `BrowserUpdateManifest.java` | World Lab strict manifest parser; schema version, key ID and channel fields from the World Lab contract |
| `BrowserUpdateInstaller.java` | World Lab private staging, APK validation, signer continuity and Android installer handoff |
| `BrowserUpdateInstallResult.java` | World Lab-specific outcome classification and post-install verification |
| `syntax_update_paths.xml` | World Lab FileProvider paths, narrowly scoped to verified update artifacts |
| `InstallerActivityTest.java` and related tests | Adapted lifecycle, state, cancellation, recovery and UI action tests |
| Syntax colours/strings | World Lab theme, accessible labels and error copy |

Do not copy the entire Syntax application or unrelated browser/PMS features.

## Security and identity substitutions

Before executable integration, configure and test:
- A frozen World Lab production application ID, distinct from Syntax and temporary feasibility IDs.
- A World Lab APK signing identity and separately pinned World Lab update-manifest publisher identity, following the current owner-approved key-custody decision.
- World Lab official HTTPS manifest and asset origin allow-lists.
- Monotonic World Lab version codes and release channels.
- World Lab FileProvider authority derived from the approved application ID.
- Least-privilege Android permissions and non-exported internal Activity/provider configuration.

Never copy Syntax private keys, passwords, tokens, package ID, manifest endpoint, public-key pin, or release path into World Lab. Secret values must remain in approved secret storage.

## UI acceptance checks

- Dashboard opens from the World Lab Android entry point without starting or blocking the 3D simulation.
- All panels show the correct World Lab identity and installed version.
- Update check, progress, cancellation, retry and recovery controls reflect actual state.
- Install remains disabled until every verification gate passes.
- Android's system confirmation is used.
- Process recreation and app restart recover safely.
- Screen-reader labels, contrast, touch targets and small-screen scrolling are checked.
- No Syntax branding or Syntax release URLs remain in the adapted module.
- Regression tests prove existing world saves remain untouched.
- Physical Android UI and update tests are recorded separately from CI/export checks.

## Current completion boundary

The Syntax UI source has been inspected and its reusable components and integration boundary are documented. This makes the UI adaptation ready for implementation when the World Lab Android delivery module is created. It does **not** claim that a World Lab installer screen has been compiled, launched, connected to Godot, or device-tested.
