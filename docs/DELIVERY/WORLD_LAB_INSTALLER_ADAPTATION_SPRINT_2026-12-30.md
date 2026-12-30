# World Lab Installer Adaptation Sprint — 2026-12-30

**Sprint duration:** 20 minutes  
**Progress model:** 100 weighted points; only work newly completed in this sprint counts.  
**Target repository:** `PeareMichael/Pocket-Dude`  
**Target branch:** `prereq/worldlab-installer-update-foundation`  
**Source repository:** `PeareMichael/Syntax`  
**Source branch:** `feature/installer-full-ui-milestone`

## Sprint objective

Move from the already completed design/source-audit preparation toward an actual World Lab-specific installer and update implementation. Reuse/adapt the approved Syntax installer dashboard, installer/update services and release/update template. Keep Syntax unchanged. Preserve the existing approval boundaries: no production signing, release publication, deployment or device installation without the relevant explicit approval.

## Explicit exclusion from sprint progress

The following were completed before this sprint and are not credited in its percentage: initial Syntax source inspection, the World Lab installer/UI design documents, the release workflow blueprint, the update validation matrix and the reusable World Lab update template.

## Weighted work plan

| Work item | Points |
|---|---:|
| Confirm the exact target integration surface and identify any remaining scaffold blocker | 5 |
| Create/establish the World Lab Android delivery module and Godot 4.8 bridge boundary | 15 |
| Adapt the installer/update services, manifest verifier, download integrity and Android hand-off | 25 |
| Adapt the native installer dashboard UI and lifecycle/recovery state | 15 |
| Adapt the release workflow and per-release template to the World Lab identity/configuration | 15 |
| Add and run focused regression/security tests against the adapted source | 15 |
| Read back exact branch/commit and record evidence, limitations and next actions | 10 |
| **Total** | **100** |

## New work completed in this sprint

### Target integration-surface check — 5/5 points

Checked the target branch directly for the files needed to make an executable native/Godot port:

- `project.godot` — not present at the target branch root.
- `app/build.gradle` — not present.
- `app/src/main/AndroidManifest.xml` — not present.
- `build.gradle` — not present.
- `settings.gradle` — not present.

This confirms that the current prerequisite branch is a documentation/preparation branch, not yet an Android/Godot application build tree. Creating a supposedly integrated installer module now would require inventing the application shell, Gradle configuration, package identity and Godot export integration rather than adapting against the real project. That would be untestable and would risk locking in the wrong application identity or module boundary.

### Source implementation revalidation

Re-read the Syntax implementation and supporting configuration, including:

- `InstallerActivity.java`
- `BrowserUpdateChecker.java`
- `BrowserUpdateManifest.java`
- `BrowserUpdateInstaller.java`
- `BrowserUpdateInstallResult.java`
- `app/src/main/AndroidManifest.xml`
- `app/build.gradle`
- `app/src/main/res/xml/syntax_update_paths.xml`
- `BrowserUpdateManifestTest.java`
- `.github/workflows/android-browser-personal-release.yml`

Confirmed the implementation is a native Android Activity plus separate update-check, signed-manifest, APK-download/integrity, package/signer validation and Android installer hand-off components. The source has Syntax-specific constants and endpoints in the manifest verifier/checker, package identity in Gradle, a FileProvider authority/path, app permissions, labels and release workflow. These must be adapted rather than copied unchanged. The update flow retains Android's user-confirmed installation step.

## Current progress

**5/100 = 5%**

Only the new target integration-surface readiness check is credited. The source audit and documentation prepared before this sprint are excluded from the percentage. No production installer code has yet been ported or compiled.

## Blocker and safe next action

**Blocker:** the target branch does not yet contain the Godot project root or Android Gradle application/export scaffold. The real integration point for the native installer Activity, FileProvider, package identity, signing configuration and Godot bridge therefore does not exist on this branch.

**Next action:** establish or locate the actual World Lab Godot 4.8 project and its Android export/build integration on the authoritative development branch. Then create the smallest native Android delivery module that fits that real scaffold and adapt the Syntax components into it. Do not invent a production application ID or signing configuration. The owner has previously authorised reuse of the existing Syntax signing keys for this purpose; no secret values or key material were accessed in this sprint. Keep all secrets out of source, logs and commits.

## Evidence and non-claims

- Syntax source files were read from the named source branch.
- Target branch file-existence checks returned not found for the five scaffold paths listed above.
- No source code was copied into World Lab.
- No production application ID was selected or frozen.
- No private key, keystore, password or GitHub Actions secret was accessed or changed.
- No Android build, test run, APK signing, release publication, installation or physical-device update test was performed.
- No changes were made to the Syntax repository.

## Sprint outcome

**Status: In progress — blocked on locating/establishing the real World Lab Android/Godot build scaffold.** The 20-minute sprint remains separate from the Generation One playable-world sprint. Do not start the playable-world sprint or Master Roadmap review on the basis of this partial checkpoint.
