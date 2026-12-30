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
	assert(world._movement_instructions(true).contains("left side") and world._movement_instructions(true).contains("right side"),
		"Android instructions must describe touch movement and touch look")
	assert(not world._movement_instructions(true).contains("WASD"),
		"Android instructions must not tell phone users to use keyboard controls")
	assert(world._movement_instructions(false).contains("WASD") and world._movement_instructions(false).contains("mouse"),
		"Desktop instructions must retain keyboard and mouse controls")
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

	# Exercise the actual touch-input handlers without requiring a physical screen.
	var move_press := InputEventScreenTouch.new()
	move_press.index = 11
	move_press.pressed = true
	move_press.position = Vector2(100.0, 300.0)
	player._unhandled_input(move_press)
	var move_drag := InputEventScreenDrag.new()
	move_drag.index = 11
	move_drag.position = Vector2(190.0, 300.0)
	move_drag.relative = Vector2(90.0, 0.0)
	player._unhandled_input(move_drag)
	assert(player.get("move_axis").x > 0.0, "Left-side touch drag must produce forward/right movement input")

	var look_press := InputEventScreenTouch.new()
	look_press.index = 12
	look_press.pressed = true
	look_press.position = Vector2(900.0, 300.0)
	player._unhandled_input(look_press)
	var before_yaw: float = player.rotation.y
	var look_drag := InputEventScreenDrag.new()
	look_drag.index = 12
	look_drag.position = Vector2(920.0, 290.0)
	look_drag.relative = Vector2(20.0, -10.0)
	player._unhandled_input(look_drag)
	assert(not is_equal_approx(player.rotation.y, before_yaw), "Right-side touch drag must rotate the view")
	var move_release := InputEventScreenTouch.new()
	move_release.index = 11
	move_release.pressed = false
	player._unhandled_input(move_release)
	var look_release := InputEventScreenTouch.new()
	look_release.index = 12
	look_release.pressed = false
	player._unhandled_input(look_release)
	assert(player.get("move_axis") == Vector2.ZERO, "Releasing movement touch must clear movement input")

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

	print("PASS: Android touch instructions, desktop keyboard/mouse instructions, simulated move/look touch drags, touch pass-through, chair sit/stand and unchanged movement speed")
	quit()
