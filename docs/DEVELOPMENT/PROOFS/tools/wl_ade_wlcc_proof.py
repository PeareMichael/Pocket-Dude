"""Read-only WLCC workflow proof over one shared WLDM state record.

This proof module selects/reports work; it does not execute tasks or mutate state.
"""
from __future__ import annotations

from typing import Any

from wl_ade_validate import validate as validate_task_graph

PRIORITY_ORDER = {"Critical": 0, "High": 1, "Normal": 2, "Low": 3}
COMPLETED_PREDECESSOR_STATES = {"Verified", "Accepted"}


def validate_state(state: Any) -> list[str]:
    errors: list[str] = []
    if not isinstance(state, dict):
        return ["state: expected an object"]
    if state.get("schema_version") != 1 or type(state.get("schema_version")) is not int:
        errors.append("state: schema_version must be integer 1")
    repository = state.get("repository")
    if not isinstance(repository, dict):
        errors.append("state: repository must be an object")
    else:
        for field in ("name", "branch", "baseline_commit"):
            if not isinstance(repository.get(field), str) or not repository[field].strip():
                errors.append(f"state.repository: '{field}' must be a non-empty string")
    for field in ("tasks", "dependencies", "approvals", "risks", "evidence"):
        if not isinstance(state.get(field), list):
            errors.append(f"state: '{field}' must be an array")
    if not isinstance(state.get("checkpoint"), dict):
        errors.append("state: checkpoint must be an object")
    if errors:
        return errors

    graph_errors = validate_task_graph({
        "schema_version": 1,
        "handoffs": [],
        "tasks": state["tasks"],
        "dependencies": state["dependencies"],
    })
    errors.extend(graph_errors)

    for collection in ("approvals", "risks", "evidence"):
        seen: set[str] = set()
        for index, record in enumerate(state[collection]):
            label = f"state.{collection}[{index}]"
            if not isinstance(record, dict):
                errors.append(f"{label}: expected an object")
                continue
            identifier = record.get("id")
            if not isinstance(identifier, str) or not identifier.strip():
                errors.append(f"{label}: 'id' must be a non-empty string")
            elif identifier in seen:
                errors.append(f"{label}: duplicate id '{identifier}'")
            else:
                seen.add(identifier)

    task_ids = {task.get("id") for task in state["tasks"] if isinstance(task, dict)}
    approval_ids = {item.get("id") for item in state["approvals"] if isinstance(item, dict)}
    for index, task in enumerate(state["tasks"]):
        if not isinstance(task, dict):
            continue
        label = f"state.tasks[{index}]"
        if task.get("priority") not in PRIORITY_ORDER:
            errors.append(f"{label}: unsupported priority '{task.get('priority')}'")
        if not isinstance(task.get("environment_ready"), bool):
            errors.append(f"{label}: environment_ready must be boolean")
        if not isinstance(task.get("requires_approval"), bool):
            errors.append(f"{label}: requires_approval must be boolean")
        approval_id = task.get("approval_id")
        if task.get("requires_approval") and (not isinstance(approval_id, str) or approval_id not in approval_ids):
            errors.append(f"{label}: required approval_id is missing or unknown")
        if approval_id is not None and approval_id not in approval_ids:
            errors.append(f"{label}: unknown approval_id '{approval_id}'")

    for index, approval in enumerate(state["approvals"]):
        if not isinstance(approval, dict):
            continue
        label = f"state.approvals[{index}]"
        for field in ("action", "target", "scope", "status", "required_authority"):
            if not isinstance(approval.get(field), str) or not approval[field].strip():
                errors.append(f"{label}: '{field}' must be a non-empty string")
        if approval.get("status") not in {"Pending", "Approved", "Rejected", "Expired", "Superseded"}:
            errors.append(f"{label}: unsupported approval status '{approval.get('status')}'")
        task_refs = approval.get("task_ids")
        if not isinstance(task_refs, list) or any(task_id not in task_ids for task_id in task_refs):
            errors.append(f"{label}: task_ids must be an array of known task IDs")

    checkpoint = state["checkpoint"]
    for field in ("id", "baseline_commit", "next_action"):
        if not isinstance(checkpoint.get(field), str) or not checkpoint[field].strip():
            errors.append(f"state.checkpoint: '{field}' must be a non-empty string")
    active_task = checkpoint.get("active_task_id")
    if active_task is not None and active_task not in task_ids:
        errors.append(f"state.checkpoint: unknown active_task_id '{active_task}'")
    return errors


def _task_blockers(state: dict[str, Any], task: dict[str, Any]) -> list[str]:
    blockers: list[str] = []
    tasks = {item["id"]: item for item in state["tasks"]}
    for edge in state["dependencies"]:
        if edge["successor_id"] != task["id"] or edge["relationship"] != "blocking":
            continue
        predecessor = tasks[edge["predecessor_id"]]
        if predecessor["status"] not in COMPLETED_PREDECESSOR_STATES:
            blockers.append(
                f"blocking predecessor {predecessor['id']} is {predecessor['status']}"
            )
    if not task["environment_ready"]:
        blockers.append("required execution environment is not ready")
    if task["requires_approval"]:
        approval = next(
            item for item in state["approvals"] if item["id"] == task["approval_id"]
        )
        if approval["status"] != "Approved":
            blockers.append(
                f"approval {approval['id']} is {approval['status']}"
            )
    return blockers


def _ready_tasks(state: dict[str, Any]) -> list[dict[str, Any]]:
    candidates = []
    for task in state["tasks"]:
        if task["status"] != "Ready":
            continue
        if not _task_blockers(state, task):
            candidates.append(task)
    return sorted(
        candidates,
        key=lambda task: (PRIORITY_ORDER[task["priority"]], task["id"]),
    )


def auto_continue(state: dict[str, Any]) -> dict[str, Any]:
    """Return the best safe task candidate; never execute it."""
    errors = validate_state(state)
    if errors:
        return {"status": "InvalidState", "errors": errors, "next_task": None}
    ready = _ready_tasks(state)
    if not ready:
        return {"status": "NoReadyWork", "next_task": None, "reason": "No task is both Ready and free of blocking dependencies, approvals and environment gaps."}
    task = ready[0]
    return {
        "status": "ReadyToSelect",
        "next_task": task["id"],
        "title": task["title"],
        "reason": "Highest-priority task whose dependencies, approval state and required environment are verified.",
        "other_ready_tasks": [item["id"] for item in ready[1:]],
        "execution_performed": False,
    }


def approval_sequence(state: dict[str, Any]) -> dict[str, Any]:
    """Report pending owner decisions and safe work that can continue independently."""
    errors = validate_state(state)
    if errors:
        return {"status": "InvalidState", "errors": errors}
    pending = [
        {
            "id": item["id"],
            "action": item["action"],
            "target": item["target"],
            "scope": item["scope"],
            "required_authority": item["required_authority"],
            "dependent_tasks": item["task_ids"],
        }
        for item in state["approvals"] if item["status"] == "Pending"
    ]
    ready = _ready_tasks(state)
    return {
        "status": "ApprovalSequence",
        "pending": pending,
        "safe_independent_tasks": [task["id"] for task in ready],
        "protected_actions_executed": False,
    }


def possible_future_problems(state: dict[str, Any]) -> dict[str, Any]:
    """Surface open risks, dependency/approval blockers and stale evidence."""
    errors = validate_state(state)
    if errors:
        return {"status": "InvalidState", "errors": errors}
    tasks = {item["id"]: item for item in state["tasks"]}
    blocked = []
    for task in state["tasks"]:
        if task["status"] != "Ready":
            continue
        reasons = _task_blockers(state, task)
        if reasons:
            blocked.append({"task_id": task["id"], "reasons": reasons})
    open_risks = [
        risk for risk in state["risks"]
        if risk.get("status") in {"Open", "Monitoring"} and risk.get("severity") in {"Critical", "High"}
    ]
    baseline = state["repository"]["baseline_commit"]
    stale_evidence = [
        item for item in state["evidence"]
        if item.get("source_commit") != baseline
    ]
    return {
        "status": "RiskReview",
        "open_high_impact_risks": [risk["id"] for risk in open_risks],
        "ready_tasks_blocked": blocked,
        "stale_evidence": [item["id"] for item in stale_evidence],
        "recommended_review": "Review high-impact risks, resolve only blocking dependencies/approvals, and refresh evidence tied to an older baseline.",
    }


def checkpoint_summary(state: dict[str, Any]) -> dict[str, Any]:
    errors = validate_state(state)
    if errors:
        return {"status": "InvalidState", "errors": errors}
    checkpoint = state["checkpoint"]
    stale = checkpoint["baseline_commit"] != state["repository"]["baseline_commit"]
    return {
        "status": "StaleCheckpoint" if stale else "RecoverableCheckpoint",
        "checkpoint_id": checkpoint["id"],
        "active_task_id": checkpoint.get("active_task_id"),
        "next_action": checkpoint["next_action"],
        "baseline_commit": checkpoint["baseline_commit"],
        "current_commit": state["repository"]["baseline_commit"],
        "recovery_performed": False,
    }
