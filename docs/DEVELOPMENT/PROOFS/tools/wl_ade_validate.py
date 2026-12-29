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

ROOT_FIELDS = ("schema_version", "handoffs", "tasks", "dependencies")
HANDOFF_FIELDS = (
    "id", "from_stage", "to_stage", "purpose", "inputs", "outputs",
    "entry_criteria", "exit_criteria", "dependencies", "risks",
    "decisions_approvals", "evidence", "unresolved_items",
    "next_action", "recovery_point",
)
TASK_FIELDS = ("id", "milestone_id", "title", "requirement_refs", "status")
EDGE_FIELDS = ("id", "predecessor_id", "successor_id", "relationship")

def _nonempty(value: Any) -> bool:
    if value is None:
        return False
    if isinstance(value, str):
        return bool(value.strip())
    if isinstance(value, (list, dict)):
        return bool(value)
    return True

def _check_fields(record: Any, fields: tuple[str, ...], label: str, errors: list[str]) -> None:
    if not isinstance(record, dict):
        errors.append(f"{label}: expected an object")
        return
    for field in fields:
        if field not in record or not _nonempty(record[field]):
            errors.append(f"{label}: missing or empty required field '{field}'")

def validate(document: Any) -> list[str]:
    """Return all detected schema, identity, dependency and cycle errors."""
    errors: list[str] = []
    if not isinstance(document, dict):
        return ["document: expected a JSON object"]
    _check_fields(document, ROOT_FIELDS, "document", errors)
    if errors:
        return errors
    if document["schema_version"] != 1:
        errors.append("document: schema_version must be 1")
    for key in ("handoffs", "tasks", "dependencies"):
        if not isinstance(document[key], list):
            errors.append(f"document: '{key}' must be an array")
    if errors:
        return errors

    handoff_ids: set[str] = set()
    for index, record in enumerate(document["handoffs"]):
        label = f"handoffs[{index}]"
        _check_fields(record, HANDOFF_FIELDS, label, errors)
        if isinstance(record, dict) and _nonempty(record.get("id")):
            identifier = str(record["id"])
            if identifier in handoff_ids:
                errors.append(f"{label}: duplicate handoff id '{identifier}'")
            handoff_ids.add(identifier)
        if isinstance(record, dict):
            for field in ("inputs", "outputs", "dependencies", "risks",
                          "decisions_approvals", "evidence", "unresolved_items"):
                if field in record and not isinstance(record[field], list):
                    errors.append(f"{label}: '{field}' must be an array")

    task_ids: set[str] = set()
    for index, record in enumerate(document["tasks"]):
        label = f"tasks[{index}]"
        _check_fields(record, TASK_FIELDS, label, errors)
        if isinstance(record, dict) and _nonempty(record.get("id")):
            identifier = str(record["id"])
            if identifier in task_ids:
                errors.append(f"{label}: duplicate task id '{identifier}'")
            task_ids.add(identifier)
        if isinstance(record, dict) and "requirement_refs" in record:
            if not isinstance(record["requirement_refs"], list):
                errors.append(f"{label}: 'requirement_refs' must be an array")

    edge_ids: set[str] = set()
    graph: dict[str, list[str]] = {task_id: [] for task_id in task_ids}
    for index, edge in enumerate(document["dependencies"]):
        label = f"dependencies[{index}]"
        _check_fields(edge, EDGE_FIELDS, label, errors)
        if not isinstance(edge, dict):
            continue
        edge_id = edge.get("id")
        if _nonempty(edge_id):
            edge_id = str(edge_id)
            if edge_id in edge_ids:
                errors.append(f"{label}: duplicate dependency id '{edge_id}'")
            edge_ids.add(edge_id)
        predecessor, successor = edge.get("predecessor_id"), edge.get("successor_id")
        if _nonempty(predecessor) and str(predecessor) not in task_ids:
            errors.append(f"{label}: unknown predecessor task '{predecessor}'")
        if _nonempty(successor) and str(successor) not in task_ids:
            errors.append(f"{label}: unknown successor task '{successor}'")
        if (edge.get("relationship") == "blocks" and _nonempty(predecessor)
                and _nonempty(successor) and str(predecessor) in task_ids
                and str(successor) in task_ids):
            graph[str(predecessor)].append(str(successor))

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
