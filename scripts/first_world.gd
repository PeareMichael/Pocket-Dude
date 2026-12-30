extends Node3D

const PlayerController = preload("res://scripts/player_controller.gd")
const GrabbableObject = preload("res://scripts/grabbable_object.gd")
const TableSurface = preload("res://scripts/table_surface.gd")

func _ready() -> void:
	add_to_group("world_lab_world")
	_build_environment()
	_build_ground()
	_build_chair()
	_build_table()
	_build_can()
	_build_pebble()
	_build_player()
	_build_hint()
	_build_settings_menu()

func _build_environment() -> void:
	var environment := Environment.new()
	environment.background_mode = Environment.BG_SKY
	var sky := Sky.new()
	var sky_material := ProceduralSkyMaterial.new()
	sky_material.sky_top_color = Color(0.20, 0.34, 0.48)
	sky_material.sky_horizon_color = Color(0.72, 0.78, 0.82)
	sky_material.ground_bottom_color = Color(0.12, 0.14, 0.15)
	sky_material.ground_horizon_color = Color(0.42, 0.45, 0.43)
	sky.sky_material = sky_material
	environment.sky = sky
	environment.ambient_light_source = Environment.AMBIENT_SOURCE_COLOR
	environment.ambient_light_color = Color(0.72, 0.77, 0.82)
	environment.ambient_light_energy = 0.55
	var world_environment := WorldEnvironment.new()
	world_environment.environment = environment
	add_child(world_environment)

	var sunlight := DirectionalLight3D.new()
	sunlight.rotation_degrees = Vector3(-48.0, -28.0, 0.0)
	sunlight.light_energy = 1.15
	sunlight.shadow_enabled = true
	add_child(sunlight)

func _build_ground() -> void:
	var floor_body := StaticBody3D.new()
	floor_body.name = "Ground"
	floor_body.position.y = -0.12
	var floor_shape := CollisionShape3D.new()
	var box := BoxShape3D.new()
	box.size = Vector3(24.0, 0.24, 24.0)
	floor_shape.shape = box
	floor_body.add_child(floor_shape)
	add_child(floor_body)

	var floor_mesh := MeshInstance3D.new()
	var plane := PlaneMesh.new()
	plane.size = Vector2(24.0, 24.0)
	floor_mesh.mesh = plane
	var floor_material := StandardMaterial3D.new()
	floor_material.albedo_color = Color(0.31, 0.35, 0.32)
	floor_material.roughness = 1.0
	floor_mesh.material_override = floor_material
	add_child(floor_mesh)

func _build_chair() -> void:
	var chair := StaticBody3D.new()
	chair.name = "Chair"
	chair.set_script(preload("res://scripts/chair_interactable.gd"))
	chair.position = Vector3(0.0, 0.0, 1.5)
	add_child(chair)

	var wood := StandardMaterial3D.new()
	wood.albedo_color = Color(0.34, 0.22, 0.13)
	wood.roughness = 0.82
	var seat_material := StandardMaterial3D.new()
	seat_material.albedo_color = Color(0.16, 0.24, 0.20)
	seat_material.roughness = 0.9

	_add_chair_part(chair, Vector3(0.0, 0.52, 0.0), Vector3(0.78, 0.14, 0.72), seat_material)
	_add_chair_part(chair, Vector3(0.0, 1.02, -0.29), Vector3(0.78, 0.92, 0.12), wood)
	for x in [-0.29, 0.29]:
		for z in [-0.25, 0.25]:
			_add_chair_part(chair, Vector3(x, 0.25, z), Vector3(0.10, 0.50, 0.10), wood)

func _add_chair_part(parent: StaticBody3D, at: Vector3, dimensions: Vector3, material: StandardMaterial3D) -> void:
	var mesh_instance := MeshInstance3D.new()
	var mesh := BoxMesh.new()
	mesh.size = dimensions
	mesh_instance.mesh = mesh
	mesh_instance.position = at
	mesh_instance.material_override = material
	parent.add_child(mesh_instance)

	var collision := CollisionShape3D.new()
	var shape := BoxShape3D.new()
	shape.size = dimensions
	collision.shape = shape
	collision.position = at
	parent.add_child(collision)

func _build_table() -> void:
	var table := StaticBody3D.new()
	table.name = "Table"
	table.set_script(TableSurface)
	table.position = Vector3(0.0, 0.0, -2.2)
	add_child(table)

	var wood := StandardMaterial3D.new()
	wood.albedo_color = Color(0.38, 0.24, 0.14)
	wood.roughness = 0.78
	_add_table_part(table, Vector3(0.0, 0.82, 0.0), Vector3(1.55, 0.12, 1.05), wood)
	for x in [-0.66, 0.66]:
		for z in [-0.42, 0.42]:
			_add_table_part(table, Vector3(x, 0.40, z), Vector3(0.12, 0.80, 0.12), wood)

func _add_table_part(parent: StaticBody3D, at: Vector3, dimensions: Vector3, material: StandardMaterial3D) -> void:
	var mesh_instance := MeshInstance3D.new()
	var mesh := BoxMesh.new()
	mesh.size = dimensions
	mesh_instance.mesh = mesh
	mesh_instance.position = at
	mesh_instance.material_override = material
	parent.add_child(mesh_instance)

	var collision := CollisionShape3D.new()
	var shape := BoxShape3D.new()
	shape.size = dimensions
	collision.shape = shape
	collision.position = at
	parent.add_child(collision)

func _build_can() -> void:
	var can := RigidBody3D.new()
	can.name = "Can"
	can.set_script(GrabbableObject)
	can.position = Vector3(0.0, 0.32, 0.0)
	can.mass = 0.35
	can.linear_damp = 0.35
	can.angular_damp = 0.55
	add_child(can)

	var mesh_instance := MeshInstance3D.new()
	var mesh := CylinderMesh.new()
	mesh.top_radius = 0.105
	mesh.bottom_radius = 0.105
	mesh.height = 0.24
	mesh.radial_segments = 24
	mesh_instance.mesh = mesh
	var metal := StandardMaterial3D.new()
	metal.albedo_color = Color(0.72, 0.76, 0.78)
	metal.metallic = 0.72
	metal.roughness = 0.28
	mesh_instance.material_override = metal
	can.add_child(mesh_instance)

	var collision := CollisionShape3D.new()
	var shape := CylinderShape3D.new()
	shape.radius = 0.105
	shape.height = 0.24
	collision.shape = shape
	can.add_child(collision)

func _build_pebble() -> void:
	var pebble := RigidBody3D.new()
	pebble.name = "Pebble"
	pebble.set_script(GrabbableObject)
	pebble.position = Vector3(0.48, 0.09, 0.38)
	pebble.mass = 0.08
	pebble.linear_damp = 0.25
	pebble.angular_damp = 0.45
	add_child(pebble)

	var mesh_instance := MeshInstance3D.new()
	var mesh := SphereMesh.new()
	mesh.radius = 0.075
	mesh.height = 0.15
	mesh.radial_segments = 16
	mesh.rings = 8
	mesh_instance.mesh = mesh
	var stone := StandardMaterial3D.new()
	stone.albedo_color = Color(0.38, 0.36, 0.32)
	stone.roughness = 0.96
	mesh_instance.material_override = stone
	pebble.add_child(mesh_instance)

	var collision := CollisionShape3D.new()
	var shape := SphereShape3D.new()
	shape.radius = 0.075
	collision.shape = shape
	pebble.add_child(collision)

func _build_player() -> void:
	var player := CharacterBody3D.new()
	player.name = "Player"
	player.position = Vector3(0.0, 0.05, 3.8)
	player.set_script(PlayerController)
	add_child(player)

func _movement_instructions(is_mobile: bool) -> String:
	if is_mobile:
		return "Move: drag left    Look: drag right    GRAB: on-screen button    THROW: while holding"
	return "Move: WASD    Look: mouse    GRAB: G    THROW: T"

func _build_hint() -> void:
	var layer := CanvasLayer.new()
	layer.name = "Instructions"
	var label := Label.new()
	label.name = "MovementInstructions"
	label.text = "WORLD LAB  •  FIRST STEPS\n" + _movement_instructions(OS.has_feature("mobile"))
	label.position = Vector2(18.0, 18.0)
	label.add_theme_font_size_override("font_size", 16)
	label.add_theme_color_override("font_color", Color(0.94, 0.96, 0.93))
	layer.add_child(label)
	add_child(layer)

func _build_settings_menu() -> void:
	var layer := CanvasLayer.new()
	layer.name = "WorldLabSettings"
	layer.layer = 10
	var root := Control.new()
	root.set_anchors_and_offsets_preset(Control.PRESET_FULL_RECT)
	# Full-screen overlay must not consume movement/look touch events.
	root.mouse_filter = Control.MOUSE_FILTER_IGNORE
	layer.add_child(root)

	var gear := Button.new()
	gear.name = "SettingsButton"
	gear.text = "⚙"
	gear.tooltip_text = "World Lab settings"
	gear.custom_minimum_size = Vector2(54.0, 54.0)
	gear.anchor_left = 1.0
	gear.anchor_right = 1.0
	gear.offset_left = -72.0
	gear.offset_right = -18.0
	gear.offset_top = 18.0
	gear.offset_bottom = 72.0
	gear.add_theme_font_size_override("font_size", 27)
	root.add_child(gear)

	var panel := PanelContainer.new()
	panel.name = "SettingsPanel"
	panel.visible = false
	panel.anchor_left = 1.0
	panel.anchor_right = 1.0
	panel.offset_left = -300.0
	panel.offset_right = -18.0
	panel.offset_top = 82.0
	panel.offset_bottom = 248.0
	root.add_child(panel)
	gear.pressed.connect(func() -> void: panel.visible = not panel.visible)

	var content := VBoxContainer.new()
	content.add_theme_constant_override("separation", 10)
	panel.add_child(content)

	var heading := Label.new()
	heading.text = "WORLD LAB"
	heading.add_theme_font_size_override("font_size", 18)
	content.add_child(heading)

	var installer_button := Button.new()
	installer_button.text = "Open Installer"
	installer_button.custom_minimum_size.y = 48.0
	installer_button.pressed.connect(_open_installer)
	content.add_child(installer_button)

	var back_button := Button.new()
	back_button.text = "Back to game"
	back_button.custom_minimum_size.y = 48.0
	back_button.pressed.connect(func() -> void: panel.visible = false)
	content.add_child(back_button)

	add_child(layer)

func _open_installer() -> void:
	var error := OS.shell_open("worldlab-installer://open")
	if error != OK:
		push_warning("Could not open World Lab Installer. Error: %s" % error)
