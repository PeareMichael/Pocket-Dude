# WL Dev — World Lab Development Standard

**Formal name:** World Lab Development Standard.  
**Short name:** WL Dev.  
**Status:** Accepted project development standard.  
**Applies to:** All World Lab planning, architecture, implementation, testing, delivery and maintenance.

## Core principle: End-State-First, Progressive Development

**Design for the destination; build for the current stage.** Define the complete intended capability and its dependencies up front, then implement the smallest sound, compatible increment that advances the current milestone without creating avoidable rebuilds.

## Thirteen principles

1. **Build foundations once:** small, sound, extensible foundations; avoid disposable prototypes unless the experiment is explicitly bounded.
2. **Modular architecture:** clear responsibilities, stable interfaces and explicit data ownership.
3. **Dependency-aware sequencing:** map dependencies and order work to avoid circular dependencies and rework.
4. **Minimum compatible interconnected systems:** develop related systems together when required to make their interfaces and contracts work end-to-end.
5. **Avoid premature complexity:** prepare for expansion without prebuilding advanced capabilities.
6. **Preserve compatibility:** retain working functionality and data where practical; migrate deliberately.
7. **Continuous testing:** test foundations, components, integration and regressions as work progresses.
8. **Visible end goals and stages:** keep intended outcomes, current slices and acceptance criteria traceable.
9. **Prove complete functionality early:** create end-to-end working slices rather than disconnected demos.
10. **Mobile performance from day one:** measure representative devices, memory, CPU/GPU, battery and thermals.
11. **Evidence-based architecture:** avoid speculative rewrites; test high-impact uncertainties.
12. **Reusable foundations:** favour capabilities that support multiple future features.
13. **Continuity and documentation:** record decisions, dependencies, progress, blockers, approvals and evidence.

## Application rules

- Separate simulation truth from rendering, camera, UI and input.
- Define end-state capability, current-stage minimum, foundations required now, deferred scope, interfaces, tests and evidence for each major feature.
- Designing for future capability does not mean implementing it prematurely.
- Use bounded experiments for material uncertainty; record test conditions/results and do not silently promote throwaway work.
- Record material choices in the Technical Decision Log with alternatives, rationale, consequences and review triggers.
- Maintain technical debt with severity, consequences, reason, owner/workstream, resolution stage and exit criteria.
- Make routine reversible technical decisions autonomously within approved scope.
- Obtain owner approval for product scope changes, material technology decisions, spending, credentials, destructive actions, publication, deployment, release and other protected actions.
- Do not claim implementation, tests, builds, device validation or acceptance without evidence.
- Keep preparation finite: resolve high-impact, hard-to-reverse decisions early; defer reversible detail until evidence is available.

## Core paired-update protocol

The coordinated WLS + WLI update protocol is part of both the working World Lab product and WL Dev/WLDM delivery pipeline. Every update must account for both package identities in one signed, compatibility-checked pair. If only one component changes, the other is included as a verified no-op companion at its exact installed version; do not invent a version bump or reinstall an unchanged component. Validate both sides, package IDs, version progression, checksums and the existing pinned signing identity before either install begins. Reject downgrades and ambiguous same-version metadata. Preserve a recoverable staged queue and verify installed versions before reporting success. Each development increment must use this protocol and its regression checks; unsigned CI candidates are not installable release updates.

## Definition of Done

A task is Done only when scope and acceptance criteria are clear; implementation is reviewed; relevant automated tests pass; required manual/device checks are recorded; build/package checks pass where applicable; regressions and limitations are documented; evidence and commit are recorded; and the progress tracker reflects verified facts. Milestone acceptance additionally requires all milestone criteria and owner review where required.

## WL-0 adoption

WL Dev is the governing standard for WL-0 and all subsequent stages. WL-0.1 tracks completion of any remaining review/adoption actions; the existence of this document alone does not prove every WL-0 prerequisite is complete.
