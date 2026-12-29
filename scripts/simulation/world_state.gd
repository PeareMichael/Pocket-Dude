extends RefCounted
class_name WorldState

const WORLD_LIMIT: float = 12.0

var simulation_seconds: float = 0.0
var tick_count: int = 0
var agents: Array[AgentState] = []

func _init(agent_count: int = 4) -> void:
	for index in range(agent_count):
		var start_x := float(index) * 1.5 - 2.25
		var start_z := float(index % 2) * 1.5 - 0.75
		var direction_z := 1.0 if index % 2 == 0 else -1.0
		agents.append(
			AgentState.new(
				"agent_%02d" % index,
				Vector3(start_x, 0.0, start_z),
				Vector3(0.8, 0.0, direction_z * 0.55)
			)
		)

func step(fixed_delta: float) -> void:
	if fixed_delta <= 0.0:
		return

	simulation_seconds += fixed_delta
	tick_count += 1
	for agent in agents:
		agent.advance(fixed_delta, WORLD_LIMIT)

func snapshot() -> Dictionary:
	var agent_snapshots: Array[Dictionary] = []
	for agent in agents:
		agent_snapshots.append({
			"id": agent.agent_id,
			"position": agent.position,
			"velocity": agent.velocity
		})
	return {
		"simulation_seconds": simulation_seconds,
		"tick_count": tick_count,
		"agents": agent_snapshots
	}
