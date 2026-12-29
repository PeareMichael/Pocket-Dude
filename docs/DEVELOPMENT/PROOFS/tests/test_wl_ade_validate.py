"""Unit tests for the isolated WL-ADE proof validator."""
import copy
import json
import unittest
from pathlib import Path
import sys
sys.path.insert(0, str(Path(__file__).parents[1] / "tools"))
from wl_ade_validate import validate

FIXTURE = (Path(__file__).parents[1] / "fixtures" / "WL_ADE_VALIDATION_SAMPLE.json")

class ValidatorTests(unittest.TestCase):
    def setUp(self):
        self.document = json.loads(FIXTURE.read_text(encoding="utf-8"))

    def test_valid_handoff_and_dependency_graph(self):
        self.assertEqual(validate(self.document), [])

    def test_missing_handoff_field_is_rejected(self):
        document = copy.deepcopy(self.document)
        del document["handoffs"][0]["next_action"]
        self.assertTrue(any("next_action" in error for error in validate(document)))

    def test_orphan_dependency_endpoint_is_rejected(self):
        document = copy.deepcopy(self.document)
        document["dependencies"] = [{
            "id": "DEP-001", "predecessor_id": "TASK-DOES-NOT-EXIST",
            "successor_id": "TASK-WLADE-SAMPLE-001", "relationship": "blocks"
        }]
        self.assertTrue(any("unknown predecessor" in error for error in validate(document)))

    def test_duplicate_task_id_is_rejected(self):
        document = copy.deepcopy(self.document)
        document["tasks"].append(copy.deepcopy(document["tasks"][0]))
        self.assertTrue(any("duplicate task id" in error for error in validate(document)))

    def test_blocking_dependency_cycle_is_rejected(self):
        document = copy.deepcopy(self.document)
        document["tasks"].append({
            "id": "TASK-WLADE-SAMPLE-002", "milestone_id": "WL-0.15",
            "title": "Second sample task", "requirement_refs": ["REQ-WLADE-SAMPLE-001"],
            "status": "Planned"
        })
        document["dependencies"] = [
            {"id": "DEP-001", "predecessor_id": "TASK-WLADE-SAMPLE-001",
             "successor_id": "TASK-WLADE-SAMPLE-002", "relationship": "blocks"},
            {"id": "DEP-002", "predecessor_id": "TASK-WLADE-SAMPLE-002",
             "successor_id": "TASK-WLADE-SAMPLE-001", "relationship": "blocks"}
        ]
        self.assertTrue(any("blocking cycle" in error for error in validate(document)))

if __name__ == "__main__":
    unittest.main()
