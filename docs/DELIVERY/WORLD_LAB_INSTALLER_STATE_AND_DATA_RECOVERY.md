# World Lab Installer State Machine and Data Recovery

Status: engine-independent design specification; not implemented.
Related contract: WORLD_LAB_SIGNED_UPDATE_MANIFEST_SPEC.md

## Design principles

- Fail closed: untrusted or incomplete artifacts never reach installation.
- Preserve the installed application and user data until Android's package installer completes a valid update.
- Keep update delivery independent from simulation save data.
- Every state transition is explicit, observable, cancellable where safe, and recoverable after process death.
- Never claim an update succeeded until post-install verification confirms it.

## State model

1. **Idle** — no active update operation.
2. **Checking** — retrieve the configured manifest over HTTPS with bounded timeout and redirect policy.
3. **Manifest rejected** — parsing, schema, channel, package, version, URL or signature validation failed.
4. **Update available** — signed manifest is valid and policy permits the version.
5. **Downloading** — download to an app-controlled temporary location; show progress where available.
6. **Download interrupted** — network loss, process death, cancellation or storage failure; retain only resumable data whose server identity and partial-file integrity can be revalidated.
7. **Download complete, unverified** — bytes received but not yet trusted.
8. **Verifying artifact** — compute SHA-256; inspect APK package/version; verify APK signing certificate and all release constraints.
9. **Artifact rejected** — any hash, package, version, signer, size or policy mismatch; quarantine/delete temporary artifact safely.
10. **Ready for user confirmation** — fully verified APK is handed to Android's normal package installer.
11. **User cancelled** — user declined or backed out; installed app and saves remain unchanged.
12. **Install pending** — Android package installer is handling the request; app must not assume success.
13. **Install failed or unresolved** — package installer reports failure, app process disappears, or result cannot yet be verified.
14. **Post-install verification** — re-read installed package identity, version and signer.
15. **Completed** — expected version and signer are installed and verified.
16. **Recovery required** — state or artifact cannot be safely resumed; offer retry from manifest check or return to installed app.

## Transition rules

- Only Checking can produce Update available or Manifest rejected.
- Only a fully validated manifest can start Downloading.
- Downloading can reach Download complete, unverified only after successful completion and durable file close.
- Only Verifying artifact can produce Ready for user confirmation.
- Only Ready for user confirmation may invoke Android's package installer.
- User cancellation never changes app data or reports success.
- Install pending must be reconciled against actual installed package state after process restart.
- Completed requires post-install verification.
- Any unknown or corrupt persisted state transitions to Recovery required, never directly to install.
- Duplicate update requests must be serialized or deduplicated.

## Persistent operation record

Persist only the minimum state needed to recover:
- Operation identifier.
- Manifest schema version and key ID.
- Release channel and expected package/version.
- Expected APK SHA-256 and approved URL identity (avoid storing sensitive query tokens).
- Download file identifier and byte count.
- Current state and last safe transition.
- Non-secret diagnostic code and timestamps.

Revalidate all security-critical facts after restart. Persisted state is a recovery hint, not proof of trust.

## Saved-data separation

- APK replacement must not be the storage mechanism for simulation saves.
- Save data must live in app-private persistent storage with an explicit data-schema version.
- Separate user saves, settings, cache, logs and downloaded update artifacts.
- Cache and update temporary files may be cleaned; user saves must not be treated as cache.
- Avoid destructive schema changes in the same release that introduces the first update path unless migration and rollback have been separately tested.

## Migration protocol

1. Detect current data schema.
2. Create a recoverable backup or transactional snapshot.
3. Validate source data before mutation.
4. Apply a deterministic, versioned migration.
5. Validate migrated data and required invariants.
6. Commit migration marker only after validation.
7. Retain backup through the defined recovery window.
8. On failure, restore or resume from a safe checkpoint and report a clear error.

Migrations must be safe under low storage, process death, repeated launch and partial writes. Unknown newer schemas must be preserved; older app versions must not destructively rewrite them.

## Diagnostics and user recovery

- Provide distinct messages for network, manifest trust, download, storage, APK identity, Android installer and migration failures.
- Include a stable error code and suggested next action.
- Allow retry where safe, but restart security validation from the manifest.
- Never expose secret material or unnecessary personal data in logs.
- Offer optional diagnostic export with sensitive-data review.
- Do not delete the currently installed version or saves as an automatic recovery action.

## Android and engine integration boundary

The state machine is engine-neutral. After production engine approval, map the states to its application lifecycle and native Android bridge. Do not implement an engine plugin, native shell or platform-specific handoff until the production engine, application ID and supported Android range are approved.

## Acceptance criteria

- Every state and allowed transition has unit tests.
- Illegal transitions are rejected.
- Process-death recovery cannot bypass signature/hash/package/signer checks.
- Cancel, retry, low-storage, offline, duplicate-tap and installer-failure paths are tested.
- Save preservation and migration recovery pass automated and physical-device tests.
- Successful update is reported only after installed package/version/signer verification.
