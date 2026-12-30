# World Lab Production Engine and Engine-Portability Decision

**Status:** User-approved decision  
**Project:** World Lab: AI Sim  
**Repository:** `PeareMichael/Pocket-Dude` (temporary repository name)  
**Decision date:** 2026-12-30

## Production engine

Godot 4.8 is approved as the initial production engine for World Lab: AI Sim.

This decision authorises proceeding with Godot-specific production planning and implementation, subject to the project's normal testing, compatibility, and approval gates. It does not claim that Android device performance or release readiness has already been verified.

## Permanent architectural principle: preserve foundations and keep the engine replaceable

World Lab must preserve reusable foundations and make the game engine replaceable wherever technically practical.

Keep the following engine-independent wherever reasonably possible:

- Core simulation rules and domain logic.
- World data, object definitions, and portable content formats.
- Save data, schemas, and migration logic.
- AI and simulation decision logic.
- Asset source files, metadata, and organisation.
- Installer, signed update-manifest contract, release metadata, and update infrastructure.
- Stable interfaces between the World Lab core and engine-specific functionality.

Place Godot-specific rendering, physics, scenes, input integration, platform plugins, and other engine-bound functionality behind clearly defined adapters or boundaries where practical.

## Migration expectations and limitations

A future engine change must not require discarding the whole project or rewriting every reusable foundation. However, engine migration is not assumed to be one-click or cost-free. Rendering, physics, scenes, shaders, plugins, editor tooling, and engine-specific integrations may need adaptation or rebuilding. Assets may require conversion, and all migrated systems must be tested.

The architecture should reduce migration cost without overengineering Generation One or delaying a small, complete, usable playable increment.

## Implementation rules

- Apply the World Lab Development Standard (WL Dev).
- Build only the abstractions justified by current needs and credible future compatibility requirements.
- Prefer portable data contracts and stable interfaces over premature generic frameworks.
- Keep engine-specific code isolated and documented.
- Add automated tests for engine-independent logic where practical.
- Verify save compatibility, installer/update compatibility, and real Android device behaviour at the relevant gates.
- Revisit the engine choice only if evidence shows Godot no longer meets World Lab's requirements; do not switch engines speculatively.

## Approval boundary

The user has approved Godot 4.8 as the initial production engine and approved the engine-portability principle described above. This does not approve unrelated changes to product scope, production application identity, signing-key strategy, public release, or deployment. Those remain subject to their own decisions and gates.
