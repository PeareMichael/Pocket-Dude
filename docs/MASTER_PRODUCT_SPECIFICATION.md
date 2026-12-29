# World Lab: AI Sim — Master Product Specification

**Status:** Stage 0 baseline; scope is subject to the owner approval policy.  
**Authority:** This document defines product intent. The Master Roadmap defines staged delivery; supporting technical records may elaborate but must not silently expand this scope.

## 1. Product purpose

World Lab: AI Sim is a mobile-first, interactive platform for creating, entering, observing and experimenting with living digital worlds populated by autonomous agents. The first product goal is a genuine, usable 3D simulator—not a full scientific research suite and not a conventional game.

## 2. Accepted foundations

- Build a genuine spatial 3D simulation from the beginning, initially viewed from a top-down camera.
- Include 3D terrain, buildings, objects and spatially aware agents.
- Keep authoritative simulation state and rules independent of rendering, camera, UI and input presentation.
- Design the first experience mobile-first.
- **First Steps** is the earliest playable generation, delivered through the minimum compatible Stage 1 and Stage 3 increments after WL-0 readiness; it does not wait for Stage 2 autonomous agents.\n- **Living World** is the immediate second generation, integrating the Stage 2 autonomous-agent foundation into the accepted First Steps world.
- Preserve local-first operation for the basic simulation; cloud services must not be mandatory for the initial local experience.
- Keep future viewpoints, disciplines and extension capabilities possible through clean boundaries, without implementing speculative systems early.

## 3. Initial user outcomes

**First Steps — earliest playable generation**

The first playable build should let a user:
- Launch the application and enter a functioning genuine top-down 3D world.
- Navigate the world using practical mobile touch controls.
- See and inspect real terrain and a small set of world objects.
- Perform at least one meaningful interaction that changes authoritative world state.
- Pause, resume, step and adjust simulation speed.
- Save and reload the essential supported world state.
- Understand status, errors and any measured device limitations.

Keep this first world deliberately small. Autonomous agents, world editing, complex ecosystems and research tools are not prerequisites for First Steps.

**Living World — immediate second generation**

Build on the same playable world and add a small population of autonomous agents that perceive nearby conditions, make basic decisions and act. Let the user inspect agents and observe their behaviour, including simple interactions with the environment. Preserve the First Steps controls, navigation and persistence.

This is the intended delivery sequence, not a claim that either generation already exists.

## 4. Initial scope boundaries

### Included in the staged plan
- 3D world representation, terrain/environment, objects and spatial rules.
- Autonomous agents with inspectable perception/action outcomes.
- Interactive top-down mobile presentation and basic controls.
- Save/load and versioned data.
- World creation/customisation after the first enterable world.
- Experimentation, measurement and scientific capabilities in later stages.

### Not an initial-release commitment
- A validated scientific model of every discipline.
- All future camera modes or platforms.
- Distributed/server simulation, GPU acceleration or massive populations.
- Mandatory cloud accounts, external AI providers or paid services.
- Unbounded natural-language world generation or automatic application of generated changes.
- Every candidate future capability listed in the roadmap.

## 5. Product quality attributes

- **Correctness:** simulation results do not depend on render frame rate.
- **Usability:** touch-first navigation, readable inspection and understandable controls.
- **Performance:** establish budgets from representative-device measurements.
- **Reliability:** robust save/load, recovery and visible error handling.
- **Portability:** documented, versioned world data and export paths.
- **Privacy/security:** least privilege, safe import handling and user control of data.
- **Scientific integrity:** label assumptions, measurements, provenance and limitations; simulated results do not prove real-world claims.

## 6. Device strategy

The provisional hardware tiers and Xperia L3 compatibility approach are recorded in Master Roadmap Section 13 and TDR-003. They are Stage 0 test targets, not final support promises. Do not lock minimum RAM, quality presets or population limits before evidence.

## 7. Product decisions still open in Stage 0

- First 3D engine/rendering pipeline and Android export workflow.
- First-world interaction details, including whether a user avatar/presence is needed.
- Supported Android OS/API range and evidence-based device tiers.
- Initial world scale, agent count and quality presets.
- Local persistence format and migration policy.
- Accessibility and orientation requirements.

Resolve routine technical details autonomously where reversible. Escalate material product, cost, platform, privacy or long-term ownership decisions under the Decision and Approval Policy.

## 8. Authority and change control

If this specification conflicts with a supporting technical document, preserve this product intent and resolve the inconsistency explicitly. Material product-scope changes require owner approval and a roadmap impact assessment. Record accepted changes in this specification, roadmap and decision log as appropriate.

## 9. Completion status

This is a Stage 0 product baseline. It does not certify engine feasibility, implementation, a playable world, or acceptance of any stage.
