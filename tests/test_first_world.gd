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
	var controller = player.get_node("InteractionController")
	assert(chair.has_method("interact"), "Chair interaction method missing")
	assert(player.MOVE_SPEED == 3.8, "Existing movement speed must remain unchanged")

	player.global_position = chair.global_position + Vector3(0.0, 0.05, 1.5)
	await physics_frame
	controller._physics_process(0.0)
	var prompt = controller.get("prompt_button")
	var overlay_root = prompt.get_parent()
	assert(overlay_root.mouse_filter == Control.MOUSE_FILTER_IGNORE, "Full-screen interaction overlay must pass movement/look touch input through")
	assert(prompt.mouse_filter == Control.MOUSE_FILTER_STOP, "SIT/STAND button must remain touch-interactive")
	assert(prompt.visible, "Interaction icon should appear when the chair is targeted")
	assert(prompt.text == "◉  SIT", "Chair prompt should offer sitting")

	prompt.emit_signal("pressed")
	assert(player.get("seated_chair") == chair, "On-screen interaction control should seat the player")
	controller._physics_process(0.0)
	assert(prompt.visible and prompt.text == "◉  STAND UP", "Seated prompt should offer standing")

	prompt.emit_signal("pressed")
	assert(player.get("seated_chair") == null, "Second on-screen interaction should stand the player up")

	print("PASS: one-chair scope, touch pass-through, interactive sit/stand and unchanged movement speed")
	quit()
