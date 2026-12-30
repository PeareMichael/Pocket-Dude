# World Lab — Universal Grab, Table and Can Update

**Purpose:** A small controlled human interaction experiment to map physical object manipulation for later equivalent AI capabilities.

## Scene
- Replace the previous one-chair test scene with one simple table.
- Place one can on the floor.
- Keep the first-person camera, Android touch movement, desktop keyboard/mouse movement and existing app shell.
- No extra furniture or unrelated mechanics.

## Behaviour semantics
- **INTERACT** remains for object functions such as sitting on a chair. It is not the grab control.
- **GRAB** is a universal physical manipulation capability available to any object that declares itself graspable.
- The on-screen control is GRAB when an object can be acquired. While holding, it becomes PLACE when a valid support surface is targeted and DROP otherwise. Desktop uses G.
- A support surface exposes a generic placement-position contract. The can contains no table-specific placement logic.
- Human and future AI controllers should use the same world-level grab/release/placement rules.

## Test sequence
1. Approach and target the floor can.
2. Press GRAB and verify the can is held.
3. Move while carrying it.
4. Aim at the table and press PLACE.
5. Verify the can rests on the tabletop.
6. Repeat and record failed targets, reach/occlusion limits, instability and recovery.

## Build/version plan
- WLS: 0.2.3 / version code 5.
- WLI: 0.2.4 / version code 6.
- Intended combined update tag: v0.2.4.
- Preserve the original World Lab signing identity and signed combined-manifest verification.

## Evidence boundary
Automated tests cover the generic grabbable contract, held-object state, reparenting, collision disable/restore and placement on a generic support surface. They do not prove physical-phone touch usability, movement while carrying, all physics edge cases or AI execution. The can/table sequence remains planned until the owner installs and tests the update.

Production signing, publication, merge, deployment and installation remain owner-controlled actions.
