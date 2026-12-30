extends SceneTree

func _initialize() -> void:
	call_deferred("_run")

func _run() -> void:
	var packed_scene := load("res://scenes/first_world.tscn") as PackedScene
	assert(packed_scene != null, "First world scene must load")
	var world := packed_scene.instantiate()
	root.add_child(world)
	await process_frame
	await physics_frame

	assert(world.is_in_group("world_lab_world"), "World root group missing")
	assert(world.get_node_or_null("Player/Camera3D") != null, "First-person camera missing")
	assert(world.get_node_or_null("Player/UniversalGrabController") != null, "Universal grab controller missing")
	assert(get_nodes_in_group("world_lab_support_surface").size() == 1, "World must contain exactly one support table")
	assert(get_nodes_in_group("world_lab_grabbable").size() == 2, "Can and pebble must both use the universal grabbable contract")
	assert(get_nodes_in_group("world_lab_interactable").size() == 1, "Existing chair interaction must remain available")
	assert(get_nodes_in_group("world_lab_chair").size() == 1, "Existing chair must remain in the world")
	assert(world.get_node_or_null("Ground") != null, "Ground collision body missing")

	var player: CharacterBody3D = world.get_node("Player")
	var table: Node3D = get_nodes_in_group("world_lab_support_surface")[0]
	var can: RigidBody3D = world.get_node("Can")
	var pebble: RigidBody3D = world.get_node("Pebble")
	var chair: Node3D = get_nodes_in_group("world_lab_chair")[0]
	var grab = player.get_node("UniversalGrabController")

	assert(can.has_method("can_be_grabbed") and pebble.has_method("can_be_grabbed"), "Every physical test item must implement the same grabbable contract")
	assert(can.can_be_grabbed(player) and pebble.can_be_grabbed(player), "Both can and pebble must be universally grabbable")
	assert(player.MOVE_SPEED == 3.8, "Existing movement speed must remain unchanged")
	assert(chair.has_method("interact") and chair.has_method("can_interact"), "Chair must retain its INTERACT contract")
	assert(chair.can_interact(player), "Player must be able to use the chair")
	chair.interact(player)
	assert(player.get("seated_chair") == chair, "Chair interaction must still seat the player")
	chair.interact(player)
	assert(player.get("seated_chair") == null, "Chair interaction must still let the player stand")

	# The same generic controller must grab, carry and place the can.
	assert(grab.grab_object(can), "Universal grab must acquire the can")
	assert(grab.get("held_object") == can, "Controller must retain can held-object state")
	assert(can.get_parent() == player.get_node("Camera3D"), "Held can must follow the first-person camera")
	assert(can.collision_layer == 0 and can.collision_mask == 0, "Held can must not obstruct its carrier or target ray")
	assert(grab.place_on_surface(table), "Held can must be placeable on the registered table")
	assert(grab.get("held_object") == null, "Placement must clear held-object state")
	assert(can.get_parent() == world, "Placed can must return to world ownership")
	assert(can.collision_layer != 0 and can.collision_mask != 0, "Placed can collision must be restored")
	assert(is_equal_approx(can.global_position.y, table.global_position.y + 1.0), "Can should be positioned on the tabletop")

	# The pebble uses the same universal grab path and the held state exposes aiming + THROW.
	assert(grab.grab_object(pebble), "Universal grab must also acquire the pebble")
	await physics_frame
	assert(grab.get("held_object") == pebble, "Controller must retain pebble held-object state")
	assert(grab.throw_button.visible, "THROW control must appear only while holding an object")
	assert(grab.aiming_dot_outer.visible, "Centre aiming dot must appear while aiming a held object")
	assert(grab.throw_object(), "THROW action must release and launch the held pebble")
	await physics_frame
	assert(grab.get("held_object") == null, "Throwing must clear held-object state")
	assert(pebble.get_parent() == world, "Thrown pebble must return to world ownership")
	assert(pebble.collision_layer != 0 and pebble.collision_mask != 0, "Thrown pebble collision must be restored")
	assert(pebble.linear_velocity.length() > 0.1, "Thrown pebble must receive a forward impulse")
	grab._update_button()
	assert(not grab.throw_button.visible and not grab.aiming_dot_outer.visible, "THROW control and aiming dot must hide after release")

	print("PASS: chair sit/stand regression, can and pebble universal grab/carry, can tabletop placement, held-state THROW control, centre aiming dot, throw impulse and collision restoration")
	quit()
