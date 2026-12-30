# World Lab: AI Sim — Current Starting Point and Continuation Plan

**Date:** 2026-12-30  
**Status:** Owner-approved; documentation update pending review  
**Purpose:** Preserve the current working version as the continuous foundation through Generation Three.

## Core rule: continue the current version

This project must continue from the current working World Lab version. This plan does **not** restart, reset, replace, downgrade or create a separate app baseline. V0.0.1 is only the name of the review/reconciliation checkpoint; it is not an application version number. Keep the current installed/working build and source baseline, and record its exact identifiers during the review.

Every subsequent change is delivered as a small compatible update to the latest accepted working version. Do not jump to a clean rebuild or overwrite the current baseline. Each update must preserve working features, include regression checks, be packaged and installed through the established update path, and be verified before it becomes the next accepted baseline. If an update fails, stop progression, diagnose and repair that update path, and retain the last known-good version.

## Existing foundation to preserve

- Existing one-chair 3D world remains the foundation.
- First-person viewpoint; no visible player body.
- Existing movement and sitting behaviour.
- Android touch usability.
- WLU-001 installation/component verification and owner-confirmed movement and sitting remain recorded evidence.
- Preserve compatible saves/data, working features and the existing signing identity.
- Godot 4.8 remains the accepted initial engine direction; keep core simulation/world/save/AI capabilities behind engine-independent boundaries/adapters.

This does not claim that every Generation One acceptance criterion is complete.

## V0.0.1 — review and reconciliation checkpoint

Review the current repository and current application/build baseline, implementation, update/installer path, owner-confirmed test evidence, specifications, dependencies, automated tests and open risks. Reconcile stale or contradictory documents and record the exact source/build baseline. This is a documentation and verification checkpoint inside the current version's progression—not a restart, new application build or replacement baseline.

## Three sequential interaction increments

Add a table and a can to the existing one-chair world. They are additions to the current world, not a replacement world. Deliver each increment as its own small update built on the latest accepted version:

### Interaction increment 1 — universal GRAB and carry only
Implement a reusable, object-agnostic GRAB capability. The user can pick up and carry the can. Do not implement throwing or hitting in this increment. Demonstrate that the interaction is not hard-coded solely for the can. Preserve movement and sitting.

### Interaction increment 2 — pick up and throw
Extend the accepted GRAB/carry system so the user can pick up and throw the can. Preserve the existing grab, carry, movement and sitting behaviour.

### Interaction increment 3 — hit the can off the table
Extend the accepted interaction so the user can pick up, throw and hit/knock the can off the table. Preserve all earlier working behaviour.

Do not combine the three increments into one undifferentiated change, skip acceptance between them, or begin Generation Three early.

## Update reliability and acceptance gate

For every update through Generation Three:
1. Build from the latest accepted source/build baseline and record the parent version/commit.
2. Keep the change narrowly scoped; do not bundle unrelated work.
3. Verify build/package integrity and required version/component metadata.
4. Verify installer/update detection and installation, including safe handling/closure of files and streams, replacement of existing files, rollback/failure behaviour where supported, and no false “success” report.
5. Run targeted tests plus regression checks for all inherited working behaviour.
6. Verify on the owner's physical Android device when owner-device acceptance is required; do not substitute an emulator result for that acceptance.
7. If any required check fails, do not promote the update. Keep the previous known-good version as the baseline, fix the failure, rebuild and retest.
8. Promote an update to the next accepted baseline only after its evidence is recorded and the owner has verified the install/behaviour where required.

No claim that an update is installable, published or accepted may be made without evidence. Keep release/publication, signing, merge, deployment and installation approval boundaries intact.

## Generation Three entry condition

Move to Generation Three only after all three interaction increments are implemented, individually tested, regression-checked, installed/verified as required and reviewed. Generation advancement follows **Small → Complete → Improve → Expand**: build on the working foundation, improve existing features, add manageable functionality, test, fix instability, preserve compatibility and deliver a genuinely usable result.

## Current status

- Current working version: retained as the foundation; exact version/source identifiers to be confirmed during V0.0.1 review.
- V0.0.1 review/reconciliation: active next checkpoint.
- Interaction increments 1–3: approved plan; not yet claimed implemented or tested.
- Generation Three: not started; gated on completion and review of all three increments.
- Update reliability: mandatory acceptance concern for every update, not a one-time check.


## Mandatory continuous-update rule
Continue from the **current working World Lab version** through Generation Three. Each increment is delivered as a small compatible update based on the latest accepted version. Do not restart or replace the baseline. Every update must pass build/package checks, update detection and installation checks, file/stream handling checks, targeted tests and regression tests. Verify on the owner's physical device when required. If any check fails, stop, keep the last known-good version, fix the failure and retest; do not promote or describe a failed update as accepted. The next increment starts only from the latest verified, accepted update.

## Interaction sequence
1. **Universal GRAB and carry only:** reusable/object-agnostic; pick up and carry the can; no throwing or hitting.
2. **Pick up and throw:** extend the accepted grab/carry behaviour.
3. **Hit the can off the table:** extend the accepted pickup/throw behaviour to hit or knock the can off the table.

The current one-chair world remains intact and the table/can are additions to it. Proceed to Generation Three only after all three increments are implemented, tested and reviewed.
