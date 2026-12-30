# WLDS-G1 — World Lab Development System Baseline

**Identifier:** `WLDS-G1`  
**Name:** World Lab Development System, Generation 1 baseline  
**Baseline source commit:** `ef2f6913ae0cd7a254fbbc3aebe586b908c24ebf`  
**Baseline record created:** 2026-12-30  
**Status:** Documented foundation baseline; operational acceptance remains evidence-gated.

## Purpose

Establish one permanent, generation-independent development system for World Lab. The G1 label identifies the first recorded baseline, not a separate copy of the system. The same system evolves across later product generations.

## Included system capabilities and authorities

- **WL Dev:** end-state-first, progressive development standard and definition of done.
- **WLCC:** command-centre operating model for prioritisation, decisions, approvals, progress and safe continuation.
- **WLEAS:** cross-cutting engineering assurance and risk management.
- **WLDM:** development management, dependencies, milestones and continuity.
- **WL-ADE:** end-to-end development workflow, lifecycle handoffs, validation and approval boundaries.
- Shared architecture, build/test automation, security, documentation and release-evidence practices.

## Baseline evidence

The repository at the source commit contains the development framework, development rules, master technical architecture and autonomous development workflow records. The Generation Two interaction/installer workflow at this commit completed successfully (GitHub Actions run `52752952300`), including Godot import, interaction tests, main-scene smoke test, Android export and installer build/test.

This evidence demonstrates that selected development and validation paths execute. It does not establish that every WLDS capability is implemented, continuously automated or accepted by owner review.

## Invariants

1. One shared development system serves every generation.
2. Generation-specific scope, tasks, tests, patch history and acceptance records remain separate.
3. Product scope, material technology changes and protected actions remain owner-controlled.
4. No task, test, device validation, release or acceptance is claimed without evidence.
5. Keep the system extensible without duplicating the shared infrastructure.
6. Major-generation promotion triggers a review that consolidates accepted patches, addresses justified technical debt and records the next baseline.

## Generation-specific relationship

- `WLDS-G1`: this initial recorded development-system baseline.
- `WLDS-G2` and later: subsequent accepted snapshots of the same evolving system, not parallel implementations.
- Product baselines use `WLG1`, `WLG2`, and so on.

## Acceptance still required

This is a source-controlled baseline record, not a claim that the entire development system has passed end-to-end owner acceptance. Operational capabilities must be individually linked to implementation, automated/manual evidence and limitations. Update this record when that evidence changes materially.
