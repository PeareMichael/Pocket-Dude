"""Small, dependency-free canonical execution-state store for WLDS-G1.

The JSON document is the shared state source read by all WLCC workflows.
Transitions are explicit and append an auditable event to the same record.
"""
from __future__ import annotations

import json
import os
import tempfile
from copy import deepcopy
from pathlib import Path
from typing import Any

STATUSES = {
    "Proposed", "Planned", "Ready", "In Progress", "Implemented",
    "Tested", "Verified", "Accepted", "Blocked", "Deferred", "Superseded",
}

TRANSITIONS = {
    "Proposed": {"Planned", "Deferred", "Superseded"},
    "Planned": {"Ready", "Deferred", "Superseded"},
    "Ready": {"In Progress", "Blocked", "Deferred", "Superseded"},
    "In Progress": {"Implemented", "Blocked", "Deferred", "Superseded"},
    "Implemented": {"Tested", "Blocked", "Superseded"},
    "Tested": {"Verified", "In Progress", "Blocked", "Superseded"},
    "Verified": {"Accepted", "In Progress", "Superseded"},
    "Blocked": {"In Progress", "Deferred", "Superseded"},
    "Deferred": {"Planned", "Superseded"},
    "Accepted": set(),
    "Superseded": set(),
}


class StateError(ValueError):
    """Raised when canonical state is invalid or a transition is unsafe."""


def validate_state(state: dict[str, Any]) -> None:
    if state.get("schema_version") != 1:
        raise StateError("unsupported or missing schema_version")
    if not isinstance(state.get("project_id"), str) or not state["project_id"].strip():
        raise StateError("project_id is required")
    if not isinstance(state.get("tasks"), list):
        raise StateError("tasks must be a list")
    if not isinstance(state.get("events"), list):
        raise StateError("events must be a list")
    ids = set()
    for task in state["tasks"]:
        if not isinstance(task, dict):
            raise StateError("each task must be an object")
        task_id = task.get("task_id")
        if not isinstance(task_id, str) or not task_id.strip() or task_id in ids:
            raise StateError("task IDs must be non-empty and unique")
        ids.add(task_id)
        if task.get("status") not in STATUSES:
            raise StateError(f"invalid task status for {task_id}")
        if not isinstance(task.get("title"), str) or not task["title"].strip():
            raise StateError(f"title is required for {task_id}")


def transition(
    state: dict[str, Any],
    task_id: str,
    new_status: str,
    *,
    reason: str,
    evidence: str | None = None,
    approval_id: str | None = None,
) -> dict[str, Any]:
    """Return a transitioned copy; the caller decides when to persist it."""
    validate_state(state)
    if not isinstance(reason, str) or not reason.strip():
        raise StateError("a non-empty transition reason is required")
    if new_status not in STATUSES:
        raise StateError(f"unknown status: {new_status}")

    updated = deepcopy(state)
    task = next((item for item in updated["tasks"] if item["task_id"] == task_id), None)
    if task is None:
        raise StateError(f"unknown task: {task_id}")
    old_status = task["status"]
    if new_status not in TRANSITIONS.get(old_status, set()):
        raise StateError(f"transition not allowed: {old_status} -> {new_status}")

    # Enforce the same dependency and approval rules used by WLCC readiness.
    if new_status in {"In Progress", "Implemented", "Tested", "Verified", "Accepted"}:
        graph = validate_dependency_graph(updated)
        by_id = {item["task_id"]: item for item in updated["tasks"]}
        blockers = [
            predecessor for predecessor in graph[task_id]
            if by_id[predecessor]["status"] not in {"Implemented", "Tested", "Verified", "Accepted"}
        ]
        if task.get("approval_required", False) and not (approval_id or task.get("approval_id")):
            blockers.append("approval")
        if blockers:
            raise StateError(
                f"task {task_id} is blocked by unmet dependencies/approval: {', '.join(blockers)}"
            )

    if new_status in {"Tested", "Verified"} and not (evidence and evidence.strip()):
        raise StateError(f"{new_status} requires evidence")
    if new_status == "Accepted" and not (approval_id and approval_id.strip()):
        raise StateError("Accepted requires an explicit approval_id")

    task["status"] = new_status
    task["last_reason"] = reason.strip()
    if evidence:
        task["last_evidence"] = evidence.strip()
    if approval_id:
        task["approval_id"] = approval_id.strip()
    updated["events"].append({
        "event_id": f"EV-{len(updated['events']) + 1:04d}",
        "task_id": task_id,
        "from": old_status,
        "to": new_status,
        "reason": reason.strip(),
        "evidence": evidence,
        "approval_id": approval_id,
    })
    validate_state(updated)
    return updated



def validate_dependency_graph(state: dict[str, Any]) -> dict[str, list[str]]:
    """Validate the complete dependency graph and return task -> predecessor IDs.

    Edges are stored on the dependent task as its `dependencies` list.
    Reject malformed, duplicate, self, unknown and cyclic references before
    any readiness decision is made.
    """
    validate_state(state)
    by_id = {task["task_id"]: task for task in state["tasks"]}
    graph: dict[str, list[str]] = {}
    for task in state["tasks"]:
        task_id = task["task_id"]
        dependencies = task.get("dependencies", [])
        if not isinstance(dependencies, list) or any(
            not isinstance(dep, str) or not dep.strip() for dep in dependencies
        ):
            raise StateError(f"dependencies must be non-empty task ID strings for {task_id}")
        if len(dependencies) != len(set(dependencies)):
            raise StateError(f"duplicate dependency for {task_id}")
        if task_id in dependencies:
            raise StateError(f"task cannot depend on itself: {task_id}")
        unknown = [dep for dep in dependencies if dep not in by_id]
        if unknown:
            raise StateError(
                f"unknown dependencies for {task_id}: {', '.join(unknown)}"
            )
        graph[task_id] = dependencies

    # Three-colour DFS detects cycles across the whole graph, including cycles
    # in tasks that are not currently Planned/Ready.
    visiting: set[str] = set()
    visited: set[str] = set()
    stack: list[str] = []

    def visit(task_id: str) -> None:
        if task_id in visited:
            return
        if task_id in visiting:
            cycle_start = stack.index(task_id)
            cycle = stack[cycle_start:] + [task_id]
            raise StateError(f"dependency cycle detected: {' -> '.join(cycle)}")
        visiting.add(task_id)
        stack.append(task_id)
        for predecessor in graph[task_id]:
            visit(predecessor)
        stack.pop()
        visiting.remove(task_id)
        visited.add(task_id)

    for task_id in graph:
        visit(task_id)
    return graph


def dependency_readiness(state: dict[str, Any]) -> list[dict[str, Any]]:
    """Return readiness for every task after validating the entire dependency graph.

    A blocking dependency is satisfied only when its task is Implemented,
    Tested, Verified or Accepted. Approval-gated tasks require approval_id.
    """
    graph = validate_dependency_graph(state)
    by_id = {task["task_id"]: task for task in state["tasks"]}
    results = []
    for task in state["tasks"]:
        task_id = task["task_id"]
        blockers = [
            dep for dep in graph[task_id]
            if by_id[dep]["status"] not in {"Implemented", "Tested", "Verified", "Accepted"}
        ]
        if task.get("approval_required", False) and not task.get("approval_id"):
            blockers.append("approval")
        status_ready = task["status"] in {"Planned", "Ready"}
        results.append({
            "task_id": task_id,
            "ready": status_ready and not blockers,
            "blockers": blockers,
            "status": task["status"],
        })
    return results

def select_next_task(state: dict[str, Any]) -> dict[str, Any] | None:
    """Select the first insertion-ordered task that is planned/ready and unblocked."""
    readiness = {item["task_id"]: item for item in dependency_readiness(state)}
    for task in state["tasks"]:
        result = readiness[task["task_id"]]
        if result["ready"]:
            return {"task_id": task["task_id"], "title": task["title"]}
    return None


def load_state(path: str | Path) -> dict[str, Any]:
    with Path(path).open(encoding="utf-8") as stream:
        state = json.load(stream)
    validate_dependency_graph(state)
    return state


def save_state(path: str | Path, state: dict[str, Any]) -> None:
    """Atomically replace one JSON state file after validating its full graph."""
    validate_dependency_graph(state)
    destination = Path(path)
    destination.parent.mkdir(parents=True, exist_ok=True)
    fd, temporary = tempfile.mkstemp(prefix=f".{destination.name}.", dir=destination.parent)
    try:
        with os.fdopen(fd, "w", encoding="utf-8") as stream:
            json.dump(state, stream, indent=2, ensure_ascii=False)
            stream.write("\n")
            stream.flush()
            os.fsync(stream.fileno())
        os.replace(temporary, destination)
    except Exception:
        try:
            os.unlink(temporary)
        except FileNotFoundError:
            pass
        raise
