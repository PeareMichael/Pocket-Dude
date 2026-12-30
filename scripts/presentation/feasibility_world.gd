extends Node3D

const WALK_SPEED := 3.2
const LOOK_SENSITIVITY := 0.003
const WORLD_HALF_SIZE := 6.0

var player: CharacterBody3D
var camera: Camera3D
var pitch := 0.0
var touch_look_active := false
var touch_last := Vector2.ZERO
var chair_area: Area3D
var interaction_button: Button
var seated := false
var standing_position := Vector3.ZERO

func _ready() -> void:
	_build_world()
	_build_player()
	_build_mobile_controls()
	_build_chair_interaction()
	if not OS.has_feature("android"):
		Input.mouse_mode = Input.MOUSE_MODE_CAPTURED

func _physics_process(_delta: float) -> void:
	var input_vector := Vector2(
		float(Input.is_action_pressed("move_right")) - float(Input.is_action_pressed("move_left")),
		float(Input.is_action_pressed("move_back")) - float(Input.is_action_pressed("move_forward"))
	)
	if input_vector.length() > 1.0:
		input_vector = input_vector.normalized()
	var direction := (player.transform.basis * Vector3(input_vector.x, 0.0, input_vector.y)).normalized()
	if seated:
		player.velocity = Vector3.ZERO
		return
	player.velocity.x = direction.x * WALK_SPEED
	player.velocity.z = direction.z * WALK_SPEED
	player.velocity.y -= 18.0 * get_physics_process_delta_time()
	player.move_and_slide()
	player.position.x = clampf(player.position.x, -WORLD_HALF_SIZE + 0.5, WORLD_HALF_SIZE - 0.5)
	player.position.z = clampf(player.position.z, -WORLD_HALF_SIZE + 0.5, WORLD_HALF_SIZE - 0.5)

func _unhandled_input(event: InputEvent) -> void:
	if event is InputEventMouseMotion and Input.mouse_mode == Input.MOUSE_MODE_CAPTURED:
		_rotate_view(event.relative)
	elif event is InputEventMouseButton and event.pressed and event.button_index == MOUSE_BUTTON_LEFT:
		Input.mouse_mode = Input.MOUSE_MODE_CAPTURED
	elif event is InputEventKey and event.pressed and event.keycode == KEY_ESCAPE:
		Input.mouse_mode = Input.MOUSE_MODE_VISIBLE
	elif event is InputEventScreenTouch:
		if event.pressed and event.position.x > get_viewport().get_visible_rect().size.x * 0.42:
			touch_look_active = true
			touch_last = event.position
		else:
			touch_look_active = false
	elif event is InputEventScreenDrag and touch_look_active:
		_rotate_view(event.position - touch_last)
		touch_last = event.position

func _rotate_view(delta: Vector2) -> void:
	player.rotate_y(-delta.x * LOOK_SENSITIVITY)
	pitch = clampf(pitch - delta.y * LOOK_SENSITIVITY, deg_to_rad(-75.0), deg_to_rad(75.0))
	camera.rotation.x = pitch

func _build_world() -> void:
	var environment := WorldEnvironment.new()
	var env := Environment.new()
	env.background_mode = Environment.BG_SKY
	env.sky = Sky.new()
	env.sky.sky_material = ProceduralSkyMaterial.new()
	env.ambient_light_source = Environment.AMBIENT_SOURCE_COLOR
	env.ambient_light_color = Color(0.55, 0.62, 0.72)
	env.ambient_light_energy = 0.7
	environment.environment = env
	add_child(environment)

	var sun := DirectionalLight3D.new()
	sun.rotation_degrees = Vector3(-48.0, -32.0, 0.0)
	sun.light_energy = 1.1
	add_child(sun)

	_add_solid_box("TinyWorldGround", Vector3(0.0, -0.25, 0.0), Vector3(12.0, 0.5, 12.0), Color(0.28, 0.38, 0.31))
	_add_solid_box("NorthBoundary", Vector3(0.0, 0.45, -6.15), Vector3(12.3, 1.4, 0.3), Color(0.35, 0.43, 0.39))
	_add_solid_box("SouthBoundary", Vector3(0.0, 0.45, 6.15), Vector3(12.3, 1.4, 0.3), Color(0.35, 0.43, 0.39))
	_add_solid_box("WestBoundary", Vector3(-6.15, 0.45, 0.0), Vector3(0.3, 1.4, 12.3), Color(0.35, 0.43, 0.39))
	_add_solid_box("EastBoundary", Vector3(6.15, 0.45, 0.0), Vector3(0.3, 1.4, 12.3), Color(0.35, 0.43, 0.39))
	_build_chair(Vector3(0.0, 0.0, -2.0))

func _add_solid_box(object_name: String, at: Vector3, dimensions: Vector3, tint: Color) -> void:
	var body := StaticBody3D.new()
	body.name = object_name
	body.position = at
	var collision := CollisionShape3D.new()
	var shape := BoxShape3D.new()
	shape.size = dimensions
	collision.shape = shape
	body.add_child(collision)
	var visual := MeshInstance3D.new()
	var mesh := BoxMesh.new()
	mesh.size = dimensions
	visual.mesh = mesh
	var material := StandardMaterial3D.new()
	material.albedo_color = tint
	material.roughness = 0.95
	visual.material_override = material
	body.add_child(visual)
	add_child(body)

func _build_chair(at: Vector3) -> void:
	var chair := StaticBody3D.new()
	chair.name = "TheOnlyChair"
	chair.position = at
	_add_chair_part(chair, Vector3(0.0, 0.52, 0.0), Vector3(1.05, 0.16, 1.0), Color(0.48, 0.25, 0.12))
	_add_chair_part(chair, Vector3(0.0, 1.05, -0.42), Vector3(1.05, 1.0, 0.16), Color(0.40, 0.20, 0.10))
	for x in [-0.42, 0.42]:
		for z in [-0.40, 0.40]:
			_add_chair_part(chair, Vector3(x, 0.25, z), Vector3(0.13, 0.5, 0.13), Color(0.30, 0.16, 0.09))
	add_child(chair)

func _add_chair_part(parent: StaticBody3D, at: Vector3, dimensions: Vector3, tint: Color) -> void:
	var visual := MeshInstance3D.new()
	var mesh := BoxMesh.new()
	mesh.size = dimensions
	visual.mesh = mesh
	visual.position = at
	var material := StandardMaterial3D.new()
	material.albedo_color = tint
	material.roughness = 0.78
	visual.material_override = material
	parent.add_child(visual)
	var collision := CollisionShape3D.new()
	var shape := BoxShape3D.new()
	shape.size = dimensions
	collision.shape = shape
	collision.position = at
	parent.add_child(collision)

func _build_player() -> void:
	player = CharacterBody3D.new()
	player.name = "FirstPersonPlayer"
	player.position = Vector3(0.0, 0.15, 3.5)
	var collision := CollisionShape3D.new()
	var capsule := CapsuleShape3D.new()
	capsule.radius = 0.28
	capsule.height = 1.65
	collision.shape = capsule
	collision.position.y = 0.82
	player.add_child(collision)
	camera = Camera3D.new()
	camera.position.y = 1.52
	camera.current = true
	player.add_child(camera)
	add_child(player)

func _build_mobile_controls() -> void:
	for action in ["move_forward", "move_back", "move_left", "move_right"]:
		if not InputMap.has_action(action):
			InputMap.add_action(action)
	_add_direction_button("↑", Vector2(88.0, -190.0), "move_forward")
	_add_direction_button("↓", Vector2(88.0, -112.0), "move_back")
	_add_direction_button("←", Vector2(12.0, -112.0), "move_left")
	_add_direction_button("→", Vector2(164.0, -112.0), "move_right")

func _add_direction_button(label: String, at: Vector2, action: String) -> void:
	var layer := get_node_or_null("MobileControls") as CanvasLayer
	if layer == null:
		layer = CanvasLayer.new()
		layer.name = "MobileControls"
		add_child(layer)
	var button := Button.new()
	button.text = label
	button.custom_minimum_size = Vector2(64.0, 64.0)
	button.position = at
	button.anchor_left = 0.0
	button.anchor_top = 1.0
	button.anchor_right = 0.0
	button.anchor_bottom = 1.0
	button.button_down.connect(func(): Input.action_press(action))
	button.button_up.connect(func(): Input.action_release(action))
	layer.add_child(button)


func _build_chair_interaction() -> void:
	chair_area = Area3D.new()
	chair_area.name = "ChairInteractionArea"
	chair_area.position = Vector3(0.0, 0.8, -2.0)
	var shape := CollisionShape3D.new()
	var sphere := SphereShape3D.new()
	sphere.radius = 1.8
	shape.shape = sphere
	chair_area.add_child(shape)
	add_child(chair_area)
	chair_area.body_entered.connect(_on_chair_body_entered)
	chair_area.body_exited.connect(_on_chair_body_exited)

	var layer := get_node_or_null("MobileControls") as CanvasLayer
	if layer == null:
		layer = CanvasLayer.new()
		layer.name = "MobileControls"
		add_child(layer)
	interaction_button = Button.new()
	interaction_button.text = "Sit"
	interaction_button.custom_minimum_size = Vector2(112.0, 58.0)
	interaction_button.anchor_left = 1.0
	interaction_button.anchor_right = 1.0
	interaction_button.anchor_top = 1.0
	interaction_button.anchor_bottom = 1.0
	interaction_button.position = Vector2(-132.0, -100.0)
	interaction_button.visible = false
	interaction_button.pressed.connect(_toggle_sit)
	layer.add_child(interaction_button)

func _on_chair_body_entered(body: Node3D) -> void:
	if body == player and not seated:
		interaction_button.visible = true
		interaction_button.text = "Sit"

func _on_chair_body_exited(body: Node3D) -> void:
	if body == player and not seated:
		interaction_button.visible = false

func _toggle_sit() -> void:
	if seated:
		seated = false
		player.position = standing_position
		player.rotation = Vector3.ZERO
		player.visible = true
		interaction_button.text = "Sit"
		interaction_button.visible = chair_area.overlaps_body(player)
		return
	if not chair_area.overlaps_body(player):
		return
	standing_position = player.position
	seated = true
	player.velocity = Vector3.ZERO
	player.position = Vector3(0.0, 0.0, -2.0)
	player.rotation.y = PI
	interaction_button.text = "Stand"
	interaction_button.visible = true
