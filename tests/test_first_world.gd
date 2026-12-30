extends SceneTree

func _initialize() -> void:
	call_deferred("_run")

func _run() -> void:
	var packed_scene := load("res://scenes/first_world.tscn") as PackedScene
	assert(packed_scene != null, "First world scene must load")
	var world := packed_scene.instantiate()
	root.add_child(world)
	await process_frame
	assert(world.is_in_group("world_lab_world"), "World root group missing")
	assert(world.get_node_or_null("Player/Camera3D") != null, "First-person camera missing")
	assert(get_nodes_in_group("world_lab_chair").size() == 1, "World must contain exactly one chair")
	assert(world.get_node_or_null("Ground") != null, "Ground collision body missing")
	print("PASS: first-person world, camera, ground and exactly one chair are present")
	quit()
