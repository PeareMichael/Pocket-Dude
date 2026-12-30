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
	assert(get_nodes_in_group("world_lab_grabbable").size() == 1, "World must contain exactly one grabbable object")
	assert(get_nodes_in_group("world_lab_interactable").size() == 1, "Existing chair interaction must remain available")
	assert(get_nodes_in_group("world_lab_chair").size() == 1, "Existing chair must remain in the world")
	assert(world.get_node_or_null("Ground") != null, "Ground collision body missing")

	var player: CharacterBody3D = world.get_node("Player")
	var table: Node3D = get_nodes_in_group("world_lab_support_surface")[0]
	var can: RigidBody3D = get_nodes_in_group("world_lab_grabbable")[0]
	var chair: Node3D = get_nodes_in_group("world_lab_chair")[0]
	var grab = player.get_node("UniversalGrabController")
	assert(can.has_method("can_be_grabbed"), "Can must implement generic grabbable contract")
	assert(player.MOVE_SPEED == 3.8, "Existing movement speed must remain unchanged")
	assert(chair.has_method("interact") and chair.has_method("can_interact"), "Chair must retain its INTERACT contract")
	assert(chair.can_interact(player), "Player must be able to use the chair")
	chair.interact(player)
	assert(player.get("seated_chair") == chair, "Chair interaction must still seat the player")
	chair.interact(player)
	assert(player.get("seated_chair") == null, "Chair interaction must still let the player stand")

	# Exercise generic grab independently of the can's identity.
	assert(grab.grab_object(can), "Universal grab must acquire a registered grabbable object")
	assert(grab.get("held_object") == can, "Controller must retain held-object state")
	assert(can.get_parent() == player.get_node("Camera3D"), "Held object must follow the first-person camera")
	assert(can.collision_layer == 0 and can.collision_mask == 0, "Held object must not obstruct its carrier or target ray")
	assert(grab.place_on_surface(table), "Held object must be placeable on a registered support surface")
	assert(grab.get("held_object") == null, "Placement must clear held-object state")
	assert(can.get_parent() == world, "Released object must return to world ownership")
	assert(can.collision_layer != 0 and can.collision_mask != 0, "Released object collision must be restored")
	assert(is_equal_approx(can.global_position.y, table.global_position.y + 1.0), "Can should be positioned on the tabletop")

	print("PASS: retained chair sit/stand, one table, one generic grabbable object, universal grab, carrying state, placement and collision restoration")
	quit()
