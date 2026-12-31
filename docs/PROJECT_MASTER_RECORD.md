# World Lab: AI Sim — Project Master Record

**Record date:** 2026-12-30  
**Record status:** Initial consolidated checkpoint; verified WLU-001 owner-device acceptance recorded  
**Project identity:** World Lab: AI Sim  
**Repository:** `PeareMichael/Pocket-Dude` (temporary repository slug; rename remains a separate administrative task)  
**Branch:** `main`  
**Main source checkpoint:** `9a48899c7e5b411849c5c6c9a0b03a693da46520`  
**Combined release source:** `23fcf5a432f24afc1f3f213fdc206b7862e98532`  
**Combined release:** [World Lab v0.2.3](https://github.com/PeareMichael/Pocket-Dude/releases/tag/v0.2.3)

This record consolidates the currently verified project identity, accepted owner decisions, released application baseline, physical-device evidence, architecture boundaries and outstanding work. It distinguishes owner-confirmed facts from repository/CI evidence and items not yet tested. Where older planning documents conflict with the later owner decisions recorded here, this dated record is the current recovery checkpoint; the older documents still require reconciliation.

## 1. Current verified position

### WLU-001 — combined WLS + WLI update

**Status: Installed and functionally verified by the owner on the physical Android phone.**

The owner confirmed on 2026-12-30:
- The installer reported that the combined update was found.
- The combined update installed and the app presented as **World Lab: AI Sim**.
- The installer reported: “all required WLU-001 components and versions have been verified”.
- The owner then tested the simulation and confirmed: movement works and sitting works perfectly.

This is owner-device evidence for successful update installation, component/version verification, movement and sitting. It is not a claim that every future feature, data-retention scenario, performance target or device has been tested.

### Release and CI evidence

- Release tag: `v0.2.3`.
- Release target/source commit: `23fcf5a432f24afc1f3f213fdc206b7862e98532`.
- Publication workflow: **Publish signed World Lab combined update**.
- Successful publication run: [52827991833](https://github.com/PeareMichael/Pocket-Dude/actions/runs/52827991833).
- Publication run head: `9a48899c7e5b411849c5c6c9a0b03a693da46520`.
- Run conclusion: **success**; all steps in the `sign-and-publish` job passed, including exact source/artifact validation, APK identity/version checks, signer verification, manifest signing and release publication.
- The publisher used the exact successful combined candidate run and a manual workflow dispatch. CI candidate builds do not automatically publish releases.
- The release contains the WLS APK, WLI APK, signed combined update manifest and SHA-256 checksum file.

### Released component identities

| Component | Android package | Version name | Version code | WLU-001 role |
|---|---|---:|---:|---|
| WLS — World Lab Simulation | `org.worldlab.aisim` | `0.2.2` | `4` | Simulation application |
| WLI — World Lab Installer | `org.worldlab.aisim.installer` | `0.2.3` | `5` | Update/installation application |
| WLU-001 | Signed combined update, release `v0.2.3` | — | — | Delivers both WLS and WLI |

The publishing workflow verifies that the WLI package embeds the exact WLS APK being published. The schema-v2 manifest identifies both packages and verifies each artifact's version, SHA-256 and signer fingerprint.

### Release assets and SHA-256

| Asset | SHA-256 |
|---|---|
| `world-lab-generation-two.apk` | `850b280c3f2af795eb5d9a8fa3fdedce88c4f8a458fbcce37c787e7074723fff` |
| `world-lab-generation-two-installer.apk` | `4f259685d1dffe31080df0f2cc44b850e0f38682e297c01af5db6fb1e35f8247` |
| `world-lab-update.json` | `b2f35b1f08cb3c60248498ed09253ffd352d2c1327403502afb947f60f779119` |
| `SHA256SUMS` | `0304564b8a48b190a0c511f9ef387136e112aaf0302b6eac8827cacb350c0180` |

These digests are release metadata from GitHub's published asset records. They are not a substitute for a future independent download-and-hash check.

## 2. Signing identity and update security

The only approved Android release signing identity remains the original World Lab key.

- Alias: `worldlabrelease`.
- Keystore filename reference: `worldlab-release.keystore`.
- Pinned APK certificate SHA-256 fingerprint: `fffd658983c2149b881b69cd065324ef263664794d33c356ab1f56536876dfad`.
- Manifest key identifier: `worldlab-android-keystore-v1`.
- Manifest schema: version 2.
- Update channel: `stable`.

The WLU-001 publication job checked both APKs against the pinned certificate and signed the combined manifest. The original signing identity must be retained for all compatible future updates. Do not generate or substitute a new key. Passwords, private key material, Base64 keystore contents and GitHub secret values must never be copied into this record, source code, logs or ordinary documentation.

The update architecture uses a signed manifest and validates package identity, channel, artifact digest, version and signer before installation. The WLI install path was corrected so the APK write stream is closed and fsynced before committing the Android PackageInstaller session. Post-install component/version verification is part of the flow.

## 3. Component boundaries and versioning

- **WLS** is the World Lab simulation application.
- **WLI** is the World Lab installer/update application.
- **WLDS** is the World Lab Development System. It remains separate and independently versioned; it is not part of WLU-001. Its current standalone release/version number was not established by the WLU-001 release records inspected for this checkpoint, so no WLDS version is inferred or assigned here.
- **WLU-001** is the initial combined WLS + WLI update. It must not be interpreted as an update to WLDS.
- Future WLS/WLI updates must preserve the original signing identity, validate their manifest and artifacts, retain user data where the update contract requires it, and include post-install verification.

## 4. Accepted product and generation decisions

The following are accepted owner decisions captured from project direction and subsequent explicit refinements:

- Product identity is **World Lab: AI Sim**; the repository's current `Pocket-Dude` slug is temporary. Old Pocket Dude product content is obsolete and must not define the product.
- The product is a mobile-first, genuine top-down 3D simulation from the beginning, not a 2D project intended for later conversion.
- The user can enter and interact with the simulated world.
- The long-term architecture must keep simulation/world/save/AI logic independent of the replaceable rendering/engine layer through adapters.
- Godot 4.8 is the accepted initial engine direction; keep engine-specific details behind replaceable adapters where practical.
- Development follows **end-state-first, progressive implementation**: design for the intended destination, build only the minimum compatible slice required now, and avoid disposable foundations or premature complexity.
- The Generation One playable scope was narrowed by the owner from the older house-and-garden draft to a tiny world containing **one chair only**.
- Generation One uses first-person interaction, with no visible player body.
- The actual working Android installer is mandatory for Generation One; reuse/adapt the proven SYNTAX installer/update foundations where authorised.
- Generation Two is the genuine update/debug/improvement cycle driven by Generation One feedback.
- The owner narrowed WL-0 prerequisite work to essential development-system foundations needed to proceed. Do not reinstate the former blanket requirement to finish every nonessential WL-0.15 capability before useful Generation One work. Installer correctness, build integrity, safe updates, essential recovery and evidence remain required.
- WLCC has exactly three primary controls: green **Auto Continue**, amber **Approval Sequence**, and red **Possible Future Problems & Fixes**.
- WL Dev, WLCC, WLEAS and WLDM remain distinct coordinated development systems. The WLCC conversational specification must not be represented as a completed persistent in-app menu or unattended automation unless implemented and tested.

**Conflict note:** The current `docs/FIRST_PLAYABLE_VERTICAL_SLICE.md` still describes the earlier house, bed, sofa and garden scope, and older main-branch readiness text still treats Godot as unselected and WL-0 as a broader gate. Those statements are stale relative to the later accepted decisions above. Reconcile those documents in a follow-up documentation pass; do not silently revert the current owner-approved one-chair Generation One scope.

## 5. Architecture baseline

The authoritative architectural direction remains:

1. Simulation state is authoritative; rendering is a consumer.
2. Simulation correctness must not depend on render frame rate.
3. Domain/simulation logic must be testable without graphics, UI or device input.
4. World, entity, agent and persistence contracts must remain separated from engine scene objects.
5. Rendering, camera, touch input and application UI are adapters at the edge.
6. Persisted data must be versioned, validated, migrated deliberately and recoverable.
7. Imported/generated world content is untrusted and must be validated.
8. Local simulation must not require cloud services for the initial experience.
9. Engine replacement must remain possible without rewriting core world/simulation/save/AI logic.

The initial Godot 4.8 choice does not justify coupling the authoritative simulation model to Godot scene nodes, renderer callbacks or UI state.

## 6. Device and acceptance evidence

**Owner-confirmed device test, 2026-12-30:**
- Combined update detected by the existing installer.
- Combined update installed.
- Installer verified all required WLU-001 components and versions.
- World Lab: AI Sim launched sufficiently for the owner to test interaction.
- Movement: passed by owner report.
- Sitting: passed by owner report.

The project has previously targeted a Samsung Galaxy A14 4G. Confirm exact device/OS/build details in a future formal test log rather than inferring them from this record.

Still not established by this acceptance checkpoint:
- Formal preservation/restore test of existing app data across update.
- Cold-start/restart regression test after update.
- Full installer failure/retry and interrupted-install recovery matrix.
- Measured frame rate, memory, battery, thermal or sustained-load performance.
- Compatibility across additional Android devices.
- Full Generation One acceptance (one-chair world, first-person experience and installer delivery as a complete generation).

## 7. Development-system status and operating constraints

- **WL Dev:** accepted standard; end-state-first, progressive development.
- **WLCC:** three-button command-centre workflow as described above; do not overstate persistent implementation.
- **WLEAS:** cross-stage engineering assurance and risk management.
- **WLDM:** tasks, dependencies, milestones, decisions, approvals, evidence and continuity.
- Keep GitHub documents and commits as the durable project source of truth; ChatGPT memory is supplementary.
- Continue safe, reversible, in-scope work autonomously. Ask the owner for product changes, material technology choices not already decided, spending, credentials, destructive operations, publication/release/distribution, or other protected actions.
- Do not claim a build, test, device check or acceptance without corresponding evidence.
- Do not expose signing secrets or private key material.

## 8. Outstanding work and next actions

1. Reconcile the Master Product Specification, first playable slice, roadmap, progress/risk register and technical decision log with the latest accepted one-chair Generation One scope, first-person/no-player-body direction, Godot 4.8 decision and narrowed WL-0 approach.
2. Preserve the owner-reported WLU-001 device acceptance evidence in this record and add a more detailed test log only if further device checks are performed.
3. Independently download the four v0.2.3 release assets and verify SHA-256 values against `SHA256SUMS`; inspect the signed manifest fields and signature without exposing secrets.
4. Run and record restart/regression and app-data preservation checks; do not claim those passed based only on the release notes.
5. Preserve WLS 0.2.2 / code 4, WLI 0.2.3 / code 5 and release v0.2.3 as the currently verified combined baseline until a later owner-approved baseline supersedes it. WLDS remains outside this release; verify its separate current version from its own release/build evidence before recording a number.
6. Resume Generation One work with the one-chair scope and the minimum essential development-system/installer foundation.
7. Keep WLDS separate and independently versioned.
8. Rename the temporary repository slug only as a separately planned administrative change.

## 9. Evidence references

- Main checkpoint commit: [`9a48899c7e5b411849c5c6c9a0b03a693da46520`](https://github.com/PeareMichael/Pocket-Dude/commit/9a48899c7e5b411849c5c6c9a0b03a693da46520).
- Combined candidate source commit: [`23fcf5a432f24afc1f3f213fdc206b7862e98532`](https://github.com/PeareMichael/Pocket-Dude/commit/23fcf5a432f24afc1f3f213fdc206b7862e98532).
- Combined publishing workflow run: [`52827991833`](https://github.com/PeareMichael/Pocket-Dude/actions/runs/52827991833).
- Publishing workflow correction PR: [`#15`](https://github.com/PeareMichael/Pocket-Dude/pull/15).
- Published release: [`v0.2.3`](https://github.com/PeareMichael/Pocket-Dude/releases/tag/v0.2.3).

---

**Checkpoint conclusion:** WLU-001 is successfully published, installed on the owner's phone, component/version verified by WLI, and functionally checked for movement and sitting by the owner. This is a verified WLS/WLI update milestone, not completion of Generation One or the wider World Lab project.



## 10. Documentation reconciliation checkpoint — 2026-12-30

The following authoritative records have been reconciled with the latest owner-approved product and development decisions. Their older conflicting statements are historical/superseded, not current requirements:

- `README.md` — current product direction and entry points.
- `docs/MASTER_PRODUCT_SPECIFICATION.md` — one-chair first-person Generation One, no visible player body, Android touch movement, Godot 4.8 initial engine.
- `docs/MASTER_ROADMAP_DRAFT.md` — controlling one-chair scope, feedback-led Generation Two, and essential incremental prerequisite policy.
- `docs/FIRST_PLAYABLE_VERTICAL_SLICE.md` — current Generation One implementation scope and acceptance evidence.
- `docs/FIRST_ENTERABLE_WORLD_ACCEPTANCE.md` — current functional criteria and explicit owner-confirmed evidence boundary.
- `docs/WORLD_LAB_DEVELOPMENT_FRAMEWORK.md` — WL-0 continues progressively; no blanket all-packages prerequisite to Generation One.
- `docs/MASTER_TECHNICAL_ARCHITECTURE.md` — Godot 4.8 adapter boundary and current presentation contract.
- `docs/STAGE_0_ENGINE_AND_ANDROID_FEASIBILITY.md` — earlier engine comparison marked historical; Godot 4.8 owner decision recorded.
- `docs/DEVELOPMENT/TECHNICAL_DECISION_LOG.md` — TDR-006 through TDR-009 record the accepted engine, Generation One scope, narrowed prerequisites and Android input direction.
- `docs/PROJECT_PROGRESS_AND_RISK_REGISTER.md` and `docs/DEVELOPMENT/PROJECT_STATE_AND_RECOVERY.md` — historical gate statements explicitly superseded and current recovery state recorded.

Key reconciliation commits on `main`:
- Master Product Specification: `883397d711214ba22fe4b35eea37e1d3f47416d8`
- First Playable Vertical Slice: `f8cc096f318bf86e580ea85630f6ad00d5e739b8`
- First Enterable World Acceptance: `279da981ba3c04738e663856f93162b82d89273d`
- Master Roadmap: `05ffde79fde0ad53b114ee99a214755a023a97eb`
- Development Framework: `ef777f841b6307261be6a0db92298652b6cc4311`
- Technical Decision Log: `0be58be0243e776b5c7bb66be025b5fe753299b6`
- Progress and Risk Register: `8aa1553538b0cd8e609a0da593e7cdee7fd4b742`
- Project State and Recovery: `91ea5817f568255ef6b49ff793b70bc3341e22be`
- Master Technical Architecture: `0f4cab0b572a3adfc957987c9030415b36007a48`
- Stage 0 Feasibility Review: `bd2d8b51ab37e41490c3a12797fe5c42778534a1`
- README: `1b4842cd7f540405ea051ac1958f4318b8a3efcd`

This is a documentation/decision reconciliation checkpoint only. It does not claim that the remaining Generation One criteria, WL-0, WL-0.15, renderer/device validation or formal generation acceptance are complete.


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
