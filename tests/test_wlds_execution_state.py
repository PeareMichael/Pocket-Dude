"""Tests for the shared WLDS-G1 structured execution-state engine."""
from copy import deepcopy
from pathlib import Path
import tempfile
import unittest

from worldlab.wlds_execution_state import (
    StateError, dependency_readiness, load_state, save_state,
    select_next_task, transition, validate_dependency_graph,
)

ROOT = Path(__file__).resolve().parents[1]
SEED = ROOT / "worldlab" / "execution_state.json"


class ExecutionStateTests(unittest.TestCase):
    def setUp(self):
        self.state = load_state(SEED)
        # Deterministic fixture independent of the seed's latest recorded status.
        self.state["tasks"][0]["status"] = "In Progress"
        self.state["events"] = []

    def test_valid_lifecycle_transitions_are_recorded(self):
        state = transition(self.state, "WLDS-OPS-STATE-001", "Implemented",
                           reason="Implementation committed")
        state = transition(state, "WLDS-OPS-STATE-001", "Tested",
                           reason="Automated tests executed", evidence="CI run passed")
        state = transition(state, "WLDS-OPS-STATE-001", "Verified",
                           reason="Acceptance criteria reviewed", evidence="Read-back evidence")
        self.assertEqual(state["tasks"][0]["status"], "Verified")
        self.assertEqual([event["to"] for event in state["events"]],
                         ["Implemented", "Tested", "Verified"])

    def test_blocked_transition_can_resume(self):
        blocked = transition(self.state, "WLDS-OPS-STATE-001", "Blocked",
                             reason="Dependency unavailable")
        resumed = transition(blocked, "WLDS-OPS-STATE-001", "In Progress",
                             reason="Dependency restored; retry authorised")
        self.assertEqual(resumed["tasks"][0]["status"], "In Progress")
        self.assertEqual([event["to"] for event in resumed["events"]],
                         ["Blocked", "In Progress"])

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
            transition(self.state, "MISSING", "In Progress", reason="Unknown task")

    def test_accepted_requires_explicit_approval(self):
        verified = deepcopy(self.state)
        verified["tasks"][0]["status"] = "Verified"
        with self.assertRaises(StateError):
            transition(verified, "WLDS-OPS-STATE-001", "Accepted",
                       reason="No owner approval")
        accepted = transition(verified, "WLDS-OPS-STATE-001", "Accepted",
                              reason="Owner accepted bounded task",
                              approval_id="OWNER-APPROVAL-001")
        self.assertEqual(accepted["tasks"][0]["approval_id"], "OWNER-APPROVAL-001")

    def test_dependency_transition_is_blocked_until_predecessor_completes(self):
        self.state["tasks"] = [
            {"task_id": "A", "title": "Predecessor", "status": "Ready",
             "dependencies": [], "approval_required": False},
            {"task_id": "B", "title": "Successor", "status": "Ready",
             "dependencies": ["A"], "approval_required": False},
        ]
        with self.assertRaisesRegex(StateError, "A"):
            transition(self.state, "B", "In Progress", reason="Start successor")
        completed = transition(self.state, "A", "In Progress", reason="Start predecessor")
        completed = transition(completed, "A", "Implemented", reason="Complete predecessor")
        started = transition(completed, "B", "In Progress", reason="Dependency satisfied")
        self.assertEqual(started["tasks"][1]["status"], "In Progress")

    def test_approval_gated_task_cannot_start_without_approval(self):
        self.state["tasks"] = [
            {"task_id": "A", "title": "Approval-gated task", "status": "Ready",
             "dependencies": [], "approval_required": True},
        ]
        with self.assertRaisesRegex(StateError, "approval"):
            transition(self.state, "A", "In Progress", reason="Start without approval")
        approved = transition(self.state, "A", "In Progress", reason="Start with approval",
                              approval_id="OWNER-APPROVAL-002")
        self.assertEqual(approved["tasks"][0]["status"], "In Progress")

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
            {"task_id": "A", "title": "Predecessor", "status": "Ready",
             "dependencies": [], "approval_required": False},
            {"task_id": "B", "title": "Successor", "status": "Ready",
             "dependencies": ["A"], "approval_required": False},
        ]
        readiness = dependency_readiness(self.state)
        self.assertFalse(readiness[1]["ready"])
        self.assertEqual(readiness[1]["blockers"], ["A"])
        self.assertEqual(select_next_task(self.state)["task_id"], "A")

    def test_dependency_resolution_unlocks_successor(self):
        self.state["tasks"] = [
            {"task_id": "A", "title": "Predecessor", "status": "In Progress",
             "dependencies": [], "approval_required": False},
            {"task_id": "B", "title": "Successor", "status": "Ready",
             "dependencies": ["A"], "approval_required": False},
        ]
        self.assertFalse(dependency_readiness(self.state)[1]["ready"])
        resolved = transition(self.state, "A", "Implemented",
                              reason="Predecessor completed")
        readiness = dependency_readiness(resolved)
        self.assertTrue(readiness[1]["ready"])
        self.assertEqual(select_next_task(resolved)["task_id"], "B")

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

    def test_valid_dependency_chain_passes_graph_integrity(self):
        self.state["tasks"] = [
            {"task_id": "A", "title": "Foundation", "status": "Implemented"},
            {"task_id": "B", "title": "Middle", "status": "Ready",
             "dependencies": ["A"]},
            {"task_id": "C", "title": "Top", "status": "Ready",
             "dependencies": ["B"]},
        ]
        graph = validate_dependency_graph(self.state)
        self.assertEqual(graph, {"A": [], "B": ["A"], "C": ["B"]})
        readiness = dependency_readiness(self.state)
        self.assertTrue(readiness[1]["ready"])
        self.assertFalse(readiness[2]["ready"])
        self.assertEqual(select_next_task(self.state)["task_id"], "B")

    def test_circular_dependency_is_rejected_with_cycle_path(self):
        self.state["tasks"] = [
            {"task_id": "A", "title": "Task A", "status": "Ready",
             "dependencies": ["C"]},
            {"task_id": "B", "title": "Task B", "status": "Ready",
             "dependencies": ["A"]},
            {"task_id": "C", "title": "Task C", "status": "Ready",
             "dependencies": ["B"]},
        ]
        with self.assertRaisesRegex(StateError, "dependency cycle detected"):
            dependency_readiness(self.state)

    def test_invalid_dependency_references_are_rejected(self):
        base = [
            {"task_id": "A", "title": "Task A", "status": "Ready"},
            {"task_id": "B", "title": "Task B", "status": "Ready"},
        ]
        for invalid in (["MISSING"], ["A", "A"], ["B"], [""], [None], "A"):
            with self.subTest(invalid=invalid):
                self.state["tasks"] = deepcopy(base)
                self.state["tasks"][1]["dependencies"] = invalid
                with self.assertRaises(StateError):
                    validate_dependency_graph(self.state)

    def test_cycle_is_rejected_even_when_tasks_are_not_selectable(self):
        self.state["tasks"] = [
            {"task_id": "A", "title": "Task A", "status": "Accepted",
             "dependencies": ["B"]},
            {"task_id": "B", "title": "Task B", "status": "Deferred",
             "dependencies": ["A"]},
        ]
        with self.assertRaisesRegex(StateError, "dependency cycle detected"):
            select_next_task(self.state)

    def test_load_rejects_invalid_dependency_graph(self):
        with tempfile.TemporaryDirectory() as directory:
            path = Path(directory) / "state.json"
            invalid = deepcopy(self.state)
            invalid["tasks"] = [
                {"task_id": "A", "title": "Task A", "status": "Ready", "dependencies": ["B"]},
                {"task_id": "B", "title": "Task B", "status": "Ready", "dependencies": ["A"]},
            ]
            path.write_text(__import__("json").dumps(invalid), encoding="utf-8")
            with self.assertRaisesRegex(StateError, "dependency cycle detected"):
                load_state(path)

    def test_save_rejects_invalid_dependency_graph_without_overwriting_state(self):
        with tempfile.TemporaryDirectory() as directory:
            path = Path(directory) / "state.json"
            save_state(path, self.state)
            known_good = path.read_bytes()
            invalid = deepcopy(self.state)
            invalid["tasks"] = [
                {"task_id": "A", "title": "Task A", "status": "Ready", "dependencies": ["MISSING"]},
            ]
            with self.assertRaisesRegex(StateError, "unknown dependencies"):
                save_state(path, invalid)
            self.assertEqual(path.read_bytes(), known_good)
            self.assertEqual(load_state(path), self.state)

    def test_atomic_save_load_recovery_preserves_known_good_state(self):
        with tempfile.TemporaryDirectory() as directory:
            path = Path(directory) / "state.json"
            save_state(path, self.state)
            known_good = path.read_bytes()
            path.write_text('{"schema_version":999,"project_id":"bad","tasks":[],"events":[]}',
                            encoding="utf-8")
            with self.assertRaises(StateError):
                load_state(path)
            path.write_bytes(known_good)
            self.assertEqual(load_state(path), self.state)


if __name__ == "__main__":
    unittest.main()
