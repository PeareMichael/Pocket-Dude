# World Lab: AI Sim — Master Roadmap, Milestones and Delivery Timeline

**Repository:** `World Lab: AI Sim` (repository slug temporarily `Pocket-Dude`)  
**Branch:** `main`  
**Document status:** Living roadmap; reconciled with owner-approved Generation One scope, Godot 4.8 direction and narrowed prerequisite policy on 2026-12-30.  
**Product direction:** Genuine 3D simulation from the beginning; current Generation One presentation is first-person with no visible player body.  
**Timeline basis:** Dependency-ordered delivery sequence. Calendar dates and duration estimates remain provisional until Stage 0 evaluates the engine, target devices, team capacity and technical risks.

## 1. Purpose and guiding principle

World Lab: AI Sim is an interactive, expandable simulation environment for creating and exploring living digital worlds populated by autonomous intelligent agents.

The simulator is the product. The initial experience should be visual, accessible, mobile-first and engaging, while the underlying systems support increasingly sophisticated simulations, controlled experiments and, over time, responsible scientific research.

Build a capable interactive simulator through small, complete, usable increments. Establish sound foundations once, keep systems modular and compatible, and expand capabilities only when a real product or engineering need justifies them. Scientific capabilities should grow from these foundations rather than requiring the platform to be rebuilt.

**Overarching delivery principles — apply to every stage and subsystem:**
- **Build Once, Expand Progressively:** establish the smallest sound foundation that supports the approved end-state; add advanced capability when it becomes necessary; avoid both throwaway foundations and speculative overbuilding.
- **Incremental Usable Deliverables:** deliver working, testable outcomes at meaningful checkpoints throughout development. Do not make the user wait for an entire stage when a smaller coherent result can be built, verified and demonstrated safely.
- **Minimum complete, not minimum quality:** each increment must be coherent, usable for its stated purpose, maintainable, tested and honest about limitations.
- **Design for extension, not premature implementation:** define stable interfaces and migration paths where justified, but do not build unused frameworks, integrations or advanced automation in advance.
- **Preserve end-state integrity:** early deliverables must be genuine compatible parts of the intended top-down 3D simulator, not disposable mock-ups or 2D substitutes.
- **Continuous evidence:** every increment has acceptance checks, test results, known limitations and a recorded next step.

This is not a commitment to implement every advanced scientific capability in the first release.

## 2. Accepted product and architecture decisions

### 2.1 Initial visual direction — top-down 3D

**Historical baseline:** Genuine 3D from project inception remains accepted. The earlier top-down presentation is superseded for Generation One by the owner-approved first-person, no-visible-player-body experience. Do not build a 2D world with 3D-looking artwork or plan a later 2D-to-3D conversion.

The initial 3D experience is expected to include:
- 3D terrain and environment geometry.
- 3D buildings, objects and world elements.
- Spatial positions, movement, collision/interaction rules and agent perception appropriate to the chosen simulation model.
- A mobile-friendly top-down camera, with practical zoom and rotation controls.
- A first-person viewpoint with no visible player body for Generation One.
- Autonomous agents that act within the same authoritative simulation world.

Godot 4.8 is the accepted initial engine direction. Renderer, physics and device-performance choices remain evidence-led; keep the simulation core engine-independent.

### 2.2 Separation of simulation and presentation

Keep authoritative simulation state and rules independent of rendering, UI, input and camera presentation. The simulation must be capable of running without the interactive renderer when needed. Rendering frame rate must not determine simulation correctness.

### 2.3 Future viewpoint flexibility

Use clear interfaces between world state, spatial simulation, agent systems, input and rendering. This should make future camera modes or alternative presentations possible without rebuilding the simulation core. Additional viewpoints are future capability, not a requirement for the first playable milestone.

### 2.4 Other guiding principles

- Simulator-first; not a conventional game-first project.
- Mobile-first usability and measured device performance.
- Modular evolution and documented interfaces.
- Scientific integrity: distinguish simulation events, agent-reported beliefs, derived measurements and researcher interpretations.
- Reproducibility where possible: record configurations, versions, inputs and random seeds; document nondeterminism honestly.
- Portability and user control through documented, versioned data formats and export paths.
- Incremental delivery: every stage produces testable evidence.
- Security, privacy, resilience and recovery from the beginning.
- Evidence-based completion; code written alone does not make a milestone complete.

## 3. Master project timeline

The project retains ten dependency-oriented product stages, but delivery inside each stage is split into smaller usable increments. Work may overlap only when interfaces and dependencies are stable. A stage is a body of capability, not a requirement to withhold all deliverables until its final gate. Stage gates must not be bypassed for claims of stage acceptance, but verified intermediate deliverables may be released or demonstrated before the full stage is accepted.

| Stage | Workstream | Main delivery outcome |
|---|---|---|
| 0 | Specification, architecture and baseline | Agreed scope, 3D technical direction, architecture, test strategy and repository baseline |
| 1 | Core simulation foundation | A real 3D-capable world state that advances, saves, loads and can be tested without the renderer |
| 2 | Living world and autonomous agents | Multiple agents perceive, decide and act in the world |
| 3 | Interactive simulator experience | **First enterable, navigable and testable first-person 3D simulation world** |
| 4 | World creation and customisation | Users create, edit, configure, save and import/export worlds |
| 5 | Advanced artificial life and intelligence | Pluggable and comparable agent approaches; expanded behaviours and populations |
| 6 | Experimentation laboratory | Defined, repeatable and inspectable experiment runs |
| 7 | Scientific research capabilities | Responsible measurements, analysis, validation and traceable reports |
| 8 | Advanced and scalable simulation platform | Measured performance improvements and optional advanced execution modes |
| 9 | Open research and extension ecosystem | Documented, permissioned extension and research ecosystem |

### Playable world generations — progressive product delivery

World Lab is delivered as a succession of genuine playable generations. Each generation improves the same continuing simulator, is independently usable and tested, and becomes the foundation for the next. The first two generations are the immediate priority and must reach the user's physical Android device as soon as sound engineering and verified quality permit.

A generation is a real playable build, not a mock-up, isolated demo or a promise that a large stage is complete. Each named generation may contain several small releases. Deliver coherent improvements as soon as they are ready; do not wait for every feature in a generation before delivering a useful increment.

**The first ten generations**

- **First Steps — the earliest playable 3D world.** Launch on a target Android device; enter and navigate a genuine top-down 3D environment; see real terrain and a small set of objects; inspect basic world information; perform a simple meaningful interaction; pause/resume and control simulation speed; save and reopen a simple world. Keep the world deliberately small. Autonomous agents, world-building tools and complex ecosystems are deliberately excluded from this first target.
- **Living World — the first autonomous life.** Preserve First Steps and add a small population of autonomous agents in the same authoritative world. Agents move, perceive nearby surroundings, make basic decisions and act. Users can inspect agents and observe behaviour. Include simple agent/environment interactions and dependable persistence.
- **World Builder — shape the world.** Add practical tools to place, move, edit and remove supported terrain features, objects and simple structures, then save and reopen customised worlds.
- **Richer Environment — make worlds varied.** Add useful terrain types, environmental conditions, resources and object behaviours with visible simulation effects.
- **Smarter Agents — deepen individual intelligence.** Improve perception, memory, goals, decision-making and adaptive behaviour; make internal state and behaviour inspectable.
- **Social Living World — introduce relationships and groups.** Add agent communication, social relationships, cooperation, competition and group behaviour where supported by clear simulation rules.
- **Dynamic Ecosystem — connect life and environment.** Add interacting needs, resources, lifecycle and population dynamics, and emergent environmental effects.
- **Experiment World — make behaviour testable.** Add configurable scenarios, repeatable runs, saved settings, event histories and comparable measurements.
- **Expanded World — improve scale and capability.** Increase world/population capacity and performance against measured bottlenecks; improve compatibility, stability, recovery and data migration.
- **Open World Lab — enable safe extension and research.** Add documented extension interfaces, governed integrations, exportable research data and responsible sharing controls.

These are capability descriptions, not fixed calendar releases. The product remains one continuing simulator. Preserve previous working features and supported world data unless an intentional, documented and tested migration or replacement is required.

**Acceleration rule for the first two generations**

The immediate goal is to get First Steps installed and working on a physical Android device as soon as practically possible, then follow with Living World without rebuilding the foundations. Prioritise a thin vertical slice:
- Prove the selected engine can export, install and run a representative 3D scene on the target device.
- Implement the smallest authoritative world state and simulation step needed by the playable slice.
- Add top-down camera navigation and touch controls.
- Add a small real terrain area and a few inspectable objects.
- Add one meaningful interaction, essential simulation controls, save/reopen and clear failure feedback.
- Test on the physical device early; fix issues that block reliable use before expanding scope.
- Once First Steps is stable, add a minimal autonomous-agent loop, visible inspection and simple environment interaction to deliver Living World.

Do not delay the first playable build for advanced AI, world editing, large populations, extensive content, research tools, sophisticated physics or the complete long-term automation vision. Do not compromise genuine 3D simulation, authoritative state, data integrity or essential quality checks. Any shortcut must be explicit, reversible where possible and tested.

**Development system is an enabling workstream, not a competing product gate**

The World Lab development system is included in this roadmap and is developed alongside the simulator foundations. Its minimum complete operational core is required to plan and execute work safely, preserve state, manage dependencies and approvals, run bounded tests, record evidence and recover from interruption. It comprises WL Dev, WLCC, WLDM, WLEAS and the minimum integrated development workflow.

Build and verify only the minimum core needed for reliable project execution before expanding automation. Continue improving the development system alongside playable generations. Advanced integrations, broad parallel execution, predictive planning and analytics are added when actual project needs justify them. The development system must not become an excuse to postpone First Steps or Living World.

**How technical stages support playable delivery**

The existing technical stages remain capability workstreams, but they must be sequenced around the earliest playable outcomes rather than treated as large blocks that all need to finish first:
- Complete minimum WL-0 readiness, including the minimum development-system core, technical decisions, build/test path and required safety/evidence controls.
- Start each approved playable increment when its essential dependencies and safeguards are ready; do not require blanket completion of every WL-0 work package first.
- Build a thin vertical slice joining world state, simulation stepping, 3D presentation, touch navigation, basic interaction and persistence. Deliver First Steps as soon as its acceptance checks pass.
- Develop the autonomous-agent foundation as a parallel workstream only where stable interfaces permit; integrate it after First Steps to deliver Living World.
- Continue world creation, intelligence, ecosystems, experiments, research, scaling and extensibility as upgrades to the same playable simulator.
- Parallelise only work with stable interfaces and verified dependencies.

Stages describe engineering capability. Playable generations describe what the user can actually run and experience. Neither should be confused with the other, and advanced later-stage capabilities are not prerequisites for the first two generations.

### First playable world target

**Generation One** is the earliest playable generation. It is the one-chair, first-person experience defined in the current owner-approved scope and proceeds as soon as the essential dependencies for each increment are ready; it does not wait for blanket completion of WL-0 or Stage 2 agents. **Generation Two** follows with owner-feedback-led debugging and general improvements.

The minimum First Steps experience is:
- Launch the Android application and enter a functioning, genuine top-down 3D simulation world.
- Navigate the world using mobile-friendly touch controls.
- View and inspect real terrain and a small set of world entities.
- Perform at least one meaningful interaction that changes authoritative simulation state.
- Pause, resume, step and adjust simulation speed.
- Save and reload the supported world state without loss.
- See clear loading, status and error feedback.
- Pass the agreed physical-device installation, usability, stability and performance checks for the target device.

Autonomous agents are not a prerequisite for First Steps. They are the defining new capability of Living World, the second generation. First Steps must nevertheless use the same extensible simulation architecture that Living World will extend; do not create a disposable renderer-only prototype.

The earlier rough 10–14 week suggestion was made against the previous 2D assumption. **It is not a committed estimate for the 3D direction.** Stage 0 must produce a realistic estimate after engine/device feasibility checks and a vertical-slice plan. No calendar delivery date is approved yet.

## 4. Milestone and work-phase breakdown

Each milestone is a deliverable checkpoint, not simply a time period. Split large milestones into the smallest coherent increments that can be independently built, tested and demonstrated. A milestone moves through: **Planned → In progress → Implemented → Tested → Verified → Accepted**. Use Blocked, Deferred or Superseded where appropriate. Do not mark a milestone accepted without evidence. A verified increment may be delivered while its parent milestone or stage remains In progress.

### Stage 0 — Specification, architecture and project baseline

**Purpose:** Establish product scope, technical direction, interfaces, delivery plan and evidence rules before implementation.

**Work phases and milestones**
- **S0.1 — Repository and decision recovery:** inspect the repository, identify existing files and branches, recover project decisions, identify gaps and contradictions.
- **S0.2 — Product scope and first-world definition:** document initial user journey, mobile-first constraints, initial release scope, non-goals and the Stage 3 enterable-world acceptance target.
- **S0.3 — 3D feasibility and technology evaluation:** compare suitable 3D engine/rendering options against mobile support, performance, licensing, export/build workflow, development environment and long-term portability. The [Stage 0 Engine and Android Feasibility Review](STAGE_0_ENGINE_AND_ANDROID_FEASIBILITY.md) records the initial Godot/Unity/Unreal comparison and bounded prototype plan. Godot 4.8 is the accepted initial engine direction. Existing prototype and CI evidence remains limited; renderer choice, device compatibility and performance require physical-device validation.
- **S0.4 — Architecture baseline:** document simulation core, spatial/world model, agent runtime, persistence, rendering, camera, input, UI and diagnostics boundaries and interfaces.
- **S0.5 — Data and future-proofing baseline:** define versioned world/entity/agent formats, migrations, save/load, portability and extension boundaries.
- **S0.6 — Test and delivery strategy:** define component, integration, acceptance, regression, performance, compatibility, security and manual device test methods.
- **S0.7 — Risk and roadmap baseline:** record dependencies, technical risks, assumptions, milestone acceptance criteria, decision log and progress tracker.

**Testing and gate:** review requirements for consistency; validate the chosen engine with a small technical feasibility prototype or documented evidence; test build/export on the intended device class where possible; review architecture boundaries and testability. Stage 0 is accepted only when decisions, risks, interfaces, scope and test criteria are recorded and read-back verified.

### WL-0 — Project Foundation & Development Readiness (pre-implementation readiness milestone)

WL-0 is the expanded project-foundation workstream. It does not replace or renumber the ten delivery stages above, and preserves S0.1–S0.7 records as traceable sub-work. Under the owner decision dated 2026-12-30, resolve essential foundations incrementally; completion of every WL-0 package is not a blanket prerequisite for Generation One. See [World Lab Development Framework and WL-0](WORLD_LAB_DEVELOPMENT_FRAMEWORK.md).

| ID | Work package | Required outcome |
|---|---|---|
| WL-0.1 | Finalise WL Dev | Adopt the World Lab Development Standard |
| WL-0.2 | Specify/establish WLCC | Usable command-centre menu, workflows and approval boundaries |
| WL-0.3 | Establish WLEAS | Initial risk register, assurance process and review triggers |
| WL-0.4 | Establish WLDM | Task/dependency/status model, traceability and continuity |
| WL-0.5 | Complete Master Specs and roadmap | Consistent authoritative product and delivery records |
| WL-0.6 | Define simulation systems/modules | Responsibilities, ownership, inputs/outputs and test boundaries |
| WL-0.7 | Map architecture/dependencies/interfaces | Contracts, data ownership and dependency graph |
| WL-0.8 | Define end-state feature requirements | Staged capability catalogue and acceptance traceability |
| WL-0.9 | Evaluate/select technology | Bounded comparative evidence and explicit owner decision |
| WL-0.10 | Mobile feasibility/performance | Physical-device evidence and measured budgets/limitations |
| WL-0.11 | Development/build/test/data infrastructure | Reproducible build/test/export path and versioned data strategy |
| WL-0.12 | Security/quality/continuity/governance | Security, licensing, recovery, quality and continuity procedures |
| WL-0.13 | Define first playable milestone | Vertical-slice scope, dependencies and acceptance plan |
| WL-0.15 | Minimum Complete End-to-End Development System (P0 enabling workstream; not a blanket Generation One prerequisite) | A usable, verified core operating loop with shared task/dependency state, the three WLCC controls, approval safeguards, recovery, evidence and one bounded end-to-end workflow; advanced capabilities are staged later |
| WL-0.14 | Final readiness review (final WL-0 gate) | Review all WL-0 exit evidence after WL-0.15A–C and all other required work packages; disposition critical blockers before authorising normal Stage 1 implementation |

WL-0 work runs in dependency order, with parallel work only where inputs and interfaces are stable. Numeric identifiers are permanent references, not instructions to execute tasks strictly by number: prerequisites govern the actual sequence. WL-0.15 is intentionally listed before WL-0.14 to show its dependency relationship for that broader review; neither is a blanket prerequisite to beginning Generation One. Bounded feasibility prototypes are permitted to answer material technical questions; they are not production simulation implementation. **WL-0.15 is a P0 enabling workstream, not a global Generation One gate; its intended core is deliberately the minimum complete operational foundation—not every advanced capability in the long-term WL-ADE specification.** Its required first increment is a coherent loop that can recover project state, select dependency-ready authorised work, track shared tasks/dependencies/approvals/evidence, operate the three WLCC workflows against that shared state, pause at protected decisions, recover from interruption, verify results and complete one bounded end-to-end workflow. This core remains an important development-system workstream, but the owner has narrowed the Generation One prerequisite policy: only essential development-system capabilities needed for the next safe increment block that increment. Do not hold Generation One behind completion of the entire WL-0.15 design or full WL-0.14 review. Advanced parallel execution, broad integrations, sophisticated predictive planning and analytics are progressive enhancements. Keep the existing WL-0.13 and WL-0.14 identifiers unchanged; WL-0.15 remains appended for traceability. Generation One implementation may proceed incrementally once the essential foundations for the specific work are ready; the full WL-0.14 gate is not a blanket prerequisite. WL-0 status and evidence are tracked in [Project Progress and Risk Register](PROJECT_PROGRESS_AND_RISK_REGISTER.md).



#### Numbering and task-reference convention

Use one consistent hierarchy throughout the roadmap and progress records:

- **Stage** — major product delivery stage (for example, Stage 1).
- **Work package** — a governed body of work within a stage (for example, WL-0.7 or S1.3).
- **Deliverable checkpoint** — an independently testable outcome (for example, D1-B).
- **Execution task** — an actionable implementation, test or documentation task linked in WLDM to its parent work package and deliverable; give it a stable task ID rather than inventing a separate roadmap numbering scheme for every small action.
- **Evidence/acceptance record** — linked to the exact task and deliverable it proves.

Execution order follows explicit dependencies and acceptance criteria, not identifier sorting alone. Work phases and deliverable checkpoints are related but not interchangeable: each checkpoint must list or inherit the work phases it needs, and each execution task must point back to its parent work package and intended deliverable. A later checkpoint cannot be accepted while a required predecessor remains unverified.

#### WL-0.15 incremental delivery checkpoints

- **WL-0.15A — Shared operating foundation:** canonical work-item/status/dependency/approval/evidence records, recovery checkpoint and explicit authority boundaries.
- **WL-0.15B — Usable WLCC workflows:** Green Auto Continue, Amber Approval Sequence and Red Possible Future Problems & Fixes operating against the same verified state; conversational workflows must not be misrepresented as a persistent app UI.
- **WL-0.15C — Verified development loop:** select an authorised ready task, execute a bounded change, test it, handle a failure safely, update evidence/state, recover from checkpoint and demonstrate a protected-action pause. This is the intended minimum complete WL-0.15 deliverable; it is not a blanket prerequisite to begin bounded Generation One implementation. Apply the essential-capability rule recorded in the 2026-12-30 owner decision.
- **WL-0.15D — Progressive enhancements:** add tool integrations, broader lifecycle automation, parallel execution, advanced planning, metrics and predictive capabilities only when required by later work. These are not blanket prerequisites for WL-0 or Stage 1.

Each checkpoint has its own acceptance evidence. If an essential capability is unavailable in the current connected environment, record the limitation and safe manual fallback; do not claim automation that has not been exercised.

### Stage 1 — Core simulation foundation

**Purpose:** Build the smallest robust simulation core capable of representing and advancing a persistent world independently of its visual presentation.

**Incremental usable deliverables**
- **D1-A — Inspectable world kernel:** create a real 3D-capable world state with entities and spatial transforms; inspect it through tests or a simple diagnostic view.
- **D1-B — Advancing simulation:** advance the world through a controlled clock/step model and verify spatial/state changes independently of rendering.
- **D1-C — Persistent world:** save, reload, validate and recover a world without losing essential state.
- **D1-D — Integrated Stage 1 foundation:** combine the above with diagnostics and measured baseline performance. Each D1 increment is tested before the next is layered on.

**Work phases and milestones**
- **S1.1 — World and entity model:** world identity, coordinate/spatial representation, entity identity, transforms and state.
- **S1.2 — Simulation lifecycle:** clock, tick/update/event model, start/stop/step and deterministic ordering where supported.
- **S1.3 — Spatial rules:** initial movement, boundaries, collision or overlap policy and interaction resolution appropriate to the chosen engine.
- **S1.4 — Environment and object model:** basic 3D terrain/environment and object data, kept separate from visual assets where practical.
- **S1.5 — Persistence:** versioned save/load, snapshots, validation and recovery.
- **S1.6 — Diagnostics and baseline performance:** logging, error handling, profiling and initial CPU/memory/storage/battery measurements.

**Testing and gate:** test each model and state transition as soon as implemented; test spatial calculations and movement independently of rendering; test simulation pause/step/time behaviour; test save/load round trips, invalid data and recovery; run integration tests across world, spatial and persistence systems; capture device performance baseline. Stage 1 acceptance requires a world that can be created, advanced, saved, loaded and inspected with core logic running without the renderer.

### Stage 2 — Living world and autonomous agents (Second-generation capability foundation)

**Purpose:** Build the autonomous-agent capability for the Living World, the second playable generation. This stage is not a prerequisite for First Steps. After Stage 1 world-state interfaces are stable, agent foundations may be developed alongside the First Steps presentation work where dependencies permit; integrate them into the accepted playable baseline afterwards.

**Incremental usable deliverables**
- **D2-A — First autonomous agent:** one agent has identity, lifecycle, perception and a validated action loop in the real simulation.
- **D2-B — Observable behaviour:** expose its internal state/decisions and event outcomes sufficiently to inspect and debug behaviour.
- **D2-C — Small living population:** multiple agents interact with the environment and basic resources under controlled rules.
- **D2-D — Integrated living-world foundation:** persistence, event records and repeatable scenarios work across multiple agents.

**Work phases and milestones**
- **S2.1 — Agent identity and lifecycle:** spawn, initialise, update, deactivate and remove agents.
- **S2.2 — Perception:** define what an agent can sense and how observations are produced from authoritative world state.
- **S2.3 — Action and interaction:** define permitted actions, validation, action resolution and outcomes.
- **S2.4 — Behaviour baseline:** implement initial needs/internal state and a modest rule-based or utility-based decision baseline.
- **S2.5 — Memory baseline:** record relevant agent experience/state with defined persistence boundaries.
- **S2.6 — Multi-agent and resource interactions:** support multiple agents, basic resources and agent-to-agent/world interactions.
- **S2.7 — Event records and configuration:** make actions/outcomes inspectable and expose basic agent parameters.

**Testing and gate:** test agent lifecycle and each perception/action interface independently; use controlled scenarios to test decision rules; test multiple agents, boundaries, invalid actions and population updates; verify event records against actual state changes; test that agent behaviour does not depend on rendering; measure agent CPU/memory costs. Stage 2 acceptance requires multiple agents to coexist, perceive relevant state, act within permitted rules and produce inspectable outcomes. This acceptance establishes the agent capability for Living World; it does not delay or gate First Steps.

### Stage 3 — Interactive simulator experience: first enterable world

**Purpose:** Make the real simulation understandable and engaging for people to enter and explore.

**Incremental usable deliverables**
- **D3-A — Visible 3D world preview:** render the actual Stage 1 world state; this is a visual preview, not yet the first playable world.
- **D3-B — Navigable world:** mobile-friendly camera and touch navigation, with entity inspection.
- **D3-C — Interactive world:** connect basic user interactions and simulation controls to the real Stage 1 world; autonomous agents are not required for this checkpoint.
- **D3-D — First Steps candidate:** save/load, pause/resume/step/speed and clear status/error feedback work together in the small playable world.
- **D3-E — First Steps release checkpoint:** stabilised, regression-tested build meeting the First Steps acceptance criteria, including physical-device validation. Only D3-E satisfies the earliest playable-generation target. Living World follows by integrating the Stage 2 agent capability.

**Work phases and milestones**
- **S3.1 — Mobile application shell:** launch flow, world loading, basic navigation and error/status surfaces.
- **S3.2 — Top-down 3D presentation:** render the authoritative world through the selected 3D engine; display terrain, objects and simple structures. Agent presentation is added for Living World.
- **S3.3 — Camera and navigation:** implement top-down camera, zoom, rotation and touch-friendly movement/navigation.
- **S3.4 — User presence and selection:** implement a controllable avatar or other user presence if confirmed by the Stage 0 interaction design; select and inspect entities.
- **S3.5 — Basic interaction:** interact with agreed world objects through validated simulation actions. Agent interaction is added for Living World.
- **S3.6 — Simulation controls:** pause, resume, single-step and speed controls with clear status.
- **S3.7 — First Steps candidate:** combine the 3D presentation, Stage 1 simulation core, navigation, object interaction, persistence and simulation controls into a playable test build.
- **S3.8 — Stabilisation and acceptance:** fix defects, retest and record the First Steps evidence pack.

**Testing and gate:** test renderer-to-simulation state consistency; camera controls, touch input and selection; inspect world-entity information; agent inspection is added for Living World; test interactions and simulation controls; verify the world remains correct at different rendering frame rates; test save/reload; conduct manual usability and performance checks on target devices; run full regression after fixes. **Stage 3 acceptance is the first point at which the user can enter and explore the 3D simulation world.** A prototype that merely renders a scene without the real simulation and authoritative world state does not satisfy this milestone. Autonomous-agent systems are required for Living World, not First Steps.

### Stage 4 — World creation and customisation

**Incremental usable deliverables**
- **D4-A — Editable world baseline:** create and save a world using a basic editor workflow.
- **D4-B — Useful world-building tools:** terrain, environment, objects and structures can be placed and changed.
- **D4-C — Configurable worlds:** rules, starting conditions, agent types and templates can be configured and validated.
- **D4-D — Portable world packages:** import/export and migrations preserve supported world data.

**Work phases and milestones**
- **S4.1 — World editor foundation:** create/edit mode and safe separation from live simulation.
- **S4.2 — Terrain and environment editing:** place or modify terrain and environmental features.
- **S4.3 — Object and structure placement:** add, move, configure and remove world objects/buildings.
- **S4.4 — Rules and starting conditions:** configure world rules, initial resources and starting state.
- **S4.5 — Agent configuration:** create and configure agent types and starting populations.
- **S4.6 — Templates and presets:** reusable, versioned world templates.
- **S4.7 — Validation and assisted generation:** validate worlds; natural-language generation may propose configurations with preview and user confirmation before applying.
- **S4.8 — Import/export and migration:** portable world packages and documented format migrations.

**Testing and gate:** test each editor operation and undo/validation behaviour; test invalid configurations; round-trip export/import; test migration from prior supported versions; verify generated suggestions are not applied without confirmation. Acceptance requires users to create and modify worlds without source edits and preserve them through documented formats.

### Stage 5 — Advanced artificial life and intelligence

**Incremental usable deliverables**
- **D5-A — Pluggable intelligence boundary:** a stable agent-intelligence interface with conformance tests.
- **D5-B — Additional behaviour capability:** introduce one additional approach and compare it against the baseline.
- **D5-C — Expanded life systems:** add memory, learning, social or population capabilities in justified, independently tested increments.
- **D5-D — Controlled comparison:** compare supported approaches with documented resource use, limitations and reproducible scenarios.

**Work phases and milestones**
- **S5.1 — Pluggable agent intelligence interface.**
- **S5.2 — Additional behaviour approaches:** introduce behaviour trees, utility-based and other approaches incrementally.
- **S5.3 — Expanded memory and learning capabilities.**
- **S5.4 — Population variation, reproduction and inheritance models where appropriate.**
- **S5.5 — Communication, social interaction, cooperation and competition.**
- **S5.6 — Optional model/provider adapters and comparison tools.**
- **S5.7 — Safety, resource limits and model-specific limitations.**

**Testing and gate:** test each agent implementation against shared interface conformance tests; compare at least two distinct approaches under controlled equivalent conditions; measure resource usage; test provider failure, latency, costs and nondeterminism where external models are used; verify safety boundaries. Acceptance requires measured, documented behaviour rather than unsupported claims of learning or evolution.

### Stage 6 — Experimentation laboratory

**Incremental usable deliverables**
- **D6-A — Saved experiment definition:** define a question, configuration and variables.
- **D6-B — Inspectable experiment run:** execute and retain one run with its inputs, version and seed/configuration metadata.
- **D6-C — Repeatable trials:** run controlled repeats and compare outcomes.
- **D6-D — Exportable experiment package:** preserve observations, provenance and results for external inspection.

**Work phases and milestones**
- **S6.1 — Experiment definitions:** research question, hypothesis and configuration record.
- **S6.2 — Variables and controls:** independent, dependent and controlled variables.
- **S6.3 — Trial execution:** repeat trials, batch runs, seed/configuration capture.
- **S6.4 — Observation and measurement capture:** event and time-series records.
- **S6.5 — Checkpoints, branching and replay:** implement only where supported by the simulation model.
- **S6.6 — Comparison and export:** compare worlds/configurations and export experiment packages with provenance.

**Testing and gate:** test experiment definition validation; verify configuration/seed/version capture; compare repeated runs and document nondeterminism; test interrupted runs and export completeness; ensure results trace to their source run. Acceptance requires experiments to be defined, run, saved, inspected and exported with essential metadata.

### Stage 7 — Scientific research capabilities

**Incremental usable deliverables**
- **D7-A — Trusted measurement baseline:** documented units, definitions and data provenance.
- **D7-B — Validated analysis increment:** one analysis method tested against known fixtures.
- **D7-C — Traceable research report:** methods, assumptions, uncertainty, results and limitations linked to source runs.
- **D7-D — Interoperable research data:** export and reproducibility checks for supported datasets.

**Work phases and milestones**
- **S7.1 — Measurement and units:** documented measurement definitions and units.
- **S7.2 — Data quality and provenance:** quality checks and source traceability.
- **S7.3 — Analysis:** descriptive statistics and appropriate visual analysis.
- **S7.4 — Uncertainty and validation:** uncertainty reporting, calibration and reference-data validation where available.
- **S7.5 — Research reporting:** methods, assumptions, results and limitations.
- **S7.6 — Dataset interoperability and reproducibility assessment.**

**Testing and gate:** test calculations against known fixtures; validate units and data lineage; review statistical methods for the research question; test report traceability; verify uncertainty and limitations are communicated. Acceptance must not imply simulated findings prove real-world facts.

### Stage 8 — Advanced and scalable simulation platform

**Incremental usable deliverables**
- **D8-A — Measured bottleneck report:** profile real workloads and identify justified optimisation targets.
- **D8-B — Verified optimisation:** improve one measured bottleneck and compare against baseline.
- **D8-C — Scalable execution option:** add parallel, headless or server execution only where use cases and tests justify it.
- **D8-D — Compatibility and recovery evidence:** validate supported configurations, graceful fallback and interruption recovery.

**Work phases and milestones**
- **S8.1 — Profile and prioritise bottlenecks.**
- **S8.2 — Optimise measured hotspots and introduce fidelity levels where appropriate.**
- **S8.3 — Multi-scale and parallel execution where safe and useful.**
- **S8.4 — Optional GPU acceleration only when justified by measurements.**
- **S8.5 — Headless/server and long-running simulation modes.**
- **S8.6 — Resource scheduling, observability, interruption recovery and graceful hardware fallback.**
- **S8.7 — Compatibility and scale verification.**

**Testing and gate:** compare against recorded performance baselines; stress-test resource limits and recovery; verify headless execution without renderer; compare parallel results for correctness; test supported hardware configurations. Distributed execution is not a prerequisite unless profiling and use cases justify it.

### Stage 9 — Open research and extension ecosystem

**Incremental usable deliverables**
- **D9-A — Extension contract:** documented, versioned API and conformance tests.
- **D9-B — Safe reference extension:** a sample external extension runs within defined permissions and resource limits.
- **D9-C — Developer integration kit:** SDK, examples and compatibility guidance.
- **D9-D — Governed ecosystem capability:** sharing/discovery, provenance, trust and deprecation controls where justified.

**Work phases and milestones**
- **S9.1 — Extension/plugin interface and SDK.**
- **S9.2 — Versioned public APIs and conformance suite.**
- **S9.3 — Sandboxed execution, permissions and resource limits.**
- **S9.4 — Scientific module, model and data integration interfaces.**
- **S9.5 — Sharing, discovery, provenance and trust information.**
- **S9.6 — Compatibility, governance and deprecation process.**

**Testing and gate:** build a reference external extension; run API conformance tests; test permission boundaries, isolation and resource limits; inspect provenance and compatibility; verify import/export. Acceptance requires a third-party developer to build and test an extension within enforced security boundaries.

## 5. Continuous testing and retesting schedule

Testing is continuous. It does not wait until a stage is nearly finished. Every incremental deliverable has its own acceptance checks and evidence; the parent milestone/stage gate remains separate. A deliverable may be demonstrated as usable while later increments continue, provided its stated scope and limitations are explicit.

For **every component or feature**:
1. Define expected behaviour and acceptance checks before or alongside implementation.
2. Build the smallest component.
3. Run component/unit tests immediately.
4. Record the result and any defect.
5. Fix defects and rerun the failed tests.
6. Run relevant regression tests to ensure the fix did not break earlier behaviour.
7. Integrate with dependent components only when component checks are stable.
8. Run integration tests across the connected systems.
9. Run manual/device checks when touch, rendering, usability or hardware behaviour cannot be adequately automated.
10. Run stage acceptance tests and record evidence before requesting stage acceptance.

### Required test layers

| Test layer | When it runs | What it proves |
|---|---|---|
| Design/acceptance review | Before implementation and when requirements change | Requirements are testable and the expected result is clear |
| Component/unit test | Immediately after each component is built or changed | Individual logic and boundaries behave correctly |
| Integration test | As soon as connected components are available; repeated after integration changes | Interfaces and data flows work together |
| Simulation correctness test | Every relevant simulation/world/agent change | Simulation outcomes do not depend on rendering frame rate and follow defined rules |
| Persistence/data test | Whenever formats, saves, loads or migrations change | Data integrity, compatibility and recovery |
| UI/device/manual test | At each usable UI increment and on candidate builds | Touch controls, camera, readability, usability and device behaviour |
| Performance test | Establish baseline in Stage 1; repeat after major features and optimisations | CPU, memory, storage, battery and frame/simulation performance remain within measured budgets |
| Security/privacy test | At design review and whenever permissions, extensions, integrations or data handling change | User data and simulation integrity are protected |
| Regression test | After every defect fix and before milestone/stage acceptance | Previously working behaviour remains intact |
| Acceptance test | At each milestone and stage gate | The deliverable meets its stated acceptance criteria |

### Defect workflow

Record each defect with: identifier, affected milestone, reproduction steps, expected result, actual result, severity, evidence, fix reference and retest result. A defect is not closed merely because code changed: the reproduction must be retested and relevant regression checks must pass.

### Evidence required

For each milestone retain, as applicable:
- Commit or change reference.
- Test command/procedure and environment/device.
- Pass/fail result.
- Screenshots, short recordings, logs or test output where useful.
- Known defects and limitations.
- Performance measurements and comparison baseline.
- Acceptance decision and reviewer.

## 6. Cross-cutting requirements

These apply throughout all stages:
- **Data and compatibility:** version world, entity, agent, model and experiment formats; define migrations/deprecation; preserve user data; provide export paths.
- **Scientific integrity:** distinguish observations, derived metrics and interpretations; record assumptions, parameters, provenance and limitations; validate before real-world applicability claims.
- **Reliability:** test save/load, recovery and corrupted-data handling; use snapshots/backups appropriate to data value; prevent silent data loss.
- **Security and privacy:** least privilege, extension isolation, credential protection, user export/deletion controls and clear sharing boundaries.
- **Performance:** measurable CPU, memory, storage, battery and network budgets for supported device classes; profile before optimising; graceful fallback; no mandatory cloud for the initial local experience.
- **Accessibility and usability:** approachable controls, progressive disclosure, readable information and accessible interaction.
- **Governance:** architecture decision records, risks, dependencies, acceptance evidence and clear separation of proposed, approved, implemented, tested, verified and accepted states.

## 7. Future capability areas

Candidate expansion areas, not initial-release commitments:
- Biology and organism modelling.
- Ecology and environmental systems.
- Psychology and cognition.
- Sociology and group behaviour.
- Economics and resource systems.
- Physics and physical modelling.
- Chemistry and reaction systems.
- Mathematics and complex systems.
- Computer science and distributed systems.
- Artificial intelligence and learning research.
- Digital-twin-style representations using real-world data.
- AI-assisted research planning and analysis.

Each discipline requires its own assumptions, units, validation methods, domain standards and limitations. A generic world mechanic is not automatically a validated scientific model.

## 8. Stage gates and definition of done

A stage is not complete merely because code has been written. Every stage must satisfy:
1. Deliverables are implemented or explicitly deferred.
2. Functional acceptance criteria are demonstrated.
3. Relevant automated tests pass.
4. Manual checks are recorded where automation is insufficient.
5. Performance and compatibility implications are assessed.
6. Security and data-integrity implications are assessed.
7. Documentation is updated.
8. Known limitations and remaining risks are recorded.
9. Evidence is linked from the progress tracker.
10. Status changes only after evidence is reviewed.

Status vocabulary: Proposed, Planned, In progress, Blocked, Implemented, Tested, Verified, Accepted, Deferred, Superseded. Do not use “complete” as a substitute for tested, verified or accepted.

## 9. Initial project guardrails

- The first product experience is an interactive top-down **3D** simulator, not a conventional game or full research suite.
- Build a small but real simulation core before adding broad complexity.
- Do not require cloud services for basic local simulation.
- Do not tie simulation correctness to rendering frame rate.
- Do not make one AI model or provider mandatory.
- Do not claim scientific validity without domain-specific validation.
- Do not introduce distributed computing before profiling demonstrates a need.
- Do not implement every scientific discipline in the initial release.
- Preserve world and experiment data through documented migrations.
- Treat generated configurations as proposals until validated and explicitly applied.
- Keep future capabilities visible without making them blockers for the first enterable world.

## 10. Master supporting project records

- [World Lab Development Framework and WL-0](WORLD_LAB_DEVELOPMENT_FRAMEWORK.md) — WL Dev, WLCC, WLEAS, WLDM, traceability and WL-0 exit gate.
- [Full End-to-End Autonomous Development System](DEVELOPMENT/FULL_END_TO_END_AUTONOMOUS_DEVELOPMENT_SYSTEM.md) — complete lifecycle coverage, autonomous operating loop, authority boundaries, maturity levels and end-to-end proof requirements.

The Stage 0 master records now established alongside this roadmap are:
- [Master Product Specification](MASTER_PRODUCT_SPECIFICATION.md) — authoritative initial product intent, outcomes, scope and non-goals.
- [Master Technical Architecture](MASTER_TECHNICAL_ARCHITECTURE.md) — logical subsystem boundaries and Stage 0 technology-selection criteria; no engine is preselected.
- [First Enterable World Acceptance Criteria](FIRST_ENTERABLE_WORLD_ACCEPTANCE.md) — testable Stage 3 outcome and evidence requirements.
- [Project Progress and Risk Register](PROJECT_PROGRESS_AND_RISK_REGISTER.md) — active Stage 0 tasks, repository baseline, risks, pending decisions and evidence ledger.
- [3D Engine and Android Feasibility Review](STAGE_0_ENGINE_AND_ANDROID_FEASIBILITY.md) — candidate comparison, Xperia L3 renderer implications and bounded prototype plan.
- [Technical Decision Log](DEVELOPMENT/TECHNICAL_DECISION_LOG.md) — accepted decisions and material technical trade-offs.
- [Development standards](DEVELOPMENT/) — execution, testing, approvals, recovery and efficiency rules.

Additional specialist standards (data/experiment, agent/AI, scientific evolution, security/reliability and future capabilities) should be added when their relevant Stage 0 design work is ready. Avoid creating empty documents merely to increase document count. The Master Product Specification remains authoritative for product intent; supporting records elaborate it and must not silently redefine it.

## 11. Current status and next actions

**Recorded in this roadmap:**
- Project identity: World Lab: AI Sim.
- Repository slug is temporary and will be renamed; it is not a product identity.
- Accepted direction: genuine top-down 3D from the beginning.
- First enterable-world target: Stage 3, after the Stage 0–2 foundations.
- Continuous component, integration, acceptance, regression and device testing throughout delivery.
- Full ten-stage work-phase and milestone sequence.

**Not claimed by this roadmap:**
- No software implementation or playable world is claimed.
- No milestone or stage is claimed implemented, tested, verified or accepted.
- No engine has yet been selected by this document.
- No calendar delivery date is committed.
- No 10–14 week estimate is carried forward as a 3D commitment.

**Next actions:**
1. Continue WL-0 preparation progressively; prioritise the essential foundations needed for the next approved playable increment. WL-0.15 remains an enabling workstream, not a blanket Generation One gate.
2. Complete physical-device feasibility and present the production engine decision for owner approval.
3. Finalise architecture, system interfaces, data formats, test plan, risks and realistic estimates.
4. Begin bounded Generation One implementation when its essential scope, architecture, build/install, data-safety and verification dependencies are ready; do not wait for the full WL-0.14 review.
5. Deliver First Steps as the earliest playable build, then Living World with autonomous agents, and continue improving the same simulator through the remaining named generations.

---
*This roadmap is a planning baseline. Repository commit/read-back verification establishes that this version is saved; it does not establish implementation progress or stage acceptance.*

## 12. Development governance and owner-input menu

All planning, execution, testing, milestone reviews and owner-input requests are governed by the project development standards in `docs/DEVELOPMENT/`.

The [Smart Development Menu](DEVELOPMENT/SMART_DEVELOPMENT_MENU.md) is the required interaction policy whenever owner input is needed. It must present functional selectable conversational controls wherever supported, with precise action labels and a text-reply fallback. Approval is never inferred from silence or a generic acknowledgement. Routine authorised technical work should continue without unnecessary interruptions.

The [Autonomous Development Workflow](DEVELOPMENT/AUTONOMOUS_DEVELOPMENT_WORKFLOW.md) governs task selection, continuous execution, blocker handling, controlled parallel work and session recovery. The [Decision and Approval Policy](DEVELOPMENT/DECISION_AND_APPROVAL_POLICY.md) preserves the distinction between autonomous technical decisions and owner-controlled product/protected decisions.

These documents define conversational workflow requirements. They do not claim that an in-app menu, persistent toggles or background execution has already been implemented.


## 13. Provisional Android hardware targets and compatibility strategy

**Status: Provisional engineering recommendation, not a locked minimum specification.** These tiers guide Stage 0 feasibility tests and early performance profiling. Do not exclude older devices or finalise support commitments until representative-device testing and the selected engine's requirements have been checked.

| Tier | Initial target | Expected experience |
|---|---|---|
| Legacy compatibility | Sony Xperia L3-class hardware (3GB RAM, entry-level CPU/GPU) | Reduced graphics quality, smaller worlds and lower agent populations; best-effort compatibility subject to engine/API feasibility |
| Minimum supported candidate | Android device with 6GB RAM | Reduced-to-standard settings, subject to measured performance |
| Primary development target | Modern Android device with 8GB RAM | Main feature and performance-development baseline |
| Enhanced tier | Android device with 12GB+ RAM | Higher visual quality, larger worlds and/or more agents where profiling supports it |

### Legacy-device strategy

Keep the Sony Xperia L3 in the test matrix as a low-end compatibility device, not as the device that dictates the architecture or full simulation scale. Its limited memory and entry-level graphics/compute capability make it unsuitable as the sole primary development target for a genuine 3D simulation with autonomous agents. Actual compatibility depends on the selected engine, Android version/API support, graphics backend and device-specific driver capabilities; Stage 0 must verify these rather than assume them.

Where feasible, provide scalable quality and workload controls, including lower terrain/object detail, reduced visual effects and draw distance, and configurable agent/population limits. Preserve the underlying simulation rules and agent decision logic when reducing visual quality. If the device cannot run the selected engine or required graphics API, document that as a compatibility limitation rather than silently weakening the product architecture.

### Stage 0 validation requirements

- Verify the Xperia L3's actual OS/build, graphics API and engine compatibility before making a support promise.
- Test launch, world loading, basic navigation, save/load and a small representative 3D scene.
- Measure frame rate, memory use, CPU/GPU load, thermal behaviour, battery impact and stability during sustained use.
- Compare the same test scenario on representative 6GB and 8GB devices; use a 12GB+ device as a scaling reference where available.
- Establish evidence-based quality presets and agent-population limits; do not invent fixed limits before profiling.
- Keep the 6GB minimum and 8GB primary target provisional until these tests are complete.

The architectural requirement is to scale rendering fidelity and simulation workload independently where technically appropriate. Lowering graphics settings must not fundamentally change the intelligence or correctness of the simulation; reducing agent counts may reduce the scale of the experiment, and must be made visible to the user.


## Current owner-approved Generation One scope and first-four-generation foundation cycle — 2026-12-30

This dated section is the controlling scope for playable generations and supersedes every earlier conflicting description in this roadmap, including top-down camera, avatar, house-and-garden and bed/sofa assumptions. See the [Master Product Specification](MASTER_PRODUCT_SPECIFICATION.md), [First Playable Vertical Slice](FIRST_PLAYABLE_VERTICAL_SLICE.md), [First Enterable World Acceptance](FIRST_ENTERABLE_WORLD_ACCEPTANCE.md) and [Project Master Record](PROJECT_MASTER_RECORD.md).

### Generation One — one-chair first-person world

Generation One is deliberately tiny:
- One genuine 3D world containing **one chair only**.
- First-person viewpoint.
- No visible player body.
- Working Android touch movement.
- Approach and sit on the chair.

Do not add a house, garden, bed, sofa, extra furniture, agents, world editor, multiplayer, cloud dependency or unrelated decorative content. The same underlying world/simulation/save foundations must remain extensible without implementing future systems prematurely. Godot 4.8 is the accepted initial engine direction; keep simulation/world/save/AI logic engine-independent behind adapters.

### Generation Two — debug and improve from owner feedback

Generation Two uses actual owner testing findings to debug defects, improve usability and reliability, and fix general issues. Preserve working movement, sitting, first-person presentation, the single-chair scope and compatible data. Do not assume a predetermined feature list or add unrelated systems.

### Generations Three and Four — consolidate through testing

Continue the user-test → findings → prioritised fixes/improvements → regression-test cycle. Determine detailed scope from evidence and owner feedback rather than inventing it in advance. Expand only when the foundation is dependable and a specific addition is worthwhile.

### Required development loop

- Deliver a small, complete, usable build.
- Let the owner test the actual build.
- Record defects, friction, requested improvements and evidence.
- Prioritise reliability and existing-feature fixes before adding scope.
- Implement the next bounded improvement set.
- Regression-test both changed and inherited behaviour.
- Preserve compatible architecture, data and working features.
- Expand only when testing demonstrates a worthwhile need.

**Status and evidence boundary:** The owner has confirmed movement and sitting work perfectly in the phone-installed build and WLU-001 component/version verification passed. This is functional evidence, not formal acceptance of every Generation One criterion. See the Project Master Record for release and CI evidence.


## 2026-12-30 owner decision reconciliation — controlling amendments

This section is the latest authority where any earlier roadmap paragraph, table, stage description, work package or acceptance note conflicts with it.

1. **Generation One:** one chair only; first-person; no visible player body; Android touch movement; user can sit on the chair. The older top-down, house, bed, sofa and garden descriptions are historical and must not be used as current requirements.
2. **Engine:** Godot 4.8 is the accepted initial engine direction. This does not certify renderer compatibility or measured performance on every target. Keep simulation/world/save/AI logic engine-independent behind adapters.
3. **Prerequisites:** the owner narrowed the former broad WL-0 prerequisite. Do not require completion of every WL-0 package, all WL-0.15 capabilities or the WL-0.14 final gate before useful Generation One work. Resolve essential foundations as needed: approved scope, stable interfaces, build/install path, signing/update integrity, data safety, relevant tests and recovery. A missing essential safety/correctness dependency blocks the affected operation, not all unrelated work.
4. **Generation Two:** owner-feedback-led debugging and general improvements; preserve working Generation One behaviour and compatible data.
5. **Evidence:** WLU-001 is separately verified as installed and component/version checked on the owner's phone; owner-confirmed movement and sitting work perfectly. This does not equal formal Generation One acceptance or prove untested performance, data-preservation or recovery criteria.
6. **WL-0 tracking:** retain historical WL-0 identifiers and progress evidence, but mark the broad all-packages-before-Generation-One gate as superseded by this narrower, incremental prerequisite policy. Do not falsely mark WL-0 complete.

The older roadmap content remains useful as long-term architectural context only where it does not conflict with these amendments.

---

## Controlling owner-approved continuation rule — 2026-12-30

**Continue from the current working World Lab version until Generation Three. Do not restart, reset, replace, downgrade or fork a new application baseline.** The existing one-chair world, movement and sitting remain the foundation. V0.0.1 means a review/reconciliation checkpoint only; it is not an application version or replacement baseline. Confirm the exact current source/build identifiers during that checkpoint.

After review/reconciliation, deliver three separate, small compatible updates on top of the latest accepted working version:
1. **Universal GRAB and carry only:** reusable/object-agnostic pickup and carry of the can. No throwing or hitting in this increment.
2. **Pick up and throw:** extend the accepted GRAB/carry capability to throw the can.
3. **Hit the can off the table:** extend the interaction so the user can pick up, throw and hit/knock the can off the table.

The table and can are additions to the existing one-chair world, not a replacement. Preserve first-person presentation, no visible player body, movement, sitting, Android touch usability and every previously accepted interaction. Do not combine the increments or begin Generation Three until all three are implemented, tested and reviewed.

**Mandatory update reliability rule through Generation Three:** every update must be built from the latest accepted baseline, remain narrowly scoped, pass build/package/version metadata checks, pass installer/update detection and installation checks (including safe file/stream closure and replacement), pass targeted and inherited-feature regression tests, and be physically verified on the owner's device when required. A failed check blocks promotion: retain the last known-good version, repair the failure, rebuild and retest. Only evidence-backed, verified updates become the next accepted baseline. Do not claim installation, publication or acceptance without evidence.

Apply **Small → Complete → Improve → Expand**. Keep signing identity and existing compatible data; preserve approval boundaries for merge, signing, release/publication, deployment and installation.
