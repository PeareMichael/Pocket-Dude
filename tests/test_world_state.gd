extends SceneTree

const SimulationRunnerScript = preload("res://scripts/simulation/simulation_runner.gd")

func _initialize() -> void:
	var sixty_hz := SimulationRunnerScript.new(4)
	var thirty_hz := SimulationRunnerScript.new(4)

	for frame in range(120):
		sixty_hz.advance_frame(1.0 / 60.0)
	for frame in range(60):
		thirty_hz.advance_frame(1.0 / 30.0)

	assert(sixty_hz.world.tick_count == 20, "60 Hz render schedule should produce 20 fixed simulation ticks.")
	assert(thirty_hz.world.tick_count == 20, "30 Hz render schedule should produce 20 fixed simulation ticks.")
	assert(is_equal_approx(sixty_hz.world.simulation_seconds, 2.0))
	assert(is_equal_approx(thirty_hz.world.simulation_seconds, 2.0))

	for index in range(sixty_hz.world.agents.size()):
		var position_a: Vector3 = sixty_hz.world.agents[index].position
		var position_b: Vector3 = thirty_hz.world.agents[index].position
		assert(position_a.distance_to(position_b) < 0.0001, "Simulation outcome must not depend on render frame schedule.")

	var before: int = sixty_hz.world.tick_count
	sixty_hz.advance_frame(0.0)
	assert(sixty_hz.world.tick_count == before, "Zero frame delta must not advance simulation.")

	print("PASS: fixed-step simulation is independent of 30 Hz vs 60 Hz render scheduling.")
	quit(0)
