# World Lab: AI Behaviour Map

**Project:** World Lab: AI Sim  
**Status:** Living evidence register  
**Started:** 2026-12-30

## Purpose

Record what a human-controlled test subject has actually demonstrated in the world, what remains untested, and how observations can inform equivalent AI capabilities. This is an evidence map, not a list of assumed abilities.

The human-controlled subject is the first experimental subject used to map how an embodied agent can perceive and affect the world. Where possible, the human and AI control layers must use the same underlying world capabilities, constraints and validation rules. The AI must not be granted a fictional version of physical reality.

Record separately what the subject could perceive, what information was available, the action attempted, applicable conditions, what the world actually did, how the result was verified, and what may reasonably be learned. An agent explanation or expected outcome is not proof of success.

## Behaviour categories

- **Locomotion and viewpoint:** movement, orientation, approach distance, reach and navigation.
- **Object interaction — INTERACT:** use an object's designed function without taking physical possession. Example: use a chair to sit, then stand.
- **Object manipulation — GRAB:** take physical hold of a suitable object, maintain possession while moving it, then release it. GRAB is a universal physical manipulation capability, not a generic interaction command or can-specific action.
- **Placement and support:** release an object at a location and determine whether a surface supports it and whether it remains stable.
- **Perception and object understanding:** detect objects/surfaces and determine relevant properties such as type, position, dimensions, graspability, mass, support suitability and state. Do not assume the AI knows properties that the world has not exposed.
- **State, memory and learning:** record observations/outcomes, retain relevant state and distinguish observations from memories and interpretations.
- **Planning and action selection:** select goals, sequence actions, check constraints, attempt actions and respond to outcomes.

## Control vocabulary

| Capability | Meaning | Example |
|---|---|---|
| **INTERACT** | Request an object's designed function; does not imply possession. | Use chair to sit or stand. |
| **GRAB** | Universal capability to take hold of and physically manipulate a graspable object. | Pick up and carry a can. |
| **RELEASE / PLACE** | Let go of a held object, optionally targeting a suitable surface/location. | Place can on tabletop. |
| **MOVE** | Change the subject's position or orientation through locomotion. | Walk towards can or table. |

The mobile control is labelled **GRAB**, not INTERACT. GRAB must be reusable across suitable objects. Releasing/placing is a distinct action or outcome; do not redefine GRAB as generic interaction.

## Evidence status

- **Owner-confirmed tested:** user personally tried it on the target phone and reported the result.
- **Partially tested:** only some steps/conditions verified.
- **Planned test:** agreed future test; success is not implied.
- **Not tested:** no reliable evidence recorded.
- **Blocked:** a known issue prevents a valid test.

### Current evidence register

| ID | Behaviour | Test setup / action | Result and evidence | Status |
|---|---|---|---|---|
| HUM-001 | Basic locomotion | User tested movement in installed World Lab build on Android phone. | User reported movement works perfectly after WLU-001. Speed, range, collision and edge cases are not measured here. | Owner-confirmed tested (basic only) |
| HUM-002 | Functional interaction: sit | User approached the chair and tested sitting in installed build. | User reported sitting works perfectly. Standing and edge cases are not separately recorded. | Owner-confirmed tested (sitting only) |
| MAN-001 | Universal GRAB: acquire object | Planned: approach floor can and use GRAB to take hold. | Not yet run. | Planned test |
| MAN-002 | Maintain hold while moving | Planned: carry held can towards table. | Not yet run. | Planned test |
| MAN-003 | Place on support surface | Planned: release/place can on tabletop and verify it remains supported. | Not yet run. | Planned test |
| PER-001 | Identify object and support surface | Planned observation during can/table test. | Perception signals and exposed object properties are undocumented. | Not tested |
| AI-001 | AI performs equivalent manipulation | Future: AI uses same world-level grab, carry and placement capabilities as human. | No AI execution evidence. | Not tested |

**Evidence boundary:** WLU-001 (v0.2.3) was installed and its installer verified required components/versions. The owner confirmed movement and sitting work. This does not establish GRAB, carrying, placement, AI control, full persistence, performance or formal Generation One acceptance.

## Next controlled experiment: can and table

**Purpose:** map basic physical object manipulation using the human subject.

**Scene:** keep the existing functional chair and add one table and one can to the same world. The chair remains available for INTERACT (sit/stand); the table/can exercise universal GRAB and placement.

**Expected sequence (requirements, not claimed results):**
1. Locate and approach the can.
2. Aim/target it and press universal GRAB.
3. Verify the can becomes held.
4. Move while holding it.
5. Approach and target the table's usable top surface.
6. Release/place the can.
7. Verify it rests on the tabletop and remains there.
8. Observe failures, unexpected movement, reach limits, occlusion, alignment and recovery.

GRAB is a universal physical manipulation control, not a generic INTERACT button. INTERACT remains separate for functional objects such as the chair. A distinct release/place action or context-sensitive release behaviour may be implemented, but must not collapse the semantic distinction.

Keep this test small: no extra furniture, inventory system, crafting, physics puzzles or unrelated mechanics.

## Observation record template

Create one record per test run. Keep observations factual and distinguish direct evidence from interpretation.

- Test ID / date:
- Build and device:
- Scene and object setup:
- Goal:
- What the subject could see/target:
- Available object/surface information:
- Action attempted and control used:
- Preconditions / reach / permissions:
- Observed world result:
- Was the result independently verified? How?
- Failure or unexpected behaviour:
- Repeatability:
- Evidence source: owner report, video, screenshot, logs, automated test or other.
- Conclusion: tested fact, tentative interpretation or unresolved question.
- Potential AI equivalent: capability the AI could later call, with the same world constraints.

## Rules for promoting behaviours to tested

1. Planned does not mean tested.
2. Code presence does not prove runtime behaviour.
3. A single success proves only the tested conditions, not all edge cases.
4. Record build/version and device for owner-device tests.
5. Record failures as carefully as successes.
6. Separate direct observation from inferred internal reasoning.
7. AI capability is not demonstrated until AI executes it and the world verifies the outcome.
8. Preserve prior evidence when behaviour changes; add a new run rather than rewriting history.
9. When behaviour changes, run relevant regression checks.
10. Use the same world rules and action validators for human and AI control paths.

## Relationship to project records

This map supplements, and does not replace:
- docs/PROJECT_MASTER_RECORD.md — authoritative project state and accepted decisions;
- docs/MASTER_PRODUCT_SPECIFICATION.md — product scope;
- docs/MASTER_TECHNICAL_ARCHITECTURE.md — system boundaries and architecture;
- docs/FIRST_ENTERABLE_WORLD_ACCEPTANCE.md — Generation One acceptance evidence;
- docs/DEVELOPMENT/TECHNICAL_DECISION_LOG.md — durable technical decisions.

Update this map whenever a new human or AI behaviour is tested. Keep owner-confirmed results attributed and never promote a planned test to verified without evidence.


## 2026-12-30 — universal grab test update

The controlled build retains the existing chair and adds one table and one can on the floor in the same scene. Chair INTERACT (sit/stand) and universal GRAB remain distinct capabilities. The new table/can test must not remove or regress chair use.

The implementation is being prepared on `feature/universal-grab-table-can-update`. The can/table sequence remains **planned, not owner-tested** until the owner installs and exercises the update on the phone. No AI manipulation capability is claimed.
