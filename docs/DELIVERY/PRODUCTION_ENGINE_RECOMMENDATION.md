# World Lab: AI Sim — Production Engine Recommendation

**Decision status:** Recommendation prepared; owner approval still required before production engine selection.
**Prepared:** 2026-12-30
**Scope considered:** Mobile-first genuine 3D simulation; Generation One is a small first-person house-and-garden exploration slice. Simulation logic must remain independent of rendering and engine scene objects.

## Recommendation

**Recommend Godot 4.8 as the production engine, subject to a short production-readiness gate and owner approval.**

This is a recommendation, not an engine-selection approval. Do not treat the existing disposable Godot feasibility branch as production code, and do not begin irreversible architecture or release configuration until the owner approves the engine and the production Android identity is settled.

## Why Godot 4.8 is the best fit

- **Right-sized for the initial product:** Generation One is deliberately small: a house, garden, first-person movement/look and basic environment. It does not require a large high-end rendering pipeline or an extensive agent population at launch.
- **Android paths are documented:** Godot 4.8 supports Android export, and its official documentation describes both the Compatibility renderer (OpenGL ES 3.0 baseline) and Mobile renderer (Vulkan). This provides a practical way to target a wider range of Android devices while using a higher-capability path where supported. The exact renderer/device matrix still needs real-device tests. [Godot Android export](https://docs.godotengine.org/en/latest/tutorials/export/exporting_for_android.html) [Godot renderer overview](https://docs.godotengine.org/en/latest/tutorials/rendering/renderers.html) [Godot system requirements](https://docs.godotengine.org/en/latest/about/system_requirements.html)
- **Native Android integration is possible:** Godot's official Android download page lists an Android plugin AAR library, providing a documented route to implement a native Java/Kotlin bridge for package-installer hand-off if the final integration design requires it. This is not proof that the Syntax Java Activity can be copied directly; it must be adapted to Godot's plugin/lifecycle model. [Godot Android downloads and AAR library](https://godotengine.org/download/android/)
- **Lower licensing lock-in:** Godot is MIT-licensed. The project must preserve the applicable license notice, but it avoids an engine subscription/royalty dependency. [Godot license](https://godotengine.org/license/)
- **Architecture can remain portable:** Keep simulation state, world rules, persistence, update policy and acceptance tests in engine-independent modules/contracts. Godot should own rendering, input and platform adapters, not the authoritative simulation model.

## Candidate comparison

| Candidate | Advantages for World Lab | Disadvantages / risks | Assessment |
|---|---|---|---|
| **Godot 4.8** | MIT licence; no engine royalty; official Android export; Compatibility and Mobile renderers; native Android plugin AAR path; good fit for small modular 3D scope. | Smaller commercial ecosystem than Unity; mobile renderer/device performance must be measured; Android plugin lifecycle and signing/export pipeline need implementation; C# Android export remains experimental, so use GDScript for engine-side code or isolate native code behind a tested plugin. | **Best overall fit.** |
| **Unity 6 (current 6000.7 docs)** | Mature Android toolchain; Android 8/API 26+; Vulkan and OpenGL ES 3.1/3.2; URP supported on Android; broad profiling, assets and developer ecosystem. [Official Android requirements](https://docs.unity.com/en-us/engine/6000.7/manual/platform-specific/android/introducing/requirements-and-compatibility) | Proprietary engine dependency and licensing eligibility/terms to monitor; more engine-specific surface area than needed for the initial scope; still requires strict separation of simulation from Unity objects. | Strong fallback if measured Godot results or tooling are inadequate. |
| **Unreal Engine 5.9** | High-end 3D authoring and mobile forward/deferred paths; Android supports OpenGL ES 3.2 and Vulkan on compatible devices. [Android requirements](https://dev.epicgames.com/documentation/unreal-engine/android-development-requirements-for-unreal-engine?application_version=5.9) [Mobile rendering](https://dev.epicgames.com/documentation/en-us/unreal-engine/mobile-rendering-and-shading-modes-for-unreal-engine) | Much heavier editor/build requirements; Epic recommends 32 GB RAM and 8 GB+ graphics memory for development; high-end feature set is unnecessary for the minimal initial slice. [Hardware requirements](https://dev.epicgames.com/documentation/unreal-engine/hardware-and-software-specifications-for-unreal-engine?lang=en-US) | Not recommended for current scope. |

## Important qualifications

- The earlier Stage 0 feasibility document predates the latest accepted Generation One direction. Its top-down camera and agent-placeholder prototype are not valid Generation One requirements. The engine decision should be assessed against first-person walking/look in a small house and garden, while keeping later camera modes and agents possible.
- Godot's Compatibility renderer has the broadest hardware reach, but renderer labels do not guarantee a specific device will perform acceptably. Test the actual target phones, drivers, frame pacing, memory, thermals and battery.
- Godot 4.8's current documentation identifies Android 7.0 as the minimum OS for Compatibility exports and Android 9.0 for Mobile/Forward+ exports. The recommended editor hardware requirements are different from the minimum requirements for running an exported game. [Godot system requirements](https://docs.godotengine.org/en/latest/about/system_requirements.html)
- Godot 4.8 documentation says C# Android export is experimental. Prefer GDScript for initial engine-side gameplay and use a small, isolated Java/Kotlin Android plugin only for platform functions that genuinely require native APIs. [Godot Android export](https://docs.godotengine.org/en/latest/tutorials/export/exporting_for_android.html)
- The Android installer/update system should remain engine-independent at the protocol and release-workflow levels. If Godot is approved, implement only the platform adapter through a Godot Android plugin; do not port the entire Syntax Activity or duplicate the app runtime.

## Required readiness gate before production implementation

- Approve Godot 4.8 as the production engine.
- Reconcile the existing Stage 0 prototype and roadmap to the accepted first-person Generation One scope.
- Define the production Android application ID and freeze it before first signed release.
- Create dedicated World Lab APK-signing and update-manifest signing identities; reuse Syntax's workflow and verification pattern, not its private key material.
- Confirm the supported Android OS/device tiers and select a representative primary test device.
- Build a minimal first-person house/garden benchmark using the Compatibility renderer and, where supported, compare the Mobile renderer.
- Verify export reproducibility, app lifecycle, save/load and performance before finalising the native installer adapter.
- Keep the simulation core and save schema independent of Godot scene nodes and rendering.

## Recommendation outcome

Proceed on the basis of **Godot 4.8 as the recommended candidate** for planning and reversible feasibility work. Do not mark the production engine as selected, merge the feasibility branch, freeze the package ID, sign a production APK or make a release until the owner explicitly approves this recommendation and the readiness gates are met.
