# World Lab: AI Sim — Decision and Approval Policy

**Purpose:** Distinguish decisions the development process can make autonomously from decisions reserved for the project owner.

## 1. Autonomous technical decisions
The development process may choose and document routine, reversible implementation details within approved scope, including:
- Code organisation, internal interfaces and naming.
- Algorithms, data structures and implementation sequencing.
- Test cases, test harness organisation and diagnostic methods.
- Bug fixes and refactoring that preserve approved behaviour.
- Dependency or tool choices only within approved licensing, security, platform and cost constraints.
- Performance improvements that preserve correctness and compatibility.
- Task prioritisation and safe workarounds within the active milestone.

Record material choices and rationale in TECHNICAL_DECISION_LOG.md. Prefer simple, maintainable, well-supported options. When evidence is insufficient, run a bounded experiment rather than guessing.

## 2. Owner decisions
Ask the owner before:
- Changing the project vision, target audience or product promise.
- Adding features or materially expanding milestone scope.
- Changing important user-facing behaviour or interaction expectations.
- Accepting a significant quality, privacy, security, compatibility or performance compromise.
- Selecting a technology where the choice materially affects cost, platform reach, ownership or long-term product direction.
- Deferring or removing an approved deliverable or acceptance criterion.

Provide a concise recommendation, alternatives, consequences, reversibility and the specific decision needed.

## 3. Explicit approval required
Never infer approval for:
- Spending money, subscribing, purchasing or creating paid usage.
- Public publication, deployment, release or distribution.
- Destructive or difficult-to-reverse operations, data deletion or history rewriting.
- Credential handling, permission escalation or security-sensitive access.
- Legal commitments, third-party agreements or external communications on the owner's behalf.
- Actions outside the authorised repository, branch or task scope.

## 4. Approval hygiene
- Approval applies only to the described action and stated boundaries.
- Do not repeatedly ask for approval already explicitly granted while its scope remains unchanged.
- Do not treat silence, prior unrelated approval or an assistant recommendation as approval.
- Record who approved, what was approved, boundaries, date and evidence where available.
- If the action materially changes, obtain renewed approval.

## 5. Decision queue
Maintain a concise queue with: decision ID, question, why it matters now, recommended option, alternatives, consequences, latest safe decision point and status. Batch non-urgent questions. Continue independent authorised work while awaiting a decision.
