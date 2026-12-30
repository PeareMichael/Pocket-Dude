# World Lab — Pebble, Universal Throw and Aiming Update

**Status:** In progress — implementation committed to the feature branch; automated validation pending. This is not a signed or published update.

## Baseline and continuity

- Repository: `PeareMichael/Pocket-Dude`.
- Starting point: the exact source commit used by the published and owner-tested `v0.2.4` combined update, `43b786060614d9424b4f3b51374936def6a36b58`.
- Preserve the existing first-person view, movement, chair sit/stand, table, can, universal-grab controller, installer and signing identity.
- WLS advances from version `0.2.3` / code `5` to `0.2.4` / code `6`.
- WLI remains `0.2.4` / code `6` as the unchanged companion; validate its embedded WLS payload and do not reinstall an already-current WLI.

## Included interaction changes

1. Add one small physical pebble to the existing world. It uses the same `world_lab_grabbable` group and `GrabbableObject` contract as the can.
2. Preserve object-agnostic GRAB and carrying. The controller must not special-case the can or pebble.
3. While an object is held, show a separate `↗ THROW` control. Keep the existing PLACE/DROP control available.
4. Show a small, high-contrast aiming dot in the exact centre of the view while holding an object; hide it after release.
5. THROW releases the held object, restores its world parent and collision settings, and applies an impulse along the camera's forward direction. Desktop uses `T`; Android uses the on-screen THROW control.
6. Keep existing movement and chair interactions unchanged.

## Automated acceptance checks

- Scene loads under Godot 4.8.
- Exactly one table and one chair remain; can and pebble are both registered grabbable objects.
- The same generic grab/carry path acquires both objects.
- The can can still be placed on the table.
- Holding the pebble shows the centre aiming dot and separate THROW control.
- Throw clears held state, restores collision/world ownership and produces forward velocity.
- The aiming dot and THROW control hide after release.
- Existing chair sit/stand regression passes.
- Android WLS export metadata progresses correctly; WLI unit tests pass and the exact WLS candidate plus SHA-256 are embedded in the installer candidate.

## Generation Three reconciliation carry-forward

**GRAB is a universal capability for every applicable grabbable item**, not a can-specific or pebble-specific feature. New physical objects should opt into the shared grabbable contract; they must not require a new object-specific grab implementation. Keep the human interaction controller and future AI manipulation path on the same world-level grab/release/placement rules.

## Protected actions

This branch may run unsigned build and test validation only. Do not sign, publish, create a release, merge, deploy or install on the owner's phone without separate explicit approval. Preserve the original World Lab signing identity and last-known-good update.
