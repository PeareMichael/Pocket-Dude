extends RefCounted
class_name SimulationRunner

const WorldStateScript = preload("res://scripts/simulation/world_state.gd")

@export var fixed_step_seconds: float = 0.1

var world: WorldState
var accumulator_seconds: float = 0.0

func _init(agent_count: int = 4) -> void:
	world = WorldStateScript.new(agent_count)

func advance_frame(frame_delta: float) -> void:
	if frame_delta <= 0.0:
		return

	accumulator_seconds += frame_delta
	while accumulator_seconds + 0.000001 >= fixed_step_seconds:
		world.step(fixed_step_seconds)
		accumulator_seconds -= fixed_step_seconds
