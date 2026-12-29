import copy
import unittest

from validate_state import validate_manifest


def valid_manifest():
    return {
        "schema_version": 1,
        "work_items": [
            {"id": "REQ-001", "type": "requirement", "title": "Proof requirement", "status": "Planned", "owner": "Product", "scope": "Docs only", "acceptance_criteria": ["Traceable"]},
            {"id": "TASK-000", "type": "task", "title": "Repository write proof", "status": "Verified", "owner": "WLDM", "scope": "Docs only", "acceptance_criteria": ["Read back"]},
            {"id": "TASK-001", "type": "task", "title": "Proof task", "status": "Ready", "owner": "WLDM", "scope": "Docs only", "acceptance_criteria": ["Link requirement"]},
        ],
        "dependencies": [{"from": "TASK-000", "to": "TASK-001", "relationship": "blocking"}],
        "handoffs": [{
            "id": "HANDOFF-001", "from_stage": "Requirements and scope", "to_stage": "Portfolio and delivery planning",
            "purpose": "Move a bounded proof requirement into planning", "inputs": ["REQ-001"], "outputs": ["TASK-001"],
            "acceptance_criteria": ["Task is scoped"], "dependencies": ["TASK-000"], "risk_and_quality": [],
            "decisions_and_approvals": [], "evidence": ["commit:abc123"], "unresolved_items": [],
            "next_action": "Review the proof task", "recovery_point": "commit:abc123"
        }],
        "approvals": [{"id": "APP-001", "action": "Publish a release", "target": "Public channel", "scope": "No release", "status": "Pending"}],
    }


class ValidatorTests(unittest.TestCase):
    def test_valid_manifest(self):
        self.assertEqual(validate_manifest(valid_manifest()), [])

    def test_missing_required_handoff_field_is_detected(self):
        manifest = valid_manifest()
        del manifest["handoffs"][0]["recovery_point"]
        errors = validate_manifest(manifest)
        self.assertTrue(any("missing required field 'recovery_point'" in error for error in errors))

    def test_orphan_dependency_is_detected(self):
        manifest = valid_manifest()
        manifest["dependencies"][0]["to"] = "TASK-DOES-NOT-EXIST"
        errors = validate_manifest(manifest)
        self.assertTrue(any("unknown work-item ID 'TASK-DOES-NOT-EXIST'" in error for error in errors))

    def test_duplicate_work_item_id_is_detected(self):
        manifest = valid_manifest()
        manifest["work_items"].append(copy.deepcopy(manifest["work_items"][0]))
        errors = validate_manifest(manifest)
        self.assertTrue(any("duplicate work-item ID 'REQ-001'" in error for error in errors))

    def test_blocking_cycle_is_detected(self):
        manifest = valid_manifest()
        manifest["dependencies"].append({"from": "TASK-001", "to": "TASK-000", "relationship": "blocking"})
        errors = validate_manifest(manifest)
        self.assertTrue(any("blocking dependency cycle detected" in error for error in errors))

    def test_malformed_dependency_types_are_reported_without_crashing(self):
        manifest = valid_manifest()
        manifest["dependencies"][0]["from"] = ["not", "an", "id"]
        manifest["dependencies"][0]["relationship"] = ["blocking"]
        errors = validate_manifest(manifest)
        self.assertTrue(any("dependencies[0].from: expected a non-empty string" in error for error in errors))
        self.assertTrue(any("dependencies[0].relationship: expected a non-empty string" in error for error in errors))

    def test_approved_action_requires_explicit_evidence(self):
        manifest = valid_manifest()
        manifest["approvals"][0]["status"] = "Approved"
        errors = validate_manifest(manifest)
        self.assertTrue(any("Approved requires non-empty 'approver'" in error for error in errors))
        self.assertTrue(any("Approved requires non-empty 'approved_at'" in error for error in errors))
        self.assertTrue(any("Approved requires non-empty 'evidence'" in error for error in errors))


if __name__ == "__main__":
    unittest.main()
