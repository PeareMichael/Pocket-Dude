# World Lab: AI Sim — Master Product Specification

**Status:** Owner-approved product direction with implementation and readiness gates still open.  
**Authority:** This document defines product intent. The Master Roadmap defines staged delivery; supporting technical records may elaborate but must not silently expand this scope.

## 1. Product purpose

World Lab: AI Sim is a mobile-first platform for creating, entering, observing and experimenting with digital worlds, with autonomous agents introduced in later generations. The first product goal is a genuine, usable 3D world experience—not a disposable mock-up, not a full scientific research suite, and not a feature-heavy conventional game.

## 2. Accepted foundations

- Build a genuine spatial 3D world from the beginning.
- **Generation One uses a first-person viewpoint only.** Do not use the older top-down camera direction for Generation One.
- Do not show a player body, avatar or hands in Generation One.
- Keep reusable world data, simulation/domain rules, save schemas and migrations, and other portable foundations independent of the rendering engine wherever practical.
- Godot 4.8 is approved as the initial production engine. Keep engine-specific rendering, physics, scenes, input and plugins behind practical boundaries where justified.
- Design the first experience mobile-first and local-first; cloud services must not be mandatory for the initial local experience.
- **Generation One** is one basic house containing a bed and a sofa, with one basic garden outside.
- **Generation Two** primarily addresses debugging, testing feedback, fixes and general improvements identified by the owner while testing Generation One.
- Generations Three and Four continue the same owner-test-and-improve cycle. Their detailed scope is evidence-led and is not precommitted.
- No AI people or agents appear in Generation One. Autonomous agents are a later-generation capability.

## 3. Initial user outcomes

### Generation One — first-person house and garden

The first playable build should let a user:
- Launch the Android application and enter the small property.
- Explore the house and garden using simple first-person walking and looking.
- See the basic house, a bed and a sofa inside, and the basic garden outside.
- Explore without a visible player body, avatar or hands.
- Save and reopen the supported property state.
- Understand essential loading status and errors.

Keep this first property deliberately small. No AI people or agents, neighbourhood, world editor, multiplayer, cloud dependency, complex needs/behaviours, or extensive content is part of Generation One. Do not add unconfirmed interactions or simulation controls as mandatory features.

### Generation Two — test-led improvement

Use the owner's actual Generation One testing findings as the primary input. Reproduce and prioritise defects, make agreed or clearly evidenced general improvements, and regression-test the existing experience. Do not introduce unrelated features merely because they were listed in an older roadmap.

### Generations Three and Four — continued stabilisation

Continue the same cycle of owner testing, findings, prioritised fixes/improvements, implementation and regression testing. Decide exact additions from observed results and owner feedback when those generations are planned.

## 4. Long-term scope boundaries

The wider product may progressively add autonomous agents, world creation/customisation, richer environments, advanced intelligence, experimentation, scientific capabilities and safe extension mechanisms. These are future capabilities, not Generation One requirements.

The product must preserve a path to future viewpoints and engine migration without implementing speculative systems prematurely. A future engine change may require adaptation or rebuilding of engine-specific rendering, physics, scenes, shaders, plugins and tooling.

## 5. Product quality attributes

- **Correctness:** authoritative world/domain state is not accidentally controlled by rendering frame rate.
- **Usability:** simple first-person mobile navigation and clear status/error feedback for the first property.
- **Performance:** establish budgets from representative-device measurements.
- **Reliability:** robust save/reopen, recovery and visible error handling appropriate to supported data.
- **Portability:** documented, versioned world data and migration paths.
- **Privacy/security:** least privilege, safe import handling and user control of data.
- **Continuity:** later generations preserve working behaviour and compatible user data unless an intentional, documented and tested migration is approved.

## 6. Device and delivery strategy

Use measured Android export, installation, stability, memory, graphics and performance evidence. Do not claim device compatibility before testing. Develop the World Lab installer/update system alongside the application. Verify the first APK installation and, before calling updates complete, verify a genuine in-place update and preservation/migration of supported property data.

## 7. Product details still to finalise

The following details must not be silently invented:
- Exact house layout and room count.
- Exact garden layout and content beyond the basic garden requirement.
- Whether the bed or sofa has any interaction in Generation One.
- Whether a simulation clock is needed for the first property.
- Detailed walk/look control mapping and accessibility options.
- Supported Android OS/API range and evidence-based device tiers.
- Production application ID and signing identity.

Resolve routine reversible technical details autonomously. Escalate material product, cost, platform, privacy or long-term ownership decisions under the Decision and Approval Policy.

## 8. Authority and change control

If this specification conflicts with an older supporting technical document, apply the latest owner-approved product decisions and update the supporting record explicitly. Material product-scope changes require owner approval and a roadmap impact assessment. Record accepted changes in this specification, roadmap and decision log as appropriate.

## 9. Completion status

This is a product-direction record. It does not certify implementation, Android export, installation, device compatibility, a playable build, or acceptance of any generation.
