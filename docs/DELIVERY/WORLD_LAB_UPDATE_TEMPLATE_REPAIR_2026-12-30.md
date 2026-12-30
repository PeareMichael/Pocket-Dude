# World Lab update-template repair — 2026-12-30

## Confirmed failure

The installed World Lab installer requests the latest GitHub release metadata from:
`https://api.github.com/repos/PeareMichael/Pocket-Dude/releases/latest`

The repository had no published releases, so the installer received HTTP 404 before it could download or verify a manifest.

The previous publishing run (52691803425) used obsolete/mismatched signing-secret names and an unnecessary separate update-private-key input. Its source APK build and artifact verification succeeded, but signing failed and release publication was skipped.

## Repair applied

The main-branch publishing workflow now:
- uses the existing World Lab Android keystore secrets;
- uses the existing keystore password for both store and key password, consistent with the existing World Lab signing configuration;
- signs the APK and update manifest with the same existing World Lab release identity;
- verifies the pinned World Lab certificate before publication;
- uses the previously successful Generation Two source run as the fallback source for the repair-triggered run;
- publishes the APK and `world-lab-update.json` together as one GitHub release.

No signing key was generated, replaced, or rotated. Syntax signing material is not used.

## Validation status

The repair-triggered Generation Two build and signed release publication are pending. The update template must not be marked successful until:
1. the signed APK and matching manifest are published;
2. the installer discovers the release and verifies the manifest;
3. the owner installs the offered update over the existing app;
4. the installed app version and retained user data are confirmed on-device.

Current owner-device screenshot showed HTTP 404 during metadata discovery. This is the baseline failure evidence.
