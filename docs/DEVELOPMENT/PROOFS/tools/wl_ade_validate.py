#!/usr/bin/env python3
"""Dependency-free validator for isolated WL-ADE proof records.

This is proof tooling only. It is not the production WLDM execution engine.
"""
from __future__ import annotations

import argparse
import json
import sys
from pathlib import Path
from typing import Any

ROOT_TEXT_FIELDS = ("schema_version",)
ROOT_ARRAY_FIELDS = ("handoffs", "tasks", "dependencies")
HANDOFF_TEXT_FIELDS = (
    "id", "from_stage", "to_stage", "purpose",
    "entry_criteria", "exit_criteria", "next_action", "recovery_point",
)
HANDOFF_ARRAY_FIELDS = (
    "inputs", "outputs", "dependencies", "risks",
    "decisions_approvals", "evidence", "unresolved_items",
)
TASK_TEXT_FIELDS = ("id", "milestone_id", "title", "status")
TASK_ARRAY_FIELDS = ("requirement_refs",)
EDGE_TEXT_FIELDS = ("id", "predecessor_id", "successor_id", "relationship")
TASK_STATUSES = {
    "Proposed", "Planned", "Ready", "In Progress", "Blocked",
    "Implemented", "Tested", "Verified", "Accepted", "Deferred", "Superseded",
}
DEPENDENCY_RELATIONSHIPS = {
    "blocking", "interface", "evidence", "approval", "informational",
}


def _check_text_fields(
    record: Any, fields: tuple[str, ...], label: str, errors: list[str]
) -> None:
    if not isinstance(record, dict):
        errors.append(f"{label}: expected an object")
        return
    for field in fields:
        value = record.get(field)
        if not isinstance(value, str) or not value.strip():
            errors.append(f"{label}: '{field}' must be a non-empty string")


def _check_string_arrays(
    record: Any, fields: tuple[str, ...], label: str, errors: list[str]
) -> None:
    if not isinstance(record, dict):
        return
    for field in fields:
        if field not in record:
            errors.append(f"{label}: missing required array '{field}'")
            continue
        value = record[field]
        if not isinstance(value, list):
            errors.append(f"{label}: '{field}' must be an array")
            continue
        for item_index, item in enumerate(value):
            if not isinstance(item, str) or not item.strip():
                errors.append(
                    f"{label}: '{field}[{item_index}]' must be a non-empty string"
                )


def _unique_id(
    record: Any, field: str, seen: set[str], label: str, errors: list[str]
) -> None:
    if not isinstance(record, dict):
        return
    value = record.get(field)
    if not isinstance(value, str) or not value.strip():
        return
    if value in seen:
        errors.append(f"{label}: duplicate {field} '{value}'")
    seen.add(value)


def validate(document: Any) -> list[str]:
    """Return all detected schema, identity, dependency and cycle errors."""
    errors: list[str] = []
    if not isinstance(document, dict):
        return ["document: expected a JSON object"]

    if "schema_version" not in document:
        errors.append("document: missing required field 'schema_version'")
    elif type(document["schema_version"]) is not int or document["schema_version"] != 1:
        errors.append("document: schema_version must be integer 1")

    for field in ROOT_ARRAY_FIELDS:
        if field not in document:
            errors.append(f"document: missing required array '{field}'")
        elif not isinstance(document[field], list):
            errors.append(f"document: '{field}' must be an array")
    if errors:
        return errors

    handoff_ids: set[str] = set()
    for index, record in enumerate(document["handoffs"]):
        label = f"handoffs[{index}]"
        _check_text_fields(record, HANDOFF_TEXT_FIELDS, label, errors)
        _check_string_arrays(record, HANDOFF_ARRAY_FIELDS, label, errors)
        _unique_id(record, "id", handoff_ids, label, errors)

    task_ids: set[str] = set()
    for index, record in enumerate(document["tasks"]):
        label = f"tasks[{index}]"
        _check_text_fields(record, TASK_TEXT_FIELDS, label, errors)
        _check_string_arrays(record, TASK_ARRAY_FIELDS, label, errors)
        _unique_id(record, "id", task_ids, label, errors)
        if isinstance(record, dict):
            status = record.get("status")
            if isinstance(status, str) and status not in TASK_STATUSES:
                errors.append(f"{label}: unsupported task status '{status}'")

    edge_ids: set[str] = set()
    graph: dict[str, list[str]] = {task_id: [] for task_id in task_ids}
    for index, edge in enumerate(document["dependencies"]):
        label = f"dependencies[{index}]"
        _check_text_fields(edge, EDGE_TEXT_FIELDS, label, errors)
        _unique_id(edge, "id", edge_ids, label, errors)
        if not isinstance(edge, dict):
            continue

        predecessor = edge.get("predecessor_id")
        successor = edge.get("successor_id")
        relationship = edge.get("relationship")

        if isinstance(relationship, str) and relationship not in DEPENDENCY_RELATIONSHIPS:
            errors.append(f"{label}: unsupported relationship '{relationship}'")
        if isinstance(predecessor, str) and predecessor not in task_ids:
            errors.append(f"{label}: unknown predecessor task '{predecessor}'")
        if isinstance(successor, str) and successor not in task_ids:
            errors.append(f"{label}: unknown successor task '{successor}'")
        if (
            relationship == "blocking"
            and isinstance(predecessor, str) and predecessor in task_ids
            and isinstance(successor, str) and successor in task_ids
        ):
            graph[predecessor].append(successor)

    visiting: set[str] = set()
    visited: set[str] = set()

    def visit(node: str) -> None:
        if node in visiting:
            errors.append(f"dependencies: blocking cycle detected at task '{node}'")
            return
        if node in visited:
            return
        visiting.add(node)
        for neighbour in graph[node]:
            visit(neighbour)
        visiting.remove(node)
        visited.add(node)

    for task_id in graph:
        if task_id not in visited:
            visit(task_id)
    return errors


def main(argv: list[str] | None = None) -> int:
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("record", type=Path, help="Path to a WL-ADE proof JSON record")
    args = parser.parse_args(argv)
    try:
        document = json.loads(args.record.read_text(encoding="utf-8"))
    except (OSError, json.JSONDecodeError) as exc:
        print(f"ERROR: {exc}", file=sys.stderr)
        return 2
    errors = validate(document)
    if errors:
        for error in errors:
            print(f"FAIL: {error}")
        return 1
    print("PASS: WL-ADE handoff schema and dependency graph are valid")
    return 0


if __name__ == "__main__":
    raise SystemExit(main())
