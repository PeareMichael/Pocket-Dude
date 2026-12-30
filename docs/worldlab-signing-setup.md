# WorldLab signing setup — handoff record

Status: in progress; configuration is not yet verified.

## User-approved direction
- WorldLab should use its own newly generated signing identities rather than reusing the Syntax signing key.
- Prepare the complete set of GitHub Actions secrets so the user only needs to copy/paste secret names and values.
- Keep all private key material out of chat, repository files, commits, logs, and screenshots.
- Do not publish or release anything without the user's approval.

## Important constraints
- Do not generate or label keys until the WorldLab repository's actual workflow and signing implementation have been inspected.
- Confirm the required algorithms, encodings, filenames, aliases, and environment-variable names from the repository before preparing secrets.
- The previously discussed Ed25519 secret name was not verified against the actual WorldLab workflow. Do not assume it is correct.
- The existing Syntax signing key file is separate and must remain untouched.

## User-entered secrets so far
The user reports having created these five GitHub secrets based on earlier instructions:
1. WORLDLAB_ANDROID_KEYSTORE_PASSWORD
2. WORLDLAB_ANDROID_KEY_ALIAS
3. WORLDLAB_ANDROID_KEYSTORE_BASE64
4. WORLDLAB_ANDROID_KEYSTORE_FILENAME

The conversation's earlier count and list were inconsistent: the user said the first secret was done, then entered secrets 2–5. The exact current GitHub secret inventory has not been inspected. The values have not been verified.

Earlier guidance also suggested:
- WORLDLAB_ANDROID_KEY_PASSWORD
- WORLDLAB_PLUGIN_ED25519_PRIVATE_KEY_PKCS8_BASE64

Those names are provisional only and must not be treated as authoritative until checked against the repository.

## Next actions
1. Obtain/confirm the WorldLab repository URL from the user.
2. Inspect its release/build workflows and signing code.
3. Determine the exact minimal secret set and generate fresh compatible keys locally/securely, without exposing key material.
4. Provide the user with each exact GitHub secret name and its corresponding value in separate copyable blocks. Avoid asking the user to perform key generation or conversion.
5. Verify workflow configuration and signing behavior without publishing a release.
6. Report exact files/branch/commit for any repository changes and read them back for verification.

## Safety
Never commit secrets or private keys. Never claim the GitHub secrets are configured or signing works until there is evidence from the workflow or a safe verification run.
