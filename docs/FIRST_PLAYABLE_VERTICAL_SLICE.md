# World Lab: AI Sim — First Playable Implementation Milestone Definition

**Status:** Proposed implementation-scope baseline for WL-0.13; Stage 3 remains the first enterable-world milestone.

## 1. Purpose

After WL-0 readiness, prove the architecture through a small end-to-end slice that exercises real simulation state and a real 3D presentation without pretending to deliver the full first world.

## 2. Proposed vertical slice

- Launch the application and create/load a small test world.
- Maintain an authoritative 3D spatial world model independent of rendering.
- Advance simulation using a defined fixed-step/tick mechanism.
- Represent a small set of world entities and at least one simple autonomous agent.
- Render a 3D scene from a top-down camera.
- Allow basic camera pan/zoom and inspect a world entity.
- Demonstrate that changing render cadence does not change simulation progression.
- Save and reload the supported minimum world state if persistence foundation is included in the selected first slice.
- Expose diagnostics sufficient to inspect ticks, entity state and errors.

This is a proposed engineering slice, not a replacement for Stage 3 acceptance. Final scope must align with the selected engine and WL-0 architecture.

## 3. Explicit non-goals

No large agent population, advanced AI/learning, world editor, multiplayer, cloud dependency, advanced camera modes, scientific experiment suite or polished art pipeline. Do not treat a rendered scene alone as a successful slice.

## 4. Acceptance evidence

- Reproducible build and test commands.
- Domain tests for simulation progression and state.
- Integration evidence across simulation and renderer adapter.
- Frame-rate independence test.
- Save/load round-trip and invalid-data test when persistence is in scope.
- Android build/export evidence and physical-device check where hardware is available.
- Short screen capture or screenshots plus logs/metrics.
- Documented performance, compatibility limitations and unresolved risks.

## 5. Gate

WL-0.13 is complete when scope, dependencies, acceptance criteria, test plan and evidence template are approved and traceable. Building this slice begins only after WL-0.14 readiness gate passes, except bounded feasibility probes explicitly required during WL-0.
