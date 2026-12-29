# World Lab: AI Sim — First Steps / Generation One Playable Implementation Slice

**Status:** Owner-approved minimal product scope for Generation One; implementation remains gated by the existing WL-0.14 readiness decision. This document defines the intended scope, not evidence that a playable build exists.

## Purpose

Deliver the smallest complete, genuinely usable first World Lab property on a physical Android device. Generation One establishes a real top-down 3D foundation through one basic house and its garden. Keep the experience deliberately small so it can be built, tested and improved quickly. The same underlying simulation and data foundations must support later generations without requiring a throwaway rebuild.

## Generation One — approved content scope

- One basic 3D house.
- A simple interior with a bed and a sofa.
- One basic garden outside the house; this is the only outside environment in Generation One.

Do not expand this into a neighbourhood, a wider world, a populated ecosystem or a large catalogue of objects. Autonomous agents, advanced AI, world editing, multiplayer, cloud dependency, complex simulation systems and extensive content are outside this generation.

## Minimum functional requirements

Only the minimum functionality needed to make the small property genuinely usable and testable is in scope:
- Launch the Android application and enter the house-and-garden property.
- Present the property as a genuine top-down 3D scene, backed by authoritative spatial/simulation state independent of rendering, camera, UI and input.
- Provide the simplest reliable camera navigation and interaction needed to inspect and use the small property.
- Make the bed and sofa meaningful, inspectable/interactable objects only to the extent needed for a coherent first experience; do not invent complex needs or agent behaviours.
- Provide a basic simulation clock only if required by the chosen minimal interaction; rendering frame rate must not determine authoritative simulation correctness.
- Save and reload the minimum supported property state reliably, or explicitly document and justify any narrower persistence boundary before acceptance.
- Provide essential status/error feedback and diagnostics sufficient to identify failures.
- Build, install and exercise the app on the selected physical Android target.

## First-four-generation feedback and improvement policy

Generation One is followed by a user-led testing and refinement cycle:

- **Generation Two:** debug Generation One and implement the general improvements and fixes identified by the user during testing.
- **Generations Three and Four:** continue the same test → findings → prioritised fixes/improvements → regression testing cycle. Their exact additions are not precommitted; determine them from observed results and the user's feedback. Stabilise and strengthen the base before meaningful expansion.

For every generation, preserve working behaviour and compatible data, test both changed and existing functionality, and fix regressions before proceeding. Add new scope only when the current foundation is reliable and testing demonstrates a worthwhile need. This feedback-led approach is intended to reduce rework and total development time.

## Explicit non-goals

No autonomous-agent population, advanced AI/learning, world editor, multiplayer, cloud dependency, neighbourhood, large outside world, advanced camera modes, scientific experiment suite, large content catalogue or polished art pipeline. Do not treat a visually rendered but non-functional scene as a successful playable generation.

## Acceptance evidence

- Reproducible build and test commands, with results recorded.
- Tests for the authoritative property state and any implemented interactions.
- Evidence that rendering cadence does not corrupt simulation correctness, where a simulation clock is used.
- Save/load round-trip and invalid-data/recovery tests for the supported property state.
- Android build/export and physical-device installation/use evidence.
- Screenshots or a short screen capture, plus relevant logs/metrics.
- Documented performance, compatibility limitations and unresolved risks.
- User testing findings recorded as inputs to Generation Two.

## Gate and status

The scope definition does not bypass WL-0.13 planning/acceptance work or the WL-0.14 readiness gate. Normal production implementation begins only when the existing readiness gate passes. Bounded feasibility work remains governed by WL-0. No implementation, build, device test or acceptance is claimed by this document update.
