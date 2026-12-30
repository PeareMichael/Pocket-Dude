# World Lab: AI Sim — Development Rules

**Status:** Project operating standard proposed for adoption; owner approval of product-level changes remains required.  
**Applies to:** All World Lab: AI Sim planning, implementation, testing and maintenance.  
**Product baseline:** Genuine top-down 3D simulation from the beginning; mobile-first interaction; simulation logic independent of rendering.

## 1. Mission and focus
Deliver a reliable, extensible, enterable 3D simulation world as early as practical, then expand capability through the approved roadmap. The active milestone is the primary source of work. Do not divert effort to later-stage features unless they are necessary to unblock or protect the active milestone.

## 2. Core rules
1. **Milestone-first:** Every task maps to an approved milestone, acceptance criterion, or explicitly authorised maintenance need.
2. **Small verified increments:** Prefer the smallest useful change that can be built, tested and reviewed.
3. **Test as you build:** Test each component when it becomes testable; integrate and regression-test continuously.
4. **Evidence before completion:** A task is not complete merely because code was written. Record test/build/device evidence and known limitations.
5. **Simulation integrity:** Authoritative simulation state and rules must not depend on renderer frame rate, camera, UI or input presentation.
6. **3D from day one:** Build a genuine spatial 3D world, not a 2D simulation disguised with 3D artwork or a later conversion plan.
7. **Mobile-first feasibility:** Validate engine, build/export path, performance, memory, thermals, battery and controls on representative target devices early.
8. **Future-proof, not overbuilt:** Establish clean interfaces and versioned data where justified; do not implement speculative future systems before needed.
9. **Security and data safety:** Validate imported/generated data, protect user data, avoid secret leakage, and preserve recoverability.
10. **Transparent records:** Record material decisions, progress, blockers, tests, approvals and commits in repository records.
11. **No false progress:** Never claim a change, test, build, deployment or save succeeded without observing its result.
12. **No scope drift:** New features and material changes require owner approval and roadmap impact assessment.

## 3. Technical quality principles
- Modular boundaries with explicit ownership and interfaces.
- Reproducible builds and documented toolchain versions where practical.
- Versioned save formats and migration strategy before persistent formats become entrenched.
- Observability through structured logs, diagnostics and useful error messages.
- Performance budgets established from measured device baselines, not guesses.
- Accessibility and usable touch controls included in interaction design.
- Dependencies kept minimal, maintained and license-checked.
- Avoid premature abstraction, unnecessary frameworks and large speculative subsystems.

## 4. Definition of Done
A task is Done only when:
- Its scope and acceptance criteria are clear.
- Implementation is complete and reviewed against project rules.
- Relevant automated tests pass; manual/device checks are recorded when required.
- Build/package checks pass where applicable.
- Regressions and known limitations are documented.
- Evidence, changed files and commit are recorded.
- The project tracker is updated from verified facts.

Milestone acceptance additionally requires all milestone acceptance criteria, integration and regression checks, documentation, risks and owner review where the roadmap requires it.

## 5. Protected boundaries
Routine reversible engineering decisions may be made autonomously under the decision policy. Do not spend money, expose credentials, change external services, publish/deploy/release, perform destructive irreversible operations, or expand product scope without the required explicit approval.

## 6. Session behaviour
At session start, recover repository state and the active milestone. During work, keep the task queue current and continue through dependency-ready authorised tasks. At a natural pause, report verified accomplishments, remaining work, blockers and the exact next task. Do not imply background execution after the active session ends.

## 7. Generation and patch release system

World Lab uses explicit generation labels and a three-part version number. A generation is a major product baseline; small, focused improvements are released as patches within that generation.

### 7.1 Version format

Use **Gen N vMAJOR.MINOR.PATCH** (three numeric components):
- **Gen 1 v0.0.1:** first accepted release in Generation 1.
- **Gen 1 v0.0.2, v0.0.3, etc.:** subsequent patch releases within the same minor line.
- Increment the middle component for a planned minor feature/update line (for example, Gen 1 v0.1.0) when appropriate.
- **Gen 2 v1.0.0:** the first stable, consolidated baseline of Generation 2 after its mandatory generation review.

The generation label (Gen N) identifies the product generation; the three-part version identifies the release level. The examples establish the convention, not a claim that those releases already exist. Actual release numbers must reflect verified repository history. Never label an unbuilt or untested change as a release.

### 7.2 Patch rules

1. Prefer small, independently understandable patches over large batches of unrelated changes.
2. Each patch must state its version, purpose, changed areas, compatibility impact and test evidence.
3. Keep each patch tied to the active generation and its current baseline.
4. Build and run relevant automated and manual regression checks before accepting a patch.
5. Update release notes and project records with the exact commit and build/artifact evidence.
6. Distribute accepted updates through the established update/installer workflow where supported; never claim an update is installable until the packaged artifact and installation path have been verified.
7. Preserve the previous known-good release and a practical rollback path. Do not overwrite the only recoverable baseline.
8. Failed, experimental or reverted work does not receive a completed release version.

### 7.3 Mandatory generation review

Before promoting work to a new major generation's **v1.0.0** baseline, perform and record a formal review of the previous generation. This review is a default required development step, not an optional tidy-up.

The review must:
- Inventory the previous generation's baseline, accepted patches, outstanding changes and known defects.
- Confirm which patch changes are accepted and consolidate them into the new baseline.
- Remove obsolete, duplicated, temporary and superseded code where safe.
- Refactor and tidy code to establish clear module boundaries and maintainability.
- Harden error handling, data handling, security-sensitive areas and recovery paths.
- Review dependencies, configuration, build/export workflows and version compatibility.
- Run the full available test suite, build/package validation and relevant regression/device checks.
- Record unresolved issues and explicitly carry forward anything not fixed.
- Establish a clean, reproducible, tested baseline for future development.

A generation review must not silently discard useful behaviour or make unapproved product-scope changes. Preserve history and rollback capability.

### 7.4 Promotion and release gate

A new generation may be called **v1.0.0 stable** only after the generation review is documented, required checks pass, release artifacts are verified, and known limitations are recorded. If any required check fails or remains unverified, keep the candidate clearly marked as pre-release/in progress.

### 7.5 Release record

For every patch and major baseline, record at minimum:
- Generation and three-part version number.
- Release type (patch, minor update or major baseline).
- Summary of changes and relevant issues.
- Source branch and exact commit SHA.
- Build workflow/run and result.
- Artifact name and verified download location.
- Test and installation/update evidence.
- Known issues, compatibility notes and rollback target.
