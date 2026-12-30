"""Tests for the shared WLDS-G1 structured execution-state engine."""
from copy import deepcopy
from pathlib import Path
import tempfile
import unittest

from worldlab.wlds_execution_state import (StateError, dependency_readiness, load_state,\n                                           save_state, select_next_task, transition)

ROOT = Path(__file__).resolve().parents[1]
SEED = ROOT / "worldlab" / "execution_state.json"


class ExecutionStateTests(unittest.TestCase):
    def setUp(self):
        self.state = load_state(SEED)
        # Each test gets a deterministic in-progress task, independent of the
        # checked-in seed's latest evidence-backed lifecycle status.
        self.state[\"tasks\"][0][\"status\"] = \"In Progress\"
        self.state[\"events\"] = []

    def test_valid_lifecycle_transitions_are_recorded(self):
        state = transition(self.state, "WLDS-OPS-STATE-001", "Implemented",
                           reason="Implementation committed")
        state = transition(state, "WLDS-OPS-STATE-001", "Tested",
                           reason="Automated tests executed", evidence="CI run #123 passed")
        state = transition(state, "WLDS-OPS-STATE-001", "Verified",
                           reason="Acceptance criteria reviewed", evidence="Read-back and test evidence")
        task = state["tasks"][0]
        self.assertEqual(task["status"], "Verified")
        self.assertEqual([event["to"] for event in state["events"]], ["Implemented", "Tested", "Verified"])

    def test_blocked_transition_requires_recovery_reason_and_can_resume(self):
        blocked = transition(self.state, "WLDS-OPS-STATE-001", "Blocked",
                             reason="Dependency unavailable")
        resumed = transition(blocked, "WLDS-OPS-STATE-001", "In Progress",
                             reason="Dependency restored; retry authorised")
        self.assertEqual(resumed["tasks"][0]["status"], "In Progress")
        self.assertEqual([event["to"] for event in resumed["events"]], ["Blocked", "In Progress"])

    def test_unsafe_transitions_and_missing_evidence_are_rejected(self):
        with self.assertRaises(StateError):
            transition(self.state, "WLDS-OPS-STATE-001", "Accepted",
                       reason="Skip verification")
        with self.assertRaises(StateError):
            transition(self.state, "WLDS-OPS-STATE-001", "Tested",
                       reason="No test evidence")
        with self.assertRaises(StateError):
            transition(self.state, "WLDS-OPS-STATE-001", "Verified",
                       reason="Skip implementation")
        with self.assertRaises(StateError):
            transition(self.state, "MISSING", "In Progress",
                       reason="Unknown task")

    def test_accepted_requires_explicit_approval(self):
        verified = deepcopy(self.state)
        verified["tasks"][0]["status"] = "Verified"
        with self.assertRaises(StateError):
            transition(verified, "WLDS-OPS-STATE-001", "Accepted",
                       reason="No owner approval")
        accepted = transition(verified, "WLDS-OPS-STATE-001", "Accepted",
                              reason="Owner accepted bounded task", approval_id="OWNER-APPROVAL-001")
        self.assertEqual(accepted["tasks"][0]["approval_id"], "OWNER-APPROVAL-001")

    def test_dependency_ready_task_is_selected(self):
        self.state["tasks"] = [
            {"task_id": "A", "title": "Independent task", "status": "Ready",
             "dependencies": [], "approval_required": False},
            {"task_id": "B", "title": "Dependent task", "status": "Ready",
             "dependencies": ["A"], "approval_required": False},
        ]
        readiness = dependency_readiness(self.state)
        self.assertTrue(readiness[0]["ready"])
        self.assertFalse(readiness[1]["ready"])
        self.assertEqual(select_next_task(self.state)["task_id"], "A")

    def test_blocked_task_reports_exact_unmet_dependency(self):
        self.state["tasks"] = [
            {"task_id": "A", "title": "Predecessor", "status": "In Progress",
             "dependencies": [], "approval_required": False},
            {"task_id": "B", "title": "Successor", "status": "Ready",
             "dependencies": ["A"], "approval_required": False},
        ]
        readiness = dependency_readiness(self.state)
        self.assertFalse(readiness[1]["ready"])
        self.assertEqual(readiness[1]["blockers"], ["A"])
        self.assertEqual(select_next_task(self.state)["task_id"], "A")

    def test_dependency_resolution_unlocks_task(self):
        self.state["tasks"] = [
            {"task_id": "A", "title": "Predecessor", "status": "In Progress",
             "dependencies": [], "approval_required": False},
            {"task_id": "B", "title": "Successor", "status": "Ready",
             "dependencies": ["A"], "approval_required": False},
        ]
        self.state = transition(self.state, "A", "Implemented", reason="Predecessor complete")
        readiness = dependency_readiness(self.state)
        self.assertTrue(readiness[1]["ready"])
        self.assertEqual(select_next_task(self.state)["task_id"], "A")

    def test_unknown_dependency_and_missing_approval_block_or_reject(self):
        self.state["tasks"] = [
            {"task_id": "A", "title": "Approval-gated task", "status": "Ready",
             "dependencies": [], "approval_required": True},
        ]
        self.assertFalse(dependency_readiness(self.state)[0]["ready"])
        self.assertEqual(dependency_readiness(self.state)[0]["blockers"], ["approval"])
        self.state["tasks"][0]["dependencies"] = ["MISSING"]
        with self.assertRaises(StateError):
            dependency_readiness(self.state)

    def test_atomic_save_load_recovery_preserves_known_good_state(self):
        with tempfile.TemporaryDirectory() as directory:
            path = Path(directory) / "state.json"
            save_state(path, self.state)
            known_good = path.read_bytes()
            path.write_text('{"schema_version":999,"project_id":"bad","tasks":[],"events":[]}', encoding="utf-8")
            with self.assertRaises(StateError):
                load_state(path)
            path.write_bytes(known_good)
            recovered = load_state(path)
            self.assertEqual(recovered, self.state)


if __name__ == "__main__":
    unittest.main()
