#!/usr/bin/env python3
"""Minimal, dependency-free validator for WL-ADE proof manifests.

This validates a deliberately small JSON representation of the canonical
handoff/task model. It is not a task engine, approval service or database.
"""
from __future__ import annotations

import argparse
import json
import sys
from pathlib import Path
from typing import Any

LIFECYCLE_STAGES = {
    "Discovery and intake",
    "Requirements and scope",
    "Feasibility and research",
    "Product and technical design",
    "Portfolio and delivery planning",
    "Implementation",
    "Verification and validation",
    "Build and packaging",
    "Release and deployment",
    "Operations and support",
    "Maintenance and evolution",
    "Retirement and archival",
    "Feedback and learning",
}
WORK_ITEM_TYPES = {
    "goal", "requirement", "decision", "architecture", "milestone",
    "task", "risk", "approval", "test", "artifact", "evidence",
    "checkpoint", "incident", "feedback", "improvement",
}
WORK_STATUSES = {
    "Proposed", "Planned", "Ready", "In Progress", "Blocked",
    "Implemented", "Tested", "Verified", "Accepted", "Deferred",
    "Superseded",
}
APPROVAL_STATUSES = {"Pending", "Approved", "Rejected", "Expired", "Superseded"}
DEPENDENCY_TYPES = {"blocking", "interface", "evidence", "approval", "informational"}
ITEM_REQUIRED = ("id", "type", "title", "status", "owner", "scope", "acceptance_criteria")
HANDOFF_REQUIRED = (
    "id", "from_stage", "to_stage", "purpose", "inputs", "outputs",
    "acceptance_criteria", "dependencies", "risk_and_quality",
    "decisions_and_approvals", "evidence", "unresolved_items",
    "next_action", "recovery_point",
)
HANDOFF_LIST_FIELDS = (
    "inputs", "outputs", "acceptance_criteria", "dependencies",
    "risk_and_quality", "decisions_and_approvals", "evidence", "unresolved_items",
)


def _is_nonempty_string(value: Any) -> bool:
    return isinstance(value, str) and bool(value.strip())


def _check_string_list(value: Any, label: str, errors: list[str], *, nonempty: bool = False) -> None:
    if not isinstance(value, list):
        errors.append(f"{label}: expected a list")
        return
    if nonempty and not value:
        errors.append(f"{label}: must contain at least one item")
    for index, entry in enumerate(value):
        if not _is_nonempty_string(entry):
            errors.append(f"{label}[{index}]: expected a non-empty string")


def _check_required_strings(record: dict[str, Any], fields: tuple[str, ...], label: str, errors: list[str]) -> None:
    for field in fields:
        if field not in record:
            errors.append(f"{label}: missing required field '{field}'")
        elif not _is_nonempty_string(record[field]):
            errors.append(f"{label}.{field}: expected a non-empty string")


def _has_blocking_cycle(adjacency: dict[str, list[str]]) -> bool:
    visiting: set[str] = set()
    visited: set[str] = set()

    def visit(node: str) -> bool:
        if node in visiting:
            return True
        if node in visited:
            return False
        visiting.add(node)
        for successor in adjacency.get(node, []):
            if visit(successor):
                return True
        visiting.remove(node)
        visited.add(node)
        return False

    return any(visit(node) for node in adjacency if node not in visited)


def validate_manifest(manifest: Any) -> list[str]:
    errors: list[str] = []
    if not isinstance(manifest, dict):
        return ["root: expected a JSON object"]
    if type(manifest.get("schema_version")) is not int or manifest.get("schema_version") != 1:
        errors.append("schema_version: expected integer 1")

    raw_items = manifest.get("work_items")
    if not isinstance(raw_items, list):
        errors.append("work_items: expected a list")
        raw_items = []
    item_ids: set[str] = set()
    for index, item in enumerate(raw_items):
        label = f"work_items[{index}]"
        if not isinstance(item, dict):
            errors.append(f"{label}: expected an object")
            continue
        _check_required_strings(item, tuple(field for field in ITEM_REQUIRED if field != "acceptance_criteria"), label, errors)
        item_id = item.get("id")
        if _is_nonempty_string(item_id):
            if item_id in item_ids:
                errors.append(f"{label}.id: duplicate work-item ID '{item_id}'")
            item_ids.add(item_id)
        if not isinstance(item.get("type"), str) or item.get("type") not in WORK_ITEM_TYPES:
            errors.append(f"{label}.type: unsupported work-item type")
        if not isinstance(item.get("status"), str) or item.get("status") not in WORK_STATUSES:
            errors.append(f"{label}.status: unsupported work-item status")
        _check_string_list(item.get("acceptance_criteria"), f"{label}.acceptance_criteria", errors, nonempty=True)

    raw_dependencies = manifest.get("dependencies", [])
    if not isinstance(raw_dependencies, list):
        errors.append("dependencies: expected a list")
        raw_dependencies = []
    adjacency: dict[str, list[str]] = {}
    seen_edges: set[tuple[str, str, str]] = set()
    for index, edge in enumerate(raw_dependencies):
        label = f"dependencies[{index}]"
        if not isinstance(edge, dict):
            errors.append(f"{label}: expected an object")
            continue
        _check_required_strings(edge, ("from", "to", "relationship"), label, errors)
        source, target, relationship = edge.get("from"), edge.get("to"), edge.get("relationship")
        if not isinstance(relationship, str) or relationship not in DEPENDENCY_TYPES:
            errors.append(f"{label}.relationship: unsupported dependency type")
        if _is_nonempty_string(source) and source not in item_ids:
            errors.append(f"{label}.from: unknown work-item ID '{source}'")
        if _is_nonempty_string(target) and target not in item_ids:
            errors.append(f"{label}.to: unknown work-item ID '{target}'")
        if source == target and _is_nonempty_string(source):
            errors.append(f"{label}: self-dependency is not allowed")
        edge_key = (source, target, relationship)
        if all(_is_nonempty_string(part) for part in edge_key):
            if edge_key in seen_edges:
                errors.append(f"{label}: duplicate dependency edge")
            seen_edges.add(edge_key)
        if relationship == "blocking" and isinstance(source, str) and source in item_ids and isinstance(target, str) and target in item_ids:
            adjacency.setdefault(source, []).append(target)
    if _has_blocking_cycle(adjacency):
        errors.append("dependencies: blocking dependency cycle detected")

    raw_handoffs = manifest.get("handoffs", [])
    if not isinstance(raw_handoffs, list):
        errors.append("handoffs: expected a list")
        raw_handoffs = []
    handoff_ids: set[str] = set()
    for index, handoff in enumerate(raw_handoffs):
        label = f"handoffs[{index}]"
        if not isinstance(handoff, dict):
            errors.append(f"{label}: expected an object")
            continue
        _check_required_strings(handoff, tuple(field for field in HANDOFF_REQUIRED if field not in HANDOFF_LIST_FIELDS), label, errors)
        for field in HANDOFF_LIST_FIELDS:
            if field not in handoff:
                errors.append(f"{label}: missing required field '{field}'")
            elif field == "acceptance_criteria":
                _check_string_list(handoff[field], f"{label}.{field}", errors, nonempty=True)
            else:
                _check_string_list(handoff[field], f"{label}.{field}", errors)
        handoff_id = handoff.get("id")
        if _is_nonempty_string(handoff_id):
            if handoff_id in handoff_ids:
                errors.append(f"{label}.id: duplicate handoff ID '{handoff_id}'")
            handoff_ids.add(handoff_id)
        if not isinstance(handoff.get("from_stage"), str) or handoff.get("from_stage") not in LIFECYCLE_STAGES:
            errors.append(f"{label}.from_stage: unknown lifecycle stage")
        if not isinstance(handoff.get("to_stage"), str) or handoff.get("to_stage") not in LIFECYCLE_STAGES:
            errors.append(f"{label}.to_stage: unknown lifecycle stage")
        if handoff.get("from_stage") == handoff.get("to_stage"):
            errors.append(f"{label}: from_stage and to_stage must differ")

    raw_approvals = manifest.get("approvals", [])
    if not isinstance(raw_approvals, list):
        errors.append("approvals: expected a list")
        raw_approvals = []
    approval_ids: set[str] = set()
    for index, approval in enumerate(raw_approvals):
        label = f"approvals[{index}]"
        if not isinstance(approval, dict):
            errors.append(f"{label}: expected an object")
            continue
        _check_required_strings(approval, ("id", "action", "target", "scope", "status"), label, errors)
        approval_id = approval.get("id")
        if _is_nonempty_string(approval_id):
            if approval_id in approval_ids:
                errors.append(f"{label}.id: duplicate approval ID '{approval_id}'")
            approval_ids.add(approval_id)
        if not isinstance(approval.get("status"), str) or approval.get("status") not in APPROVAL_STATUSES:
            errors.append(f"{label}.status: unsupported approval status")
        if approval.get("status") == "Approved":
            for field in ("approver", "approved_at", "evidence"):
                if field not in approval or not _is_nonempty_string(approval[field]):
                    errors.append(f"{label}: Approved requires non-empty '{field}'")

    return errors


def main(argv: list[str] | None = None) -> int:
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("manifest", type=Path, help="path to a WL-ADE JSON manifest")
    args = parser.parse_args(argv)
    try:
        manifest = json.loads(args.manifest.read_text(encoding="utf-8"))
    except (OSError, json.JSONDecodeError) as exc:
        print(f"ERROR: cannot read manifest: {exc}", file=sys.stderr)
        return 2
    errors = validate_manifest(manifest)
    if errors:
        for error in errors:
            print(f"ERROR: {error}")
        print(f"INVALID: {len(errors)} issue(s)")
        return 1
    print("VALID: manifest satisfies WL-ADE proof schema v1")
    return 0


if __name__ == "__main__":
    raise SystemExit(main())
