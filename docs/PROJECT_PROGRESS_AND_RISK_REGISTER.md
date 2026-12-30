# World Lab: AI Sim — Project Progress and Risk Register

**Repository:** `PeareMichael/Pocket-Dude`  
**Active branch:** `main`  
**Status:** Initial Stage 0 tracking baseline.  
**Initial planning baseline inspected:** `1dea8e463a4f9f95c0dd1a13cca6f7a3f4785889`  
**Master-record update commit:** `44435be8fec4821adc8bb3b0df795ee4f73686ca` (read-back verified)  
**Important:** Status below is a repository inspection snapshot, not a claim of implementation or test completion.

## 1. Current project position

- Active stage: **Stage 0 — Specification, architecture and project baseline**.
- Stage 0 status: **In progress (planning/documentation baseline)**.
- Stages 1–9: Planned; no stage acceptance claimed.
- First enterable 3D world: Stage 3 target.
- Engine: Not selected.
- Build/export workflow: Not verified for the accepted 3D direction.
- Device feasibility: Not tested in this baseline.
- Source inventory: main branch tree inspected; it contains planning documents only at the verified baseline. A separate `v0.3.0-rapid-build` branch contains a Kotlin/Android **Pocket Dude companion app** prototype (animated character, chat, speech input and spoken replies), not a World Lab simulation. It diverges substantially and is not World Lab implementation. Do not merge or reuse it as a product foundation.

## 2. Stage 0 task tracker

| ID | Task | Status | Exit evidence |
|---|---|---|---|
| S0.1 | Inspect repository, branches, current files and recover decisions | Complete (initial baseline) | Main tree, branch comparison and existing decision records inspected; divergent Pocket Dude app branch identified and excluded |
| S0.2 | Establish product scope and first-world user outcomes | In progress | Master Product Specification and owner review |
| S0.3 | Evaluate 3D engine and Android/device feasibility | In progress (research) | Candidate comparison and proposed TDR-004 recorded; bounded prototype and device measurements remain outstanding |
| S0.4 | Establish logical architecture and interfaces | In progress | Master Technical Architecture and reviewed boundaries |
| S0.5 | Define data/versioning/compatibility strategy | Planned | Data standard and migration/import tests |
| S0.6 | Define acceptance and test strategy | In progress | First-world criteria, test plan and evidence templates |
| S0.7 | Record risks, dependencies, estimates and Stage 0 acceptance | In progress | Updated risk register, realistic timeline and acceptance review |

## 3. Repository baseline facts

At the initial inspection:
- `main` pointed to `1dea8e463a4f9f95c0dd1a13cca6f7a3f4785889`.
- `main` contained README, Master Roadmap and the project development governance/decision/testing documents.
- `main` did not contain application source or an engine project at that commit.
- `v0.3.0-rapid-build` pointed to `0506832ede1620e6e9839bcfff4e87022f42c676`, with a Kotlin/Android Pocket Dude companion app prototype (animated character, chat, speech and TTS) and Android build workflow. It is 15 commits ahead and 31 behind the main baseline in the GitHub comparison; it is a separate, divergent app project, not a clean continuation of World Lab.
- No merge, branch replacement or source-code adoption is authorised by this tracker.

Refresh these facts at each recovery checkpoint; do not treat this initial snapshot as permanent. The four Stage 0 master records, roadmap links and README links were committed sequentially and read back from `main`; the final verified branch head at that checkpoint was `44435be8fec4821adc8bb3b0df795ee4f73686ca`.

## 4. Risk register

| ID | Risk | Initial rating | Mitigation / next action | Status |
|---|---|---|---|---|
| R-01 | Selected engine may not support target devices or graphics APIs. | High | Compare Godot/Unity/Unreal; prototype Godot Compatibility on L3 and Mobile on Android 9+; verify runtime graphics API. | Open |
| R-02 | Genuine 3D plus autonomous agents may exceed low-end device budgets. | High | Profile representative scenarios; separate visual quality from simulation workload. | Open |
| R-03 | Divergent Pocket Dude companion-app branch may be mistaken for World Lab implementation. | High | Branch inspected: it is a Kotlin chat/voice companion app, not a 3D simulator. Keep separate; no merge or reuse. | Mitigated / monitor |
| R-04 | Engine-specific types could contaminate simulation logic. | Medium | Enforce architecture boundaries and headless/domain tests. | Open |
| R-05 | Save format may become difficult to migrate. | Medium | Version schemas, test round trips and migrations before data becomes entrenched. | Open |
| R-06 | Calendar estimates may be misleading before engine/device feasibility. | High | Do not commit dates; estimate after Stage 0 prototype and dependency review. | Open |
| R-07 | Imported/generated content may be malformed or unsafe. | Medium | Validate schemas, resource limits and references; do not execute imported content by default. | Open |
| R-08 | Scope expands into advanced research/platform features before first world. | Medium | Enforce stage priorities and future-capability register; require approval for material scope changes. | Open |

Ratings are qualitative triage, not measured risk probabilities. Reassess likelihood, impact and mitigation evidence during Stage 0.

## 5. Pending technical decisions

- Final production engine and renderer (shortlist/recommendation only in proposed TDR-004).
- Android minimum OS/API and graphics backend.
- Physics/spatial-query approach.
- Simulation tick/time model and threading.
- Data encoding, packaging and migration.
- First-world interaction details and avatar/presence.
- Evidence-based device tiers, quality presets and population budgets.

Routine reversible implementation decisions may be made autonomously. Material platform, licensing, cost, ownership or product-scope decisions follow the approval policy.

## 6. Test and build evidence ledger

No build, test run, device test or playable-world acceptance is recorded by this initial tracker. Add one entry per actual run:

| Date | Commit | Test/build ID | Environment/device | Result | Evidence | Limitations |
|---|---|---|---|---|---|---|
| — | — | No verified run recorded | — | Not run | — | Baseline documentation only |

Never convert Not Run to Passed without executing and recording the check.

## 7. Next actions

1. Finish Stage 0 repository and decision inventory, including assessment (not automatic adoption) of the divergent rapid-build branch.
2. Finalise first-world product journey and non-goals.
3. Compare viable 3D engines against the accepted hardware strategy.
4. Build a bounded technical feasibility prototype only after candidate selection; measure and document.
5. Finalise data/compatibility and test strategy.
6. Produce realistic Stage 0/Stage 1 estimates and dependency plan.
7. Run Stage 0 acceptance review before beginning Stage 1 implementation.

## 8. Update discipline

Update this file whenever branch/commit, active task, test/build evidence, risk, blocker, decision or acceptance status changes. Record exact commit references and distinguish planned, implemented, tested, verified and accepted states.


## Owner-approved Generation One sprint exemption — 2026-12-30

The owner authorises bypassing or deferring readiness gates, process requirements and development-system capabilities that do not materially affect the bounded Generation One sprint goal. WL-0.15 is not a blanket blocker for this sprint solely because unrelated development-system automation remains incomplete. Record unrelated gaps as deferred; do not mark WL-0.15 complete or change its overall status on that basis.

**Sprint-critical controls retained:** the tiny first-person one-chair world must build and run; the actual World Lab Android installer must install the World Lab APK through Android's normal user-confirmed package installation flow; package/signature integrity and save-data safety must not be weakened; and build, automated test, installation and device results must be reported only when evidenced.

**Protected actions remain gated:** no exposure or unsafe handling of signing secrets/credentials, no spending or paid commitments, no irreversible external actions, and no public release/deployment without the required explicit approval. Syntax remains unchanged; work remains isolated from main.

This is a bounded sprint exemption, not a general waiver of project governance or a claim that any readiness gate, build, test, installer or device acceptance has passed.


## Generation One sprint implementation checkpoint — 2026-12-30

**Sprint branch:** `generation-one/installer-playable-sprint`.

**Implemented in repository (source present; not yet runtime-verified):**
- Existing Godot 4.8 scene and GDScript build a bounded tiny outdoor world with a single chair, first-person camera/player, keyboard movement/look, and basic touch movement/look controls.
- Android export presets now use the World Lab application identity `org.worldlab.aisim` and display name `World Lab: AI Sim`; version label is `0.1.0-generation1`.
- Godot project application name updated to `World Lab: AI Sim`.
- The existing Godot validation/export workflow now includes this sprint branch in its push trigger.

**Verification status:**
- Repository source read-back completed after edits.
- No Actions workflow run is currently visible for this sprint branch; Godot import, headless scene smoke test and APK export remain **Not Run / Not Verified**.
- No APK artifact, Android installation or device test is claimed.

**Critical remaining work:**
- Implement the actual World Lab Android installer application/flow. The existing Syntax Activity and installer services have been inspected, but they are not copied into World Lab and Syntax remains unchanged.
- Connect a native installer dashboard/PackageInstaller handoff to a World Lab game APK, preserving Android's explicit user-confirmation step.
- Produce and inspect both installer and game APKs; run automated checks; verify first installation on Android.

**Current sprint status:** chair-world implementation draft present; app identity configured; automated build trigger prepared; installer not implemented; no successful build or install evidence. Do not mark Generation One complete.


## Generation One — 60-minute sprint progress protocol and latest report — 2026-12-30

**Owner instruction:** this sprint is budgeted at 60 minutes. Divide progress into exactly 100 weighted points and report the percentage as completed evidenced points / 100. Provide a report immediately on request and every 10 minutes during an active sprint where the chat/platform supports timed reporting. Do not claim unsolicited timed messages if the platform cannot send them. Percentages measure completed evidence, not elapsed time or estimates. This protocol applies to future World Lab sprints unless the owner changes it.

**Current weighted score: 85/100 = 85%.**

| Work package | Weight | Evidence-based status |
|---|---:|---|
| Confirm and lock the one-chair first-person scope | 5 | 5/5 complete |
| Implement the tiny chair world, first-person camera/movement and touch controls | 20 | 20/20 source implementation present; CI main-scene smoke test passed |
| Godot import, simulation tests and 3D smoke test | 15 | 15/15 passed in GitHub Actions |
| Export Android game APKs | 15 | 15/15 passed in GitHub Actions; Compatibility and Mobile APKs exported |
| Implement native Android installer project and PackageInstaller handoff | 20 | 20/20 compiled successfully as debug APK in CI |
| Bundle the game APK, verify SHA-256, build and publish installer artifact | 10 | 10/10 passed in GitHub Actions; artifact contains builds/*.apk |
| Physical Android install, launch, interaction and acceptance test | 15 | 0/15 not yet evidenced |

**CI evidence:** GitHub Actions run 52652646750, conclusion success, commit 99239f494d1d8dae07d8e8383bc1ac349bae9ab6. It completed Godot import, simulation tests, 3D scene smoke test, Android Compatibility/Mobile debug exports, APK bundling and checksum file generation, Gradle installer build, and artifact upload. Artifact ID 18199018361, name world-lab-stage0-android-apks (legacy workflow label; it contains builds/*.apk, including game exports and world-lab-installer.apk). This is CI build evidence only, not a physical-device installation or visual/gameplay acceptance.

**Remaining 15 points:** install the actual installer APK on an Android device; use it to invoke Android's user-confirmed installation of the embedded World Lab APK; launch the game; verify first-person movement/look, chair presence, touch controls and absence of extra objects/player body; record test results and fix any defects. Do not mark Generation One complete until these are evidenced.

**Current state:** 85% by weighted completed evidence. Remaining critical acceptance is real-device install and play test. Sprint time budget is 60 minutes; time elapsed is not used to inflate or reduce the evidence-based percentage.
