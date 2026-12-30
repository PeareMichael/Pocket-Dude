# World Lab: AI Sim — Generation One Playable Implementation Slice

**Status:** Owner-approved minimal product scope; implementation remains subject to the applicable WL-0 readiness gate. This document defines intended scope, not evidence that a playable build exists.

## Purpose

Deliver the smallest complete, genuinely usable World Lab property on a physical Android device. Generation One establishes a real 3D foundation through one basic house and its garden. Keep the experience deliberately small so it can be built, tested and improved quickly. Reusable world data and domain foundations must support later generations without requiring a throwaway rebuild.

## Generation One — approved content scope

- One basic 3D house.
- A simple interior containing a bed and a sofa.
- One basic garden outside the house; this is the only outdoor environment in Generation One.
- First-person viewpoint only.
- No visible player body, avatar or hands.

Do not expand this into a neighbourhood, wider world, populated ecosystem or large catalogue of objects. No AI people or agents, advanced AI, world editing, multiplayer, cloud dependency, complex needs/behaviours or extensive content is included.

## Minimum functional requirements

- Launch the Android application and enter the house-and-garden property.
- Explore the property using simple first-person walking and looking.
- Present a genuine 3D environment using Godot 4.8 as the approved initial production engine.
- Keep portable world/domain data separate from Godot-specific scenes and presentation where practical.
- Include only the basic house, bed, sofa and garden content required by the approved scope.
- Save and reopen the supported property state, with a documented versioned data boundary and safe failure behaviour.
- Provide essential loading/status/error feedback and diagnostics sufficient to identify failures.
- Build, install and exercise the app on the selected physical Android target.
- Develop the installer/update capability alongside the app; do not make a separate finished installer a prerequisite to beginning the Generation One implementation once the applicable readiness gate passes.

Do not add a bed/sofa interaction, simulation clock, pause/speed controls, visible avatar, hand model, extra furniture, or other gameplay feature as a mandatory requirement without an existing owner-approved decision.

## First-four-generation feedback and improvement policy

- **Generation Two:** debug Generation One and implement the general improvements and fixes identified by the owner during real testing.
- **Generations Three and Four:** continue the same test → findings → prioritised fixes/improvements → regression testing cycle. Their exact additions are intentionally evidence-led rather than precommitted.

For every generation, preserve working behaviour and compatible data, test changed and existing functionality, and fix regressions before proceeding. Add new scope only when the current foundation is reliable and testing demonstrates a worthwhile need.

## Acceptance evidence

- Reproducible build and test commands, with results recorded.
- Tests for implemented portable world/domain logic and save-data validation.
- Save/reopen round-trip and invalid-data/recovery tests for the supported property state.
- Android build/export and physical-device installation/use evidence.
- Visual confirmation that the first-person property contains the approved house, bed, sofa and garden, with no visible body/avatar/hands or AI people/agents.
- Logs, screenshots/recordings, performance measurements and documented device limitations.
- Owner testing findings recorded as inputs to Generation Two.
- Installer/update work and its evidence tracked separately; a genuine in-place update and save-data preservation must be verified before update capability is called complete.

## Gate and status

The scope definition does not bypass WL-0 readiness. Normal production implementation begins only when the applicable readiness gate passes. The Godot 4.8 engine decision is approved, but this does not itself prove WL-0 readiness, Android device compatibility, or release readiness. No implementation, build, device test or generation acceptance is claimed by this document update.


## Owner-approved scope correction — 2026-12-30

**This section supersedes the earlier house-and-garden scope above.** Generation One is now a tiny world containing exactly one required object: **one chair**.

- Genuine 3D tiny world.
- One chair; no house, bed, sofa or garden.
- First-person walking and looking.
- No visible player body, avatar or hands.
- No AI people or agents.
- No additional content or interaction unless separately approved.

### Mandatory actual Android installer

The Generation One deliverable must include the actual working World Lab Android installer. An update system, update template, design specification or nonfunctional dashboard does not satisfy this requirement. The installer must provide a working first-install path for the World Lab APK through Android's normal user-confirmed package installer. Do not claim success without build and installation evidence.

### Acceptance requires both parts

- [ ] Playable first-person tiny 3D world with the single chair.
- [ ] Actual World Lab Android installer integrated and working for first installation.
- [ ] Android build/package checks pass and evidence is recorded.
- [ ] Physical-device installation is tested before claiming device acceptance.
- [ ] No visible body/avatar/hands, no AI agents, and no excluded house/bed/sofa/garden content.

WL-0 readiness remains a prerequisite for normal production implementation. This amendment changes scope; it does not waive the readiness gate or claim implementation/testing has occurred.
