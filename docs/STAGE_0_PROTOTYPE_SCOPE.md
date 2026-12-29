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

- **Workflow:** Godot feasibility checks, run [#52622800136](https://github.com/PeareMichael/Pocket-Dude/actions/runs/52622800136).
- **Tested commit:** `bbcb744683cb2bb3a95d38f4fc03ceb9f418f906`.
- **Result:** Passed — official Godot 4.8 stable binary downloaded; headless project import/validation completed; renderer-independent fixed-step simulation test completed successfully.
- **Scope of result:** Confirms project parsing and the 30Hz-versus-60Hz fixed-step test in CI only. It does not establish visual correctness, Android export, physical-device compatibility, performance or production engine suitability.

## Current CI evidence

- **Workflow:** Godot feasibility checks, run [#52622800136](https://github.com/PeareMichael/Pocket-Dude/actions/runs/52622800136).
- **Tested commit:** `bbcb744683cb2bb3a95d38f4fc03ceb9f418f906`.
- **Result:** Passed — Godot 4.8 headless import and renderer-independent fixed-step simulation test.
- **Note:** The workflow has since been extended with a main-scene smoke test; that added step still requires a run against the latest workflow revision.

## Required follow-up evidence
1. CI passes using the official Godot 4.8 stable binary.
2. Inspect scene visually on desktop and verify camera/input behaviour.
3. Export/install on a representative Android 9+ device using Mobile renderer.
4. Export/install on Xperia L3 only if the actual device graphics API and compatibility renderer permit it.
5. Record build, device, renderer, FPS/frame time, memory, CPU/GPU, thermal and battery observations.
6. Compare Unity 6 URP if feasible before recommending a production engine.

A successful headless test validates only the simulation test and project parsing; it does not prove Android export, visual correctness or device performance.
