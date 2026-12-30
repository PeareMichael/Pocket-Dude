# World Lab: AI Sim — 3D Engine and Android Feasibility Review

**Status:** Historical Stage 0 comparison; superseded by owner decision dated 2026-12-30 accepting Godot 4.8 as the initial engine direction. Physical-device renderer/performance validation remains outstanding.  
**Research date:** 2026-12-29  
**Decision authority:** This review records the evidence that informed the owner's subsequent Godot 4.8 decision. It is not itself the approval record.

## 1. Evaluation context

World Lab requires a genuine top-down 3D world on Android, with 3D terrain/objects, spatially aware autonomous agents, mobile controls and a simulation core that remains independent of rendering. The Sony Xperia L3 is a legacy compatibility test device; provisional 6GB/8GB/12GB tiers remain as recorded in Master Roadmap Section 13 and TDR-003.

The first question is not which engine can render a demo. It is which engine can support the required 3D presentation and Android delivery while allowing simulation rules, agents, persistence and tests to remain independent of engine scene objects.

## 2. Candidate comparison

| Candidate | Android / 3D evidence | Licensing / ownership | Main strengths | Main risks / costs | Initial position |
|---|---|---|---|---|---|
| **Godot 4.8** | Official Android export workflow; 3D Mobile and Compatibility renderers. Compatibility uses OpenGL; Mobile uses Vulkan. Godot 4.8 docs list Android 7 for Compatibility and Android 9 for Forward+/Mobile. | MIT-licensed, permissive, no engine royalties; preserve required copyright/license notice. | Open source, low licensing lock-in, lightweight logical architecture, Android export and explicit renderer choices. | Need to benchmark 3D performance and scene/agent scale. C# Android export is experimental; GDScript or another validated path is safer for the first prototype. L3 likely requires Compatibility renderer if its OS remains Android 8.1. | **Leading prototype candidate**, not selected. |
| **Unity 6** | Official Android support from Android 8.0/API 26; Vulkan and OpenGL ES 3.1/3.2 supported. Universal Render Pipeline supports Android. | Proprietary terms; Unity Personal currently has a US$200,000 financial eligibility threshold. Confirm current terms and plan eligibility before adoption. Runtime Fee cancellation is documented by Unity. | Mature Android ecosystem, broad tooling, extensive profiling and asset workflows, strong mobile production experience. | Licensing terms and vendor dependency; must verify project architecture can keep simulation core engine-independent. | **Strong alternative** for comparison. |
| **Unreal Engine 5.9** | Official Android development requirements and dedicated mobile forward/deferred rendering paths. | Proprietary EULA and royalty/commercial terms require project-specific review before use. | Powerful 3D tooling and high visual ceiling; mature world-building features. | Official recommended editor hardware is 32GB RAM and 8GB+ graphics RAM; likely disproportionate for a mobile-first simulator at this stage. Greater project/build complexity and potentially heavier device demands. | **Lower priority** unless prototype needs justify it. |

## 3. Xperia L3 implications

Sony's official Xperia L3 specification lists 3GB RAM, MediaTek MT6762 and Android Oreo. Independent device testing identifies the PowerVR GE8320 GPU and Android 8.1 on tested variants. The exact handset build, graphics API and driver must still be read from the physical device.

Godot 4.8's documented renderer requirements create a useful test split:
- **Compatibility renderer:** OpenGL ES 3.0 path; the documented Android minimum is Android 7.0. This is the relevant initial candidate for an Android 8.1 L3.
- **Mobile renderer:** Vulkan path; documented Android minimum is Android 9.0. Do not assume the L3 qualifies.
- **Forward+:** desktop-focused; not a target for the initial mobile build.

Unity's current Android requirements list Android 8.0/API 26 and OpenGL ES 3.1 or Vulkan. This is a possible compatibility route, but the L3's actual runtime-reported graphics capabilities and Unity feature support must be checked.

The Xperia L3 remains a best-effort legacy device. A successful small scene launch would not establish that large worlds or high agent populations are viable.

## 4. Preliminary recommendation

Run the first bounded technical feasibility prototype in **Godot 4.8**, starting with the Compatibility renderer for L3 feasibility and the Mobile renderer on a representative Android 9+ device. Compare a small equivalent Unity 6 URP build if time and environment permit.

Why Godot leads the first experiment:
- MIT licensing and no engine royalty reduce long-term licensing uncertainty.
- The official documentation explicitly distinguishes mobile Vulkan and lower-end OpenGL Compatibility paths.
- Its Android export workflow is documented.
- It is a plausible fit for a modular, mobile-first 3D simulator without requiring Unreal-scale editor hardware.

This is a recommendation for a reversible experiment only. It is not a production engine selection. Unity remains a credible alternative if measured mobile performance, tooling or workflow is materially better. Do not choose based on marketing claims or a single visual demo.

## 5. Required feasibility prototype

Build only a disposable, bounded prototype; do not create production gameplay or lock the architecture yet.

### Prototype scene
- A small genuine 3D terrain surface with visible elevation.
- Several 3D objects/buildings with transforms and basic spatial placement.
- A top-down camera with touch/pointer pan, zoom and rotation.
- A small number of simple moving agent placeholders driven by a renderer-independent simulation model.
- A fixed simulation update policy that can be run headlessly or in tests.
- A basic save/load round trip for world and entity state.

### Measurements
- Clean Android build/export and install.
- Launch, scene load, navigation, pause/resume and save/load.
- Frame time/FPS and stutter under a documented scene.
- App memory, CPU/GPU load, storage, thermal behaviour, battery drain and sustained stability.
- Compare Compatibility vs Mobile renderer where the hardware supports them.
- Confirm simulation state progression is unchanged when render frame rate varies.
- Capture exact device model, OS/build, graphics API, engine version, renderer, build settings and test duration.

### Device matrix
1. Sony Xperia L3 (legacy, best-effort; Compatibility renderer candidate).
2. Representative 6GB Android device (provisional minimum candidate).
3. Representative 8GB Android device (primary development target).
4. 12GB+ device where available (enhanced scaling reference).

Do not invent agent-count or FPS acceptance thresholds before the first measured baseline. Record the scenario and scale for every comparison.

## 6. Exit criteria for engine decision

A production engine recommendation can be made only after:
- At least one candidate builds and runs on the representative primary target.
- The L3 compatibility path has a measured pass/fail result or documented blocker.
- The renderer-independent simulation boundary is demonstrated by tests.
- The same representative scene is compared on relevant candidates where feasible.
- Build/export reproducibility, profiling, Android lifecycle and save/load are checked.
- Licensing, maintenance, platform reach, toolchain and lock-in trade-offs are documented.
- Risks and limitations are updated in the Progress and Risk Register.

The final engine choice is a material technology decision. Present the evidence and recommendation for owner approval before committing the production architecture.

## 7. Sources

Official/current documentation consulted:
- Godot 4.8 system requirements: https://docs.godotengine.org/en/4.8/about/system_requirements.html
- Godot Android export: https://docs.godotengine.org/en/latest/tutorials/export/exporting_for_android.html
- Godot renderer overview: https://docs.godotengine.org/en/latest/tutorials/rendering/renderers.html
- Godot MIT license: https://godotengine.org/license/
- Unity 6.0.7 Android requirements: https://docs.unity.com/en-us/engine/6000.7/manual/platform-specific/android/introducing/requirements-and-compatibility
- Unity licensing eligibility: https://unity.com/pages/license-compliance
- Unity Runtime Fee cancellation: https://unity.com/blog/unity-is-canceling-the-runtime-fee
- Unreal Engine 5.9 Android requirements: https://dev.epicgames.com/documentation/unreal-engine/android-development-requirements-for-unreal-engine?application_version=5.9
- Unreal Engine hardware requirements: https://dev.epicgames.com/documentation/unreal-engine/hardware-and-software-specifications-for-unreal-engine?lang=en-US
- Unreal Engine mobile rendering: https://dev.epicgames.com/documentation/en-us/unreal-engine/mobile-rendering-and-shading-modes-for-unreal-engine
- Sony Xperia L3 official specifications: https://www.sony.co.uk/electronics/support/mobile-phones-tablets-mobile-phones/xperia-l3/specifications
- Xperia L3 independent hardware/OS review: https://www.notebookcheck.net/Sony-Xperia-L3-Smartphone-Review.416049.0.html

Specifications and licensing can change. Re-check the selected engine version's current documentation and legal terms before production adoption.


## 8. Owner decision update — 2026-12-30

The owner has since accepted **Godot 4.8 as the initial engine direction**. The earlier statements in this review that Godot was only a prototype candidate and that no engine had been selected are historical and superseded. Keep the simulation/world/save/AI core engine-independent behind adapters.

This acceptance does not prove device compatibility or performance. Renderer selection, Android export reliability on the actual target, physical-device visual/input checks, memory/thermal behaviour and sustained performance remain evidence tasks. The initial first-person one-chair Generation One scope is defined in the Master Product Specification and First Playable Vertical Slice; the earlier top-down prototype scene in this review is historical feasibility context, not the current product scope.
