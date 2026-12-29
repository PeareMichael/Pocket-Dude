extends RefCounted
class_name AgentState

var agent_id: String
var position: Vector3
var velocity: Vector3

func _init(id: String, start_position: Vector3, start_velocity: Vector3) -> void:
	agent_id = id
	position = start_position
	velocity = start_velocity

func advance(step_seconds: float, world_limit: float) -> void:
	position += velocity * step_seconds

	if absf(position.x) > world_limit:
		position.x = clampf(position.x, -world_limit, world_limit)
		velocity.x = -velocity.x

	if absf(position.z) > world_limit:
		position.z = clampf(position.z, -world_limit, world_limit)
		velocity.z = -velocity.z
