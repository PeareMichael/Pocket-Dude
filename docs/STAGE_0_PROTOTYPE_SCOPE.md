# Stage 0 — Godot Feasibility Prototype Scope

**Branch:** `stage0/godot-feasibility-prototype`  
**Status:** Disposable experiment; no production engine selection.

## Purpose

Test whether Godot 4.8 can provide a viable starting point for a genuine top-down 3D mobile simulator while simulation logic remains independent of rendering. This branch is isolated from `main` and is not a production implementation.

## Included
- Genuine 3D plane, simple 3D structures and moving agent visualisations.
- Orthographic top-down camera with basic mouse/touch pan and zoom.
- Renderer-independent world/agent state and fixed-step simulation runner.
- Automated test comparing equivalent 30Hz and 60Hz render schedules.
- GitHub Actions headless project validation, simulation test and main-scene smoke test.

## Excluded
- Production architecture or engine commitment.
- Android APK export or physical-device compatibility claim.
- Final art, terrain system, physics/collision, agent intelligence, persistence, UI or world editor.
- Merging this branch into `main`.

## Current CI evidence

- **Workflow:** Godot feasibility checks, run [#52623813618](https://github.com/PeareMichael/Pocket-Dude/actions/runs/52623813618).
- **Tested commit:** `9833e1d4f353b7f11e2f4042066dd822dce681c2`.
- **Result:** Passed — Godot 4.8 project import, fixed-step simulation test, 3D main-scene smoke test, Android SDK/template setup, Android Compatibility APK export, Android Mobile APK export, signing and APK verification.
- **Artifact:** `world-lab-stage0-android-apks` (artifact ID `18187649351`), containing `world-lab-compatibility.apk` and `world-lab-mobile.apk`. GitHub retains this artifact until 2027-01-05.
- **Scope of result:** Both APKs were built and verified in CI. No physical Android device has been tested, so this does not prove renderer startup, touch usability, graphics-driver compatibility or performance on the Xperia L3 or any other device.

## Required follow-up evidence
1. CI passes using the official Godot 4.8 stable binary.
2. Inspect scene visually on desktop and verify camera/input behaviour.
3. Export/install on a representative Android 9+ device using Mobile renderer.
4. Export/install on Xperia L3 only if the actual device graphics API and compatibility renderer permit it.
5. Record build, device, renderer, FPS/frame time, memory, CPU/GPU, thermal and battery observations.
6. Compare Unity 6 URP if feasible before recommending a production engine.

A successful headless test validates only the simulation test and project parsing; it does not prove Android export, visual correctness or device performance.
