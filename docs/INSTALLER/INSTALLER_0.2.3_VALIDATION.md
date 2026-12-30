# World Lab Installer 0.2.3 validation

- Package: `org.worldlab.aisim.installer`
- Version: `0.2.3` (version code `5`)
- Minimum Android API: `26` (Android 8.0)
- Target Android API: `35`
- Signing identity: existing World Lab release certificate; SHA-256 fingerprint is checked in CI.
- CI must pass unit tests, APK build, signature and package metadata checks, and a clean install plus launch on an API 26 Android emulator before the APK artifact is accepted.
- The APK is distributed as a GitHub Actions artifact; no public GitHub Release is created by this workflow.
