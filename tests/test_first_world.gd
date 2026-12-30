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

	assert(world._movement_instructions(true).contains("left side"), "Android instructions must describe touch movement")
	assert(not world._movement_instructions(true).contains("WASD"), "Android instructions must not show keyboard movement")
	assert(world._movement_instructions(false).contains("WASD"), "Desktop instructions must retain keyboard movement")
	assert(world._movement_instructions(false).contains("mouse"), "Desktop instructions must retain mouse look")

	var player = world.get_node("Player")
	var chair = get_nodes_in_group("world_lab_chair")[0]
	var controller = player.get_node("InteractionController")
	assert(chair.has_method("interact"), "Chair interaction method missing")
	assert(player.MOVE_SPEED == 3.8, "Existing movement speed must remain unchanged")

	var interaction_root = controller.prompt_button.get_parent()
	assert(interaction_root.mouse_filter == Control.MOUSE_FILTER_IGNORE,
		"Interaction overlay must not block movement/look input")
	assert(controller.prompt_button.mouse_filter == Control.MOUSE_FILTER_STOP,
		"Interaction button itself must remain touch-interactive")

	player.global_position = chair.global_position + Vector3(0.0, 0.05, 1.5)
	await physics_frame
	controller._physics_process(0.0)
	var prompt = controller.get("prompt_button")
	assert(prompt.visible, "Interaction button should appear when the chair is targeted")
	assert(prompt.text == "◉  SIT", "Chair prompt should offer sitting")

	prompt.emit_signal("pressed")
	assert(player.get("seated_chair") == chair, "On-screen interaction button should seat the player")
	controller._physics_process(0.0)
	assert(prompt.visible and prompt.text == "◉  STAND UP", "Seated prompt should offer standing")

	prompt.emit_signal("pressed")
	assert(player.get("seated_chair") == null, "Second interaction should stand the player up")

	print("PASS: platform instructions, touch pass-through, interaction button, chair sit/stand and world scope")
	quit()
