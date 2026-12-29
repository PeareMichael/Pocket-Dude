# World Lab: AI Sim — Technical Decision Log

This log records material technical and architectural decisions. Keep entries concise and link to relevant roadmap sections, evidence and commits.

## Decision record template

### TDR-XXX — [Decision title]
- **Status:** Proposed / Accepted / Superseded / Rejected
- **Date:**
- **Context and problem:**
- **Options considered:**
- **Decision and rationale:**
- **Consequences and trade-offs:**
- **Evidence / prototype / tests:**
- **Owner approval:** Not required / Pending / Granted (record scope)
- **Related milestone / files / commit:**

## Recorded decisions

### TDR-001 — Genuine top-down 3D from project inception
- **Status:** Accepted by project owner in conversation; recorded in the Master Roadmap.
- **Context:** Choose whether to build a 2D simulation with a possible later 3D conversion, or a genuine 3D simulation from the beginning.
- **Decision:** Build a genuine 3D simulation viewed initially through a top-down camera. Do not treat 2D-to-3D conversion as the plan.
- **Architecture consequence:** Keep authoritative simulation logic independent from rendering and camera presentation so future viewpoints can be added without rebuilding the simulation core.
- **Initial scope:** 3D terrain, buildings, objects, spatially aware agents and mobile-friendly top-down camera controls. Exact engine, renderer and physics strategy remain Stage 0 decisions.
- **Owner approval:** Granted for Option B.
- **Related record:** docs/MASTER_ROADMAP_DRAFT.md, Sections 2 and 3.

### TDR-002 — First enterable world is the Stage 3 target
- **Status:** Recorded planning target; delivery estimate not yet established.
- **Decision:** Target the first enterable, navigable and testable top-down 3D simulation world at Stage 3, after the foundations in Stages 0–2.
- **Constraint:** The earlier 10–14 week estimate is not committed for the 3D direction. Stage 0 must establish feasibility and a defensible estimate.
