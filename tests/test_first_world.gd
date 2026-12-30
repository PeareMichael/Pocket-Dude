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
	assert(world.get_node_or_null("Player/InteractionController") != null, "Reusable interaction controller missing")
	assert(get_nodes_in_group("world_lab_chair").size() == 1, "World must contain exactly one chair")
	assert(get_nodes_in_group("world_lab_interactable").size() == 1, "Exactly one interactable is expected")
	assert(world.get_node_or_null("Ground") != null, "Ground collision body missing")

	var player = world.get_node("Player")
	var chair = get_nodes_in_group("world_lab_chair")[0]
	assert(chair.has_method("interact"), "Chair interaction method missing")
	assert(player.MOVE_SPEED == 3.8, "Existing movement speed must remain unchanged")

	chair.interact(player)
	assert(player.get("seated_chair") == chair, "Interaction should seat the player")
	chair.interact(player)
	assert(player.get("seated_chair") == null, "Second interaction should stand the player up")

	print("PASS: one-chair scope, reusable interaction controller, sit/stand and unchanged movement speed")
	quit()
