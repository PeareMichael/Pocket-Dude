"""Static contract and bounded recovery tests for the WLDS-G1 operator menu.

These checks validate the repository's documented menu contract. They do not
claim to exercise ChatGPT UI callbacks, an autonomous agent, or production
checkpoint restoration.
"""
from pathlib import Path
import tempfile
import unittest

ROOT = Path(__file__).resolve().parents[1]
MENU = ROOT / "docs" / "DEVELOPMENT" / "WLDS_G1_MINIMAL_OPERATIONAL_MENU.md"

CONTROLS = (
    "## GREEN — AUTO CONTINUE",
    "## AMBER — APPROVAL SEQUENCE",
    "## RED — POSSIBLE FUTURE PROBLEMS & FIXES",
)
SHARED_PREFLIGHT = "**Shared-state preflight:** Read and validate `worldlab/execution_state.json`"


def contract_errors(markdown: str) -> list[str]:
    errors = []
    for heading in CONTROLS:
        if markdown.count(heading) != 1:
            errors.append(f"expected exactly one control section: {heading}")
        else:
            section_start = markdown.index(heading)
            next_heading = markdown.find("\n## ", section_start + len(heading))
            section = markdown[section_start:] if next_heading < 0 else markdown[section_start:next_heading]
            if SHARED_PREFLIGHT not in section:
                errors.append(f"control does not use shared-state preflight: {heading}")

    if markdown.count("## GREEN — AUTO CONTINUE") + markdown.count(
        "## AMBER — APPROVAL SEQUENCE"
    ) + markdown.count("## RED — POSSIBLE FUTURE PROBLEMS & FIXES") != 3:
        errors.append("menu must expose exactly three documented controls")

    if markdown.count("worldlab/execution_state.json") < 4:
        errors.append("all three controls and the shared-state section must reference the canonical JSON state")

    if markdown.count("## One shared operating state") != 1:
        errors.append("one canonical shared operating-state section is required")

    shared_start = markdown.find("## One shared operating state")
    if shared_start >= 0:
        shared_end = markdown.find("\n## ", shared_start + 1)
        shared = markdown[shared_start:] if shared_end < 0 else markdown[shared_start:shared_end]
        for required in ("Current task and lifecycle status", "Blocking dependencies and approvals",
                         "Checks executed and results", "Next authorised action and recovery checkpoint"):
            if required not in shared:
                errors.append(f"shared state is missing field: {required}")

    if "Never merge, publish, release, deploy" not in markdown:
        errors.append("protected-action boundary is missing")
    if "Silence and acknowledgement are not approval" not in markdown:
        errors.append("approval workflow must reject implicit consent")
    return errors


class WldsMenuContractTests(unittest.TestCase):
    def test_three_controls_share_one_state_contract(self):
        errors = contract_errors(MENU.read_text(encoding="utf-8"))
        self.assertEqual(errors, [], "\n".join(errors))

    def test_failure_is_detected_and_known_good_checkpoint_recovers(self):
        """Corrupt an isolated copy, detect it, then restore the saved snapshot."""
        original = MENU.read_bytes()
        with tempfile.TemporaryDirectory() as directory:
            candidate = Path(directory) / "menu.md"
            candidate.write_bytes(original)
            known_good = candidate.read_bytes()

            corrupted = known_good.replace(
                SHARED_PREFLIGHT.encode("utf-8"),
                b"**Shared-state preflight intentionally removed:**",
                1,
            )
            candidate.write_bytes(corrupted)
            self.assertTrue(contract_errors(candidate.read_text(encoding="utf-8")))

            # Recovery is deliberately confined to the temporary test copy.
            candidate.write_bytes(known_good)
            self.assertEqual(candidate.read_bytes(), known_good)
            self.assertEqual(contract_errors(candidate.read_text(encoding="utf-8")), [])

        # The repository source is never modified by the simulated failure.
        self.assertEqual(MENU.read_bytes(), original)


if __name__ == "__main__":
    unittest.main()
