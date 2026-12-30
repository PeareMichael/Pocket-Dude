# World Lab: AI Sim — Master Roadmap, Milestones and Delivery Timeline

**Repository:** `World Lab: AI Sim` (repository slug temporarily `Pocket-Dude`)  
**Branch:** `prereq/worldlab-installer-update-foundation` (isolated working branch)  
**Document status:** Planning baseline recorded; implementation has not started or been verified by this document.  
**Product direction:** Generation One is a genuine first-person 3D house-and-garden experience. Godot 4.8 is the approved initial production engine.  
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
- **Preserve end-state integrity:** early deliverables must be genuine compatible parts of the intended World Lab simulator, not disposable mock-ups or 2D substitutes.
- **Continuous evidence:** every increment has acceptance checks, test results, known limitations and a recorded next step.

This is not a commitment to implement every advanced scientific capability in the first release.

## 2. Accepted product and architecture decisions

### 2.1 Initial visual direction — first-person 3D

**Accepted current direction:** Build a genuine 3D property experience viewed in first person for Generation One. The first generation contains one basic house, a bed and sofa inside, and one basic garden outside. Do not show a player body, avatar or hands. No AI people or agents appear in Generation One.

Godot 4.8 is approved as the initial production engine. Preserve reusable simulation/domain rules, world data, save schemas and migrations, AI logic, asset sources and delivery/update contracts independently of the engine wherever practical. Put Godot-specific rendering, physics, scenes, input and plugins behind practical boundaries where justified. A future engine change may still require adapting or rebuilding engine-specific components.

Future viewpoints, autonomous agents and broader environments remain possible later capabilities; they are not Generation One requirements.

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
| 0 | Specification, architecture and baseline | Agreed scope, approved Godot 4.8 production-engine direction, architecture, test strategy and repository baseline |
| 1 | Core simulation foundation | A real 3D-capable world state that advances, saves, loads and can be tested without the renderer |
| 2 | Later agent and simulation capabilities | Autonomous-agent foundations for later generations; not a Generation One or Generation Two prerequisite |
| 3 | Interactive first-person property experience | **Generation One house-and-garden property, enterable and testable on Android** |
| 4 | World creation and customisation | Users create, edit, configure, save and import/export worlds |
| 5 | Advanced artificial life and intelligence | Pluggable and comparable agent approaches; expanded behaviours and populations |
| 6 | Experimentation laboratory | Defined, repeatable and inspectable experiment runs |
| 7 | Scientific research capabilities | Responsible measurements, analysis, validation and traceable reports |
| 8 | Advanced and scalable simulation platform | Measured performance improvements and optional advanced execution modes |
| 9 | Open research and extension ecosystem | Documented, permissioned extension and research ecosystem |

### Playable world generations — progressive product delivery

World Lab is delivered as a succession of genuine playable generations. Each generation improves the same continuing simulator, is independently usable and tested, and becomes the foundation for the next. The first playable generation and its first three user-test-and-improve successors are the immediate priority and must reach the user's physical Android device as soon as sound engineering and verified quality permit.

A generation is a real playable build, not a mock-up, isolated demo or a promise that a large stage is complete. Each named generation may contain several small releases. Deliver coherent improvements as soon as they are ready; do not wait for every feature in a generation before delivering a useful increment.

**The first ten generations**

- **Generation One — first-person house and garden.** Launch on Android and explore one basic house containing a bed and sofa, with one basic garden outside, using first-person walking and looking. No visible body/avatar/hands and no AI people/agents. Keep exact layout and any additional interactions out of scope unless separately approved.
- **Generation Two — owner-led debugging and improvements.** Preserve Generation One and use the owner's actual testing feedback to fix defects, improve usability and strengthen reliability. Do not add unrelated features.
- **Generation Three — continued stabilisation.** Continue the user-test → findings → prioritised fixes/improvements → regression-test cycle. Decide any additions from observed needs.
- **Generation Four — foundation consolidation.** Continue the same evidence-led improvement cycle, preserving working features and compatible data. Expand only when the existing foundation is dependable and testing shows a clear need.
- **Later generations — progressive capability expansion.** Introduce autonomous agents, world creation, richer environments and advanced simulation only after the first four-generation foundation cycle and according to the later roadmap.
- **Social Later agent-enabled generation — introduce relationships and groups.** Add agent communication, social relationships, cooperation, competition and group behaviour where supported by clear simulation rules.
- **Dynamic Ecosystem — connect life and environment.** Add interacting needs, resources, lifecycle and population dynamics, and emergent environmental effects.
- **Experiment World — make behaviour testable.** Add configurable scenarios, repeatable runs, saved settings, event histories and comparable measurements.
- **Expanded World — improve scale and capability.** Increase world/population capacity and performance against measured bottlenecks; improve compatibility, stability, recovery and data migration.
- **Open World Lab — enable safe extension and research.** Add documented extension interfaces, governed integrations, exportable research data and responsible sharing controls.

These are capability descriptions, not fixed calendar releases. The product remains one continuing simulator. Preserve previous working features and supported world data unless an intentional, documented and tested migration or replacement is required.

**Acceleration rule for the first two generations**

The immediate goal is to get Generation One installed and working on a physical Android device as soon as practically possible. Prioritise a thin vertical slice:
- Prove the selected engine can export, install and run a representative 3D scene on the target device.
- Implement the smallest authoritative world state and simulation step needed by the playable slice.
- Add first-person walking and looking through the approved house and garden.
- Include only the house, bed, sofa and basic garden required by the approved scope.
- Implement only the minimum reliable application state, persistence and failure feedback needed for a complete usable property.
- Test on the physical device early; fix issues that block reliable use before expanding scope.
- Use owner testing of Generation One to define Generation Two fixes and improvements. Do not assume autonomous agents belong in Generation Two.

Do not delay the first playable build for advanced AI, world editing, large populations, extensive content, research tools, sophisticated physics or the complete long-term automation vision. Do not compromise genuine 3D simulation, authoritative state, data integrity or essential quality checks. Any shortcut must be explicit, reversible where possible and tested.

**Development system is an enabling workstream, not a competing product gate**

The World Lab development system is included in this roadmap and is developed alongside the simulator foundations. Its minimum complete operational core is required to plan and execute work safely, preserve state, manage dependencies and approvals, run bounded tests, record evidence and recover from interruption. It comprises WL Dev, WLCC, WLDM, WLEAS and the minimum integrated development workflow.

Build and verify only the minimum core needed for reliable project execution before expanding automation. Continue improving the development system alongside playable generations. Advanced integrations, broad parallel execution, predictive planning and analytics are added when actual project needs justify them. The development system must not become an excuse to postpone Generation One or Later agent-enabled generation.

**How technical stages support playable delivery**

The technical stages remain capability workstreams, but the playable generations take precedence for sequencing. Do not let future agent or research capability stages delay the approved first property.
- Complete minimum WL-0 readiness, including the minimum development-system core, technical decisions, build/test path and required safety/evidence controls.
- Start normal production implementation only after the existing WL-0 readiness gate is passed.
- Build a thin vertical slice joining the minimum property/world data, Godot 4.8 presentation, first-person walking/look, Android application flow and necessary persistence. Deliver Generation One as soon as its acceptance checks pass.
- Defer autonomous-agent implementation until a later generation; it is not a parallel prerequisite for Generation One.
- Continue world creation, intelligence, ecosystems, experiments, research, scaling and extensibility as upgrades to the same playable simulator.
- Parallelise only work with stable interfaces and verified dependencies.

Stages describe engineering capability. Playable generations describe what the user can actually run and experience. Neither should be confused with the other, and advanced later-stage capabilities are not prerequisites for the first two generations.

### First playable world target

**Generation One** is the earliest playable generation. It is delivered through the minimum compatible world/property, presentation, input, persistence and Android-delivery increments as soon as the WL-0 readiness gate and required technical dependencies permit. It does not depend on autonomous-agent completion. Generations Two to Four are owner-test-and-improve cycles before broader capability expansion. Installer implementation proceeds alongside the app, not as a separate pre-development gate.

The minimum Generation One experience is:
- Launch the Android application and enter one genuine 3D house-and-garden property.
- Explore using simple first-person walking and looking.
- See the bed and sofa inside the house and the basic garden outside.
- No visible body, avatar or hands; no AI people or agents.
- Save and reopen the supported property state.
- See clear loading, status and error feedback.
- Pass physical-device installation, usability, stability and performance checks based on evidence.

Autonomous agents are not a prerequisite for Generation One and are not automatically assigned to Generation Two. Generation One must nevertheless use portable foundations that can support later agent capabilities; do not create a disposable renderer-only prototype.

The earlier rough 10–14 week suggestion was made against a previous product direction. **It is not a committed estimate for the 3D direction.** Stage 0 must produce a realistic estimate after engine/device feasibility checks and a vertical-slice plan. No calendar delivery date is approved yet.

## 4. Milestone and work-phase breakdown

Each milestone is a deliverable checkpoint, not simply a time period. Split large milestones into the smallest coherent increments that can be independently built, tested and demonstrated. A milestone moves through: **Planned → In progress → Implemented → Tested → Verified → Accepted**. Use Blocked, Deferred or Superseded where appropriate. Do not mark a milestone accepted without evidence. A verified increment may be delivered while its parent milestone or stage remains In progress.

### Stage 0 — Specification, architecture and project baseline

**Purpose:** Establish product scope, technical direction, interfaces, delivery plan and evidence rules before implementation.

**Work phases and milestones**
- **S0.1 — Repository and decision recovery:** inspect the repository, identify existing files and branches, recover project decisions, identify gaps and contradictions.
- **S0.2 — Product scope and first-world definition:** document initial user journey, mobile-first constraints, initial release scope, non-goals and the Stage 3 enterable-world acceptance target.
- **S0.3 — 3D feasibility and technology evaluation:** compare suitable 3D engine/rendering options against mobile support, performance, licensing, export/build workflow, development environment and long-term portability. The [Stage 0 Engine and Android Feasibility Review](STAGE_0_ENGINE_AND_ANDROID_FEASIBILITY.md) records the initial Godot/Unity/Unreal comparison and bounded prototype plan. Godot 4.8 is approved as the initial production engine; feasibility CI evidence exists, while physical-device compatibility still requires testing.
- **S0.4 — Architecture baseline:** document simulation core, spatial/world model, agent runtime, persistence, rendering, camera, input, UI and diagnostics boundaries and interfaces.
- **S0.5 — Data and future-proofing baseline:** define versioned world/entity/agent formats, migrations, save/load, portability and extension boundaries.
- **S0.6 — Test and delivery strategy:** define component, integration, acceptance, regression, performance, compatibility, security and manual device test methods.
- **S0.7 — Risk and roadmap baseline:** record dependencies, technical risks, assumptions, milestone acceptance criteria, decision log and progress tracker.

**Testing and gate:** review requirements for consistency; validate the chosen engine with a small technical feasibility prototype or documented evidence; test build/export on the intended device class where possible; review architecture boundaries and testability. Stage 0 is accepted only when decisions, risks, interfaces, scope and test criteria are recorded and read-back verified.

### WL-0 — Project Foundation & Development Readiness (pre-implementation readiness milestone)

WL-0 is the expanded preparation milestone that completes the foundations before normal simulation implementation. It does not replace or renumber the ten delivery stages above, and it preserves the existing S0.1–S0.7 records as traceable sub-work. Its full authority, four-system model, deliverables and exit gate are defined in [World Lab Development Framework and WL-0](WORLD_LAB_DEVELOPMENT_FRAMEWORK.md).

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
| WL-0.15 | Minimum Complete End-to-End Development System (P0 prerequisite) | A usable, verified core operating loop with shared task/dependency state, the three WLCC controls, approval safeguards, recovery, evidence and one bounded end-to-end workflow; advanced capabilities are staged later |
| WL-0.14 | Final readiness review (final WL-0 gate) | Review all WL-0 exit evidence after WL-0.15A–C and all other required work packages; disposition critical blockers before authorising normal Stage 1 implementation |

WL-0 work runs in dependency order, with parallel work only where inputs and interfaces are stable. Numeric identifiers are permanent references, not instructions to execute tasks strictly by number: prerequisites govern the actual sequence. WL-0.15 is intentionally listed before WL-0.14 because it is a prerequisite to the final readiness review. Bounded feasibility prototypes are permitted to answer material technical questions; they are not production simulation implementation. **WL-0.15 is a P0 critical-path prerequisite, but its WL-0 scope is deliberately the minimum complete operational core—not every advanced capability in the long-term WL-ADE specification.** Its required first increment is a coherent loop that can recover project state, select dependency-ready authorised work, track shared tasks/dependencies/approvals/evidence, operate the three WLCC workflows against that shared state, pause at protected decisions, recover from interruption, verify results and complete one bounded end-to-end workflow. This core must be integrated and validated before WL-0.14 can pass. Advanced parallel execution, broad integrations, sophisticated predictive planning, analytics and other capabilities are added progressively in the stages where evidence shows they are needed. Keep the existing WL-0.13 and WL-0.14 identifiers unchanged; WL-0.15 remains appended for traceability. Normal simulation implementation begins only after the complete WL-0 exit gate is passed. WL-0 status and evidence are tracked in [Project Progress and Risk Register](PROJECT_PROGRESS_AND_RISK_REGISTER.md).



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
- **WL-0.15C — Verified development loop:** select an authorised ready task, execute a bounded change, test it, handle a failure safely, update evidence/state, recover from checkpoint and demonstrate a protected-action pause. This is the minimum complete WL-0.15 deliverable and must pass before WL-0.14.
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

### Stage 2 — Autonomous-agent capability foundation (later-generation workstream)

**Purpose:** Build reusable autonomous-agent capabilities for a later generation, after the first four owner-test-and-improve generations. This technical workstream is not the same as playable Generation Two and must not delay Generation One. This stage is not a prerequisite for Generation One. After Stage 1 world-state interfaces are stable, agent foundations may be developed alongside the Generation One presentation work where dependencies permit; integrate them into the accepted playable baseline afterwards.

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

**Testing and gate:** test agent lifecycle and each perception/action interface independently; use controlled scenarios to test decision rules; test multiple agents, boundaries, invalid actions and population updates; verify event records against actual state changes; test that agent behaviour does not depend on rendering; measure agent CPU/memory costs. Stage 2 acceptance requires multiple agents to coexist, perceive relevant state, act within permitted rules and produce inspectable outcomes. This acceptance establishes the agent capability for Later agent-enabled generation; it does not delay or gate Generation One.

### Stage 3 — Interactive first-person property experience: first enterable world

**Purpose:** Make the real simulation understandable and engaging for people to enter and explore.

**Incremental usable deliverables**
- **D3-A — Visible 3D world preview:** render the actual Stage 1 world state; this is a visual preview, not yet the first playable world.
- **D3-B — Navigable world:** mobile-friendly camera and touch navigation, with entity inspection.
- **D3-C — Interactive world:** connect basic user interactions and simulation controls to the real Stage 1 world; autonomous agents are not required for this checkpoint.
- **D3-D — Generation One candidate:** save/load, pause/resume/step/speed and clear status/error feedback work together in the small playable world.
- **D3-E — Generation One release checkpoint:** stabilised, regression-tested build meeting the Generation One acceptance criteria, including physical-device validation. Only D3-E satisfies the earliest playable-generation target. Later agent-enabled generation follows by integrating the Stage 2 agent capability.

**Work phases and milestones**
- **S3.1 — Mobile application shell:** launch flow, world loading, basic navigation and error/status surfaces.
- **S3.2 — First-person 3D presentation:** use Godot 4.8 to render the basic house, its bed and sofa, and the basic garden. No agent presentation is part of Generation One.
- **S3.3 — First-person navigation:** implement simple first-person looking and walking with touch-friendly controls; no top-down zoom/rotation controls.
- **S3.4 — Player presentation boundary:** no visible player body, avatar or hands in Generation One. Do not implement entity selection/inspection unless separately approved.
- **S3.5 — Basic interaction:** interact with agreed world objects through validated simulation actions. Agent interaction is added for Later agent-enabled generation.
- **S3.6 — Simulation controls:** pause, resume, single-step and speed controls with clear status.
- **S3.7 — Generation One candidate:** combine the 3D presentation, Stage 1 simulation core, navigation, object interaction, persistence and simulation controls into a playable test build.
- **S3.8 — Stabilisation and acceptance:** fix defects, retest and record the Generation One evidence pack.

**Testing and gate:** test renderer-to-simulation state consistency; camera controls, touch input and selection; inspect world-entity information; agent inspection is added for Later agent-enabled generation; test interactions and simulation controls; verify the world remains correct at different rendering frame rates; test save/reload; conduct manual usability and performance checks on target devices; run full regression after fixes. **Stage 3 acceptance is the first point at which the user can enter and explore the 3D simulation world.** A prototype that merely renders a scene without the real simulation and authoritative world state does not satisfy this milestone. Autonomous-agent systems are required for Later agent-enabled generation, not Generation One.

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

- The first product experience is an interactive first-person **3D** simulator, not a conventional game or full research suite.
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
- Accepted direction: genuine first-person 3D from the beginning.
- First enterable-world target: Stage 3, after the Stage 0–2 foundations.
- Continuous component, integration, acceptance, regression and device testing throughout delivery.
- Full ten-stage work-phase and milestone sequence.

**Not claimed by this roadmap:**
- No software implementation or playable world is claimed.
- No milestone or stage is claimed implemented, tested, verified or accepted. The approved engine decision and planning updates do not certify a playable build or physical-device compatibility.
- Godot 4.8 is approved as the initial production engine; production device validation remains outstanding.
- No calendar delivery date is committed.
- No 10–14 week estimate is carried forward as a 3D commitment.

**Next actions:**
1. Complete the remaining WL-0 work packages, including WL-0.15 as a P0 prerequisite, and record evidence for each; then pass the WL-0.14 final readiness review.
2. Complete physical-device feasibility and retain the approved Godot 4.8 engine decision and complete physical-device validation.
3. Finalise architecture, system interfaces, data formats, test plan, risks and realistic estimates.
4. Pass the WL-0 readiness gate before normal simulation implementation.
5. Deliver Generation One as the earliest playable build, then Later agent-enabled generation with autonomous agents, and continue improving the same simulator through the remaining named generations.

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


## Owner-approved Generation One scope and first-four-generation foundation cycle — updated 2026-12-30

This section records the latest owner-approved scope for the playable generations. It supersedes older first-person, visible-avatar, broad-world and first-generation agent descriptions elsewhere in this historical roadmap. Preserve the existing technical stage and WL-0 identifiers and gates; this is a product-scope refinement, not a claim that implementation has begun.

### Generation One — one basic house and garden

Generation One is deliberately tiny and must be a complete, genuinely usable first property rather than a general world. Its entire content scope is:
- One basic 3D house.
- A simple interior containing a bed and a sofa.
- A basic garden outside the house.

The garden is the only outside environment in this generation. Do not expand it into a neighbourhood, wider world, ecosystem or large environment. Do not add autonomous agents, complex behaviours, world-building tools, extensive furniture/content, advanced simulation systems or decorative scope merely to make the first build look larger. Include only the minimum controls, interaction, persistence, diagnostics and technical foundations required to make this small property work reliably and to test it. Use the approved first-person 3D direction and keep portable world/domain state separate from presentation.

### Generation Two — debug and improve the first property

Generation Two is primarily a quality and refinement generation. The user will test Generation One and identify issues and desired general improvements. Use that real feedback to debug defects, fix usability problems, improve existing house/garden features and strengthen reliability. Do not assume a predetermined feature list or add unrelated new systems. Preserve the Generation One experience and data compatibility while correcting and improving it.

### Generations Three and Four — consolidate the foundation through testing

The first four generations form a deliberate foundation-building cycle. After each usable build, the user tests it; findings are recorded, prioritised and addressed in the next generation. Generations Three and Four continue this feedback-led process: improve, stabilise, simplify where needed, and expand only when testing shows that the existing foundation is dependable and a specific addition is worthwhile. Their detailed scope is intentionally determined by the evidence and user findings from the earlier generations, rather than invented in advance.

### Required development loop for the first four generations

- Deliver a small, complete, usable generation.
- Let the user test the actual build.
- Record observed defects, friction, requested improvements and evidence.
- Prioritise fixes and general improvements before adding scope.
- Implement the next bounded improvement set.
- Run regression tests across both new and existing behaviour; fix failures before continuing.
- Preserve compatible architecture, save data and working features.
- Expand only when the current foundation is sufficiently stable and the user-tested need is clear.

This approach is intended to establish a solid base early and reduce total development time by preventing defects and weak design decisions from compounding across later generations. It does not waive WL-0 readiness, technical validation, physical-device testing, acceptance evidence or existing approval boundaries.

**Status and evidence boundary:** This is an approved roadmap/scope change only. It does not mean Generation One has been implemented, built, installed, tested or accepted. Existing WL-0 and production-readiness statuses remain unchanged.


## Owner-approved Generation One scope change — 2026-12-30 (supersedes earlier environment descriptions)

The owner has changed Generation One from the previously approved house-and-garden environment to a deliberately tiny world containing **one chair only**. This is the current authoritative Generation One content decision and supersedes every earlier roadmap, milestone, acceleration-rule or acceptance description that calls for a house, bed, sofa or garden.

**Generation One playable-world scope**
- One tiny, genuine 3D world.
- One chair as the only required world object.
- First-person viewpoint with simple walking and looking.
- No house, bed, sofa or garden.
- No visible player body, avatar or hands.
- No AI people or agents.
- No extra objects, interactions or features unless separately approved.

**Mandatory delivery requirement — actual installer**
Generation One must include a real, working World Lab Android installer, not merely an updater, update template, installer specification or dashboard mock-up. The installer must provide a genuine first-install path for the World Lab APK using Android's normal user-confirmed package installation flow. Reusable update infrastructure remains part of the shared delivery foundation, but does not substitute for the installer. Do not claim installer acceptance until its implementation, build and installation flow have been tested with evidence. Android may require the user to confirm installation; silent installation is not promised.

**Generation One completion gate**
Both deliverables are mandatory: (1) a playable first-person tiny 3D world containing the single chair; and (2) the actual working Android installer capable of installing the World Lab application. The app and installer must be integrated into one coherent delivery path. A playable game without the installer, or an installer UI/specification without a working install flow, is not Generation One completion.

The existing WL-0 readiness gate remains in force. This scope change does not waive WL-0.15, WL-0.14 or any required build, security, device and evidence controls. Any time-boxed sprint is an implementation attempt, not authority to bypass readiness or claim unverified results.

**Estimate basis for the requested 69-minute sprint (planning estimate, not a promise):**
- Scope/branch and acceptance alignment: 5 minutes.
- Minimal chair-world scene and first-person movement: 15 minutes.
- Native Android installer adaptation and narrow Godot launch/bridge: 25 minutes.
- Build/package integration and automated checks: 12 minutes.
- Read-back, evidence capture and remaining-risk report: 12 minutes.
Total: 69 minutes. These are optimistic work allocations, not measured elapsed time or guaranteed completion. The installer integration and Android build are the highest-risk items; physical-device installation may exceed the sprint and must remain explicitly unverified until tested.

**Status at decision:** owner-approved scope and acceptance update only. It does not assert that the chair world, installer, APK, build, installation or device test has been implemented or passed. Existing WL-0 readiness status is unchanged.
