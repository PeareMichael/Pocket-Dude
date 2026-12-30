extends CharacterBody3D

const MOVE_SPEED := 3.8
const LOOK_SENSITIVITY := 0.0025
const GRAVITY := 18.0
const TOUCH_RADIUS := 90.0

var camera: Camera3D
var move_touch_id := -1
var look_touch_id := -1
var move_origin := Vector2.ZERO
var move_axis := Vector2.ZERO

func _ready() -> void:
	name = "Player"
	floor_snap_length = 0.25
	var collision := CollisionShape3D.new()
	var capsule := CapsuleShape3D.new()
	capsule.radius = 0.28
	capsule.height = 1.7
	collision.shape = capsule
	collision.position.y = 0.85
	add_child(collision)

	camera = Camera3D.new()
	camera.name = "Camera3D"
	camera.position.y = 1.55
	camera.current = true
	add_child(camera)

	_add_key_action("move_forward", KEY_W)
	_add_key_action("move_back", KEY_S)
	_add_key_action("move_left", KEY_A)
	_add_key_action("move_right", KEY_D)
	if not OS.has_feature("mobile"):
		Input.mouse_mode = Input.MOUSE_MODE_CAPTURED

func _add_key_action(action_name: String, key: Key) -> void:
	if not InputMap.has_action(action_name):
		InputMap.add_action(action_name)
	var event := InputEventKey.new()
	event.physical_keycode = key
	InputMap.action_add_event(action_name, event)

func _physics_process(delta: float) -> void:
	if not is_on_floor():
		velocity.y -= GRAVITY * delta
	else:
		velocity.y = 0.0

	var keyboard_axis := Input.get_vector("move_left", "move_right", "move_forward", "move_back")
	var axis := move_axis if move_axis.length() > keyboard_axis.length() else keyboard_axis
	var direction := (global_transform.basis * Vector3(axis.x, 0.0, axis.y)).normalized()
	velocity.x = direction.x * MOVE_SPEED
	velocity.z = direction.z * MOVE_SPEED
	move_and_slide()

func _unhandled_input(event: InputEvent) -> void:
	if event is InputEventMouseMotion and Input.mouse_mode == Input.MOUSE_MODE_CAPTURED:
		_apply_look(event.relative)
	elif event is InputEventMouseButton and event.pressed and event.button_index == MOUSE_BUTTON_LEFT:
		if Input.mouse_mode != Input.MOUSE_MODE_CAPTURED:
			Input.mouse_mode = Input.MOUSE_MODE_CAPTURED
	elif event is InputEventKey and event.pressed and event.keycode == KEY_ESCAPE:
		Input.mouse_mode = Input.MOUSE_MODE_VISIBLE
	elif event is InputEventScreenTouch:
		if event.pressed:
			if event.position.x < get_viewport().get_visible_rect().size.x * 0.5 and move_touch_id == -1:
				move_touch_id = event.index
				move_origin = event.position
				move_axis = Vector2.ZERO
			elif look_touch_id == -1:
				look_touch_id = event.index
		else:
			if event.index == move_touch_id:
				move_touch_id = -1
				move_axis = Vector2.ZERO
			if event.index == look_touch_id:
				look_touch_id = -1
	elif event is InputEventScreenDrag:
		if event.index == move_touch_id:
			move_axis = (event.position - move_origin) / TOUCH_RADIUS
			move_axis = move_axis.limit_length(1.0)
		elif event.index == look_touch_id:
			_apply_look(event.relative)

func _apply_look(pointer_delta: Vector2) -> void:
	rotate_y(-pointer_delta.x * LOOK_SENSITIVITY)
	camera.rotation.x = clampf(
		camera.rotation.x - pointer_delta.y * LOOK_SENSITIVITY,
		deg_to_rad(-78.0),
		deg_to_rad(78.0)
	)
