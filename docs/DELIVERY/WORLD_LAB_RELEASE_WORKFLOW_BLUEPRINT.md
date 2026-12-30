# World Lab Release Workflow Blueprint

Status: preparation specification; not an operational workflow.
Branch: prereq/worldlab-installer-update-foundation

## Purpose

Define a secure, repeatable Android release pipeline based on the audited Syntax delivery approach, without copying Syntax identity, hard-coding an unapproved World Lab application ID, selecting an engine, accessing secrets, or publishing artifacts.

This blueprint is engine-neutral. The production engine remains subject to owner approval. Godot 4.8 is currently recommended, not yet approved.

## Required inputs

The workflow must fail before build/signing if any required input is missing or inconsistent:

- Explicit release channel (for example, internal, beta, stable).
- Approved production Android application ID, read from a single authoritative project configuration.
- Approved engine and pinned engine/toolchain version.
- Exact source commit SHA.
- Release version name and strictly increasing version code.
- Android SDK/build-tools versions pinned or controlled by the build environment.
- APK signing identity reference and manifest publisher key reference, both World Lab-specific unless a later explicit decision says otherwise.
- Approved HTTPS artifact origin and path policy.
- Trusted manifest schema version and key ID.

No real secret values belong in repository files or workflow logs.

## Workflow stages

1. **Preflight**
   - Check branch/ref and exact source SHA.
   - Validate required release metadata and application ID.
   - Reject placeholder IDs, feasibility/prototype IDs, malformed versions, dirty/uncommitted release inputs, and unsupported channels.
   - Record toolchain versions.

2. **Quality gates**
   - Run formatting/static checks where applicable.
   - Run unit tests and manifest/update-policy tests.
   - Run engine export/import validation and Android export checks after the production engine is approved.
   - Preserve test logs and machine-readable results.

3. **Build**
   - Build the Android package from the exact source SHA.
   - Use a reproducible/pinned toolchain where practical.
   - Produce one clearly identified APK for the selected channel.
   - Do not silently fall back to a debug or differently signed artifact.

4. **APK signing and identity validation**
   - Sign with the dedicated World Lab Android APK signing identity.
   - Verify package ID, version code/name, APK signature and certificate fingerprint.
   - Compare the certificate fingerprint with the independently approved release configuration.
   - Never print passwords, keystore bytes, private keys, or secret-bearing environment variables.

5. **Artifact integrity**
   - Compute SHA-256 from the final signed APK.
   - Record exact size, filename, version, channel, source commit and certificate fingerprint.
   - Recompute the hash after upload/download in verification jobs.

6. **Manifest generation and signing**
   - Generate the exact schema in WORLD_LAB_SIGNED_UPDATE_MANIFEST_SPEC.md.
   - Use a separate World Lab manifest-publisher private key.
   - Sign only the canonical payload; verify the generated signature with the pinned public key before publication.
   - Reject a manifest whose package, channel, version, URL origin/path, key ID or hash differs from the release metadata/artifact.

7. **Artifact verification**
   - Download the staged APK and manifest into a clean verification job.
   - Verify manifest signature, schema, APK hash, package ID, version and APK signing certificate.
   - Confirm APK and manifest are a matched pair.

8. **Approval and publication**
   - Require a human approval gate before publication to any user-facing channel.
   - Publish APK and manifest as one logically atomic release pair.
   - Never publish a manifest that points to an unavailable or unverified APK.
   - Do not create a public GitHub release unless separately approved.

9. **Post-publication checks**
   - Fetch the published manifest and APK from the intended HTTPS endpoints.
   - Verify signatures and hashes again.
   - Record immutable release evidence and rollback target.
   - Installation remains user-confirmed through Android's normal package installer.

## Secret handling

- Store secret material only in GitHub Actions secrets or an approved external secret manager.
- Use least-privilege workflow permissions and environment-scoped secrets.
- Prefer protected release environments with required reviewers.
- Do not expose secrets to pull-request code from untrusted forks.
- Never echo secret values, encode them into artifacts, commit them, or place them in issue comments.
- Rotate credentials after suspected exposure and document key rotation.
- APK signing key and manifest publisher key are separate trust roles.

## Workflow permissions

Default to read-only repository permissions. Grant only the minimum permissions required for artifact upload or the explicitly approved publication target. Do not grant broad repository write permissions merely to build an APK.

## Failure behaviour

Fail closed. A failed test, missing secret, invalid signature, mismatched package/certificate/version, unexpected redirect, hash mismatch, or unavailable artifact must stop the pipeline. No partial release or automatic fallback is permitted.

## Not authorised by this blueprint

- Choosing or freezing the production engine or application ID.
- Creating, retrieving, copying, or rotating private keys.
- Reusing Syntax private key material.
- Creating GitHub Actions secrets.
- Running a production signing workflow.
- Publishing releases or deploying artifacts.
- Installing or updating a device.

## Acceptance criteria for later implementation

- Workflow is engine-specific only after engine approval.
- All toolchain versions and release inputs are explicit.
- Secret scanning and log review show no exposed secret material.
- Negative tests prove each preflight/signature/hash/identity failure blocks release.
- Staged artifact verification proves APK and manifest correspondence.
- Publication requires approval and cannot occur from an untrusted pull request.
- Successful and failed runs retain useful non-secret diagnostics.
