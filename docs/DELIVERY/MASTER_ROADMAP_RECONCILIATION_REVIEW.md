# World Lab: AI Sim — Master Roadmap Reconciliation Review

**Status:** Review findings prepared; owner-approved decisions identified; roadmap edits and WL-0 readiness acceptance remain separate actions.
**Date:** 2026-12-30
**Repository:** `PeareMichael/Pocket-Dude` (temporary repository slug)
**Working branch:** `prereq/worldlab-installer-update-foundation`

## Purpose

Review the existing Master Roadmap and linked acceptance records against the latest owner-approved World Lab decisions. Preserve useful accepted foundations, identify superseded wording, and establish a consistent basis for the next authoritative roadmap revision. This review does not claim production implementation or pass the WL-0 readiness gate.

## Current authoritative decisions to apply

- **Project identity:** World Lab: AI Sim. Pocket Dude is only the temporary repository slug.
- **Production engine:** Godot 4.8 is approved as the initial production engine. Keep reusable simulation rules, world data, save schemas/migrations, AI logic, assets and delivery/update contracts engine-independent wherever practical. Isolate Godot-specific rendering, physics, scenes, input and plugins behind practical boundaries. Migration may still require adapting or rebuilding engine-specific components.
- **Generation One visual mode:** first-person only. Do not use the older top-down camera direction for Generation One. No visible player body, avatar or hands.
- **Generation One content:** one basic house, containing a bed and a sofa, with one basic garden outside. Keep the property deliberately small.
- **Generation One exclusions:** no AI people or agents. Do not add neighbourhoods, populations, advanced AI, world editing, multiplayer, cloud dependency or large content sets.
- **Generations One to Four:** use the user-test-and-improve approach. Generation Two is primarily for debugging, testing feedback, fixes and general improvements identified while the owner tests Generation One. Generations Three and Four continue that cycle; their detailed scope should be informed by testing rather than invented in advance.
- **Installer/update work:** adapt and build the World Lab installer/update capability alongside World Lab development. It is not a separate pre-development blocker. The first APK must still be installed and tested; a genuine in-place update and save-data preservation must be verified before update capability is called complete.
- **WL Dev:** continue to build small, complete, usable increments on stable foundations; map dependencies; test each increment; preserve compatibility; record evidence; avoid throwaway foundations and premature complexity.

## Conflicts found in the existing records

| Existing record or wording | Conflict | Required reconciliation |
|---|---|---|
| `README.md` accepted product direction | Still describes top-down 3D as the product direction. | Replace with current first-person Generation One direction and link to the approved engine/portability decision. |
| `README.md` current readiness | Says no production engine is selected and describes Godot only as a feasibility experiment. | Update to record Godot 4.8 as approved, while retaining the truth that production implementation and device validation are not yet evidenced. |
| `docs/MASTER_TECHNICAL_ARCHITECTURE.md` opening and engine gate | Says no engine is selected and retains the old engine-selection gate. | Preserve engine-neutral logical architecture, but update the decision status and define Godot as the initial adapter/production engine. |
| `docs/MASTER_ROADMAP_DRAFT.md` visual direction and First Steps requirements | Requires top-down camera, camera zoom/rotation, possible avatar, broad terrain/objects, meaningful interaction and simulation controls. | Rewrite Generation One as the small first-person house-and-garden experience. Do not carry top-down controls, visible avatar, or unapproved interaction/simulation features into Gen One. |
| `docs/FIRST_PLAYABLE_VERTICAL_SLICE.md` | Still specifies top-down 3D and allows interaction/clock requirements broader than the latest minimal direction. | Align the vertical slice with first-person walk/look, no visible body/hands, one house, bed, sofa and garden; keep unconfirmed interactions out of mandatory scope. |
| `docs/FIRST_ENTERABLE_WORLD_ACCEPTANCE.md` | Uses top-down camera and generic world/terrain criteria, and includes simulation pause/step/speed controls. | Replace with measurable first-person property navigation and visual/content checks. Retain only persistence, diagnostics and device checks that are confirmed as necessary foundations; do not invent new user-facing features. |
| Older Generation One/First Steps descriptions | Include broader objects, interactions, simulation controls and top-down exploration. | Latest narrow house/bed/sofa/garden and first-person decisions take precedence. |
| Installer prerequisite document | Earlier dependency sequence placed installer completion before roadmap review and playable sprint. | Update sequencing: continue installer design/implementation alongside the game; do not make a separate finished installer a gate to beginning approved development. Preserve install/update verification as delivery acceptance requirements. |

## Proposed first-four-generation structure

### Generation One — First-person house and garden

**Purpose:** Deliver the smallest complete, genuinely usable World Lab property on Android.

**In scope:**
- A basic house.
- A bed and sofa inside.
- A basic garden outside.
- First-person view and simple walk/look navigation.
- No visible body, avatar or hands.
- A real Godot 4.8 application, not a disposable scene-only mock-up.
- Minimum necessary application status and failure diagnostics.

**Keep undecided unless already confirmed in the authoritative product specification:** exact house layout/room count, whether the bed or sofa has an interaction, whether a simulation clock is needed, and any additional furniture, decoration or gameplay behaviour.

**Acceptance evidence:** reproducible build; automated tests for implemented engine-independent logic; Android export and installation; first-person navigation through the approved property; visual confirmation of the required house, bed, sofa and garden; logs and documented device limitations. Persistence and save migration requirements must be reconciled with the Master Product Specification before the acceptance baseline is finalised.

### Generation Two — Owner-led debugging and improvements

Use the owner's real Generation One testing findings as the primary input. Reproduce and prioritise issues, fix defects, improve usability/reliability where requested or clearly evidenced, and run regression tests. Do not use Generation Two as an excuse to introduce unrelated new features.

### Generations Three and Four — Continued stabilisation

Repeat the same cycle: owner testing → findings → prioritised fixes/improvements → implementation → regression testing. Define exact additions from evidence and owner feedback at the relevant time. Preserve the working property and compatible data.

## Dependency and delivery sequence

1. Finish this Master Roadmap reconciliation and cross-document consistency review.
2. Confirm the exact Generation One acceptance baseline against the Master Product Specification, without expanding the approved scope.
3. Reconcile WL-0 readiness evidence and explicitly identify any remaining hard gate. The approval of Godot 4.8 does not by itself mean WL-0 is passed.
4. Once the applicable readiness gate is passed, begin the Generation One production vertical slice in Godot 4.8.
5. Develop the installer/update system alongside the app, using the Syntax audit and World Lab engine-neutral specifications as foundations.
6. Export and install the first playable APK on the target Android device; collect genuine user-test feedback.
7. Deliver Generation Two as the first debugging/improvement cycle.
8. Verify a genuine in-place update and preservation/migration of supported user data before claiming the update system complete.

## Approval and safety boundaries

- Godot 4.8 and the engine-portability principle are approved; no new engine approval is required for work within that decision.
- The first-person Generation One direction and narrow house/bed/sofa/garden scope are treated as the latest owner-approved product decisions.
- This review does not approve a production application ID, signing-key strategy, private-key access, public release, deployment, paid services or unrelated scope expansion.
- Reuse Syntax's installer architecture and workflow patterns, not its project identity or secrets by default. The separate World Lab signing-key recommendation remains a decision to resolve before a production signed release.
- Do not claim a build, test, installation, update, device validation or WL-0 acceptance without direct evidence.

## Review outcome

**Roadmap reconciliation is required before the roadmap can be considered current.** The key conflict is that several core repository documents still describe top-down Generation One and an unselected engine, while later approved decisions specify first-person Generation One and Godot 4.8. The next documentation action is to update the authoritative roadmap and its linked README, architecture and acceptance records consistently, then read them back and verify the exact commit.

This review is a planning/reconciliation artifact only. It does not alter existing implementation, run tests, build an APK, pass WL-0 or start public distribution.
