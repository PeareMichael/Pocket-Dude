"""Tests for the WL-ADE proof state-transition and approval-binding validator."""
import unittest
from pathlib import Path
import sys

sys.path.insert(0, str(Path(__file__).parents[1] / "tools"))
from wl_ade_state import validate_transition


class StateTransitionTests(unittest.TestCase):
    def task(self, status="Planned", protected_action=None):
        item = {"id": "task-doc-proof", "status": status}
        if protected_action is not None:
            item["protected_action"] = protected_action
        return item

    def test_planned_to_ready_is_allowed(self):
        self.assertEqual(validate_transition(self.task(), "Ready"), [])

    def test_illegal_status_jump_is_rejected(self):
        errors = validate_transition(self.task(), "Accepted")
        self.assertTrue(any("not allowed" in error for error in errors))

    def test_blocked_task_can_resume_after_dependency_clears(self):
        self.assertEqual(validate_transition(self.task("Blocked"), "In Progress"), [])

    def test_approved_action_must_match_exact_scope(self):
        protected = {
            "approval_id": "approval-release",
            "action": "publish-release",
            "target": "release-candidate-a",
        }
        approvals = [{
            "id": "approval-release",
            "action": "publish-release",
            "target": "release-candidate-a",
            "status": "Approved",
        }]
        self.assertEqual(
            validate_transition(self.task("Ready", protected_action=protected), "In Progress", approvals),
            [],
        )

    def test_pending_approval_blocks_protected_execution(self):
        protected = {
            "approval_id": "approval-release",
            "action": "publish-release",
            "target": "release-candidate-a",
        }
        approvals = [{
            "id": "approval-release",
            "action": "publish-release",
            "target": "release-candidate-a",
            "status": "Pending",
        }]
        errors = validate_transition(
            self.task("Ready", protected_action=protected), "In Progress", approvals
        )
        self.assertTrue(any("not Approved" in error for error in errors))

    def test_missing_approval_blocks_protected_execution(self):
        protected = {
            "approval_id": "approval-release",
            "action": "publish-release",
            "target": "release-candidate-a",
        }
        errors = validate_transition(
            self.task("Ready", protected_action=protected), "In Progress", []
        )
        self.assertTrue(any("was not found" in error for error in errors))

    def test_wrong_action_or_target_does_not_authorise(self):
        protected = {
            "approval_id": "approval-release",
            "action": "publish-release",
            "target": "release-candidate-a",
        }
        approvals = [{
            "id": "approval-release",
            "action": "publish-release",
            "target": "release-candidate-b",
            "status": "Approved",
        }]
        errors = validate_transition(
            self.task("Ready", protected_action=protected), "In Progress", approvals
        )
        self.assertTrue(any("does not match" in error for error in errors))

    def test_accepted_task_is_terminal(self):
        errors = validate_transition(self.task("Accepted"), "In Progress")
        self.assertTrue(any("not allowed" in error for error in errors))


if __name__ == "__main__":
    unittest.main()
