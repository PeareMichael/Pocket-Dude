"""Pure state-transition and approval-binding checks for WL-ADE proof records.

Proof-only validation; this is not a task engine or an approval service.
"""
from __future__ import annotations

from typing import Any

TASK_STATUSES = {
    "Proposed", "Planned", "Ready", "In Progress", "Blocked",
    "Implemented", "Tested", "Verified", "Accepted", "Deferred", "Superseded",
}

ALLOWED_TRANSITIONS = {
    "Proposed": {"Planned", "Deferred", "Superseded"},
    "Planned": {"Ready", "Blocked", "Deferred", "Superseded"},
    "Ready": {"In Progress", "Blocked", "Deferred", "Superseded"},
    "In Progress": {"Implemented", "Blocked", "Deferred"},
    "Blocked": {"Planned", "Ready", "In Progress", "Deferred", "Superseded"},
    "Implemented": {"Tested", "In Progress", "Blocked"},
    "Tested": {"Verified", "In Progress", "Blocked"},
    "Verified": {"Accepted", "In Progress", "Blocked"},
    "Deferred": {"Planned", "Superseded"},
    "Accepted": set(),
    "Superseded": set(),
}

PROTECTED_EXECUTION_STATUSES = {
    "In Progress", "Implemented", "Tested", "Verified", "Accepted",
}


def validate_transition(
    task: Any,
    new_status: str,
    approvals: list[dict[str, Any]] | None = None,
) -> list[str]:
    """Validate one proposed task transition without mutating canonical state."""
    errors: list[str] = []
    if not isinstance(task, dict):
        return ["task: expected an object"]

    task_id = task.get("id")
    current = task.get("status")
    if not isinstance(task_id, str) or not task_id.strip():
        errors.append("task: id must be a non-empty string")
    if not isinstance(current, str) or current not in TASK_STATUSES:
        errors.append("task: current status is unsupported")
    if not isinstance(new_status, str) or new_status not in TASK_STATUSES:
        errors.append("transition: new status is unsupported")
    if errors:
        return errors

    if new_status not in ALLOWED_TRANSITIONS[current]:
        errors.append(
            f"transition: {current} -> {new_status} is not allowed for task '{task_id}'"
        )

    protected = task.get("protected_action")
    if protected is not None and new_status in PROTECTED_EXECUTION_STATUSES:
        if not isinstance(protected, dict):
            errors.append("protected_action: expected an object")
            return errors
        approval_id = protected.get("approval_id")
        action = protected.get("action")
        target = protected.get("target")
        protected_errors: list[str] = []
        for field, value in (
            ("approval_id", approval_id), ("action", action), ("target", target)
        ):
            if not isinstance(value, str) or not value.strip():
                protected_errors.append(
                    f"protected_action: '{field}' must be a non-empty string"
                )
        if protected_errors:
            return errors + protected_errors

        approval_list = approvals or []
        matches = [
            item for item in approval_list
            if isinstance(item, dict) and item.get("id") == approval_id
        ]
        if not matches:
            errors.append(f"approval: required approval '{approval_id}' was not found")
        else:
            approval = matches[0]
            if approval.get("status") != "Approved":
                errors.append(
                    f"approval: '{approval_id}' is not Approved; protected task remains blocked"
                )
            if approval.get("action") != action or approval.get("target") != target:
                errors.append(
                    f"approval: '{approval_id}' does not match the exact protected action and target"
                )

    return errors
