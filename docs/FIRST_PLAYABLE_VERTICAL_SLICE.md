# World Lab: AI Sim — First Steps Playable Implementation Slice

**Status:** Proposed implementation-scope baseline for WL-0.13. Production implementation begins only after the WL-0.14 readiness gate passes; bounded feasibility probes remain permitted during WL-0.

## Purpose

Deliver the earliest genuine playable Android world as a small, complete vertical slice. It must use real authoritative simulation state and a genuine top-down 3D presentation, not a static scene or disposable demo. It should be small enough to build and physically test quickly, while establishing interfaces that the Living World generation can extend.

## First Steps vertical slice

- Launch the Android application and create or load a small world.
- Maintain an authoritative 3D spatial world model independent of rendering.
- Advance simulation using a defined clock/tick mechanism.
- Represent a small amount of real terrain and a few world entities.
- Render the authoritative world through a top-down 3D camera.
- Allow touch-friendly camera pan/zoom and inspection of world entities.
- Provide at least one meaningful user interaction that changes authoritative simulation state.
- Provide essential pause/resume, single-step and speed controls.
- Save and reload the supported minimum world state with validation and recovery behaviour.
- Demonstrate that changing render cadence does not change simulation progression.
- Expose diagnostics sufficient to inspect simulation ticks, entity state and errors.
- Install and exercise the build on the selected physical Android target as early as possible.

Autonomous agents are deliberately excluded from First Steps. The Living World generation adds the first autonomous-agent loop on the same world model and stable interfaces. The First Steps architecture must not block that extension.

## Explicit non-goals

No autonomous-agent population, advanced AI/learning, world editor, multiplayer, cloud dependency, advanced camera modes, scientific experiment suite, large content catalogue or polished art pipeline. Do not treat a rendered scene alone as a successful slice.

## Acceptance evidence

- Reproducible build and test commands.
- Domain tests for simulation progression and state.
- Integration evidence across simulation and renderer adapter.
- Frame-rate independence test.
- Save/load round-trip and invalid-data/recovery test.
- Android build/export and physical-device installation/use evidence.
- Short screen capture or screenshots plus logs/metrics.
- Documented performance, compatibility limitations and unresolved risks.

## Gate

WL-0.13 is complete when scope, dependencies, acceptance criteria, test plan and evidence template are approved and traceable. Building First Steps as normal production work begins only after WL-0.14 readiness gate passes. This slice is the earliest user-facing target after that gate; Living World follows by integrating the Stage 2 agent foundation.
