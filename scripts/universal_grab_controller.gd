extends Node

const GRAB_DISTANCE := 3.0
const HOLD_DISTANCE := 1.25

var actor: CharacterBody3D
var camera: Camera3D
var ray: RayCast3D
var grab_button: Button
var throw_button: Button
var aiming_dot_outer: ColorRect
var target_object: RigidBody3D
var target_surface: Node3D
var held_object: RigidBody3D
var original_parent: Node
var original_collision_layer := 1
var original_collision_mask := 1

func configure(player: CharacterBody3D, player_camera: Camera3D) -> void:
	actor = player
	camera = player_camera
	ray = RayCast3D.new()
	ray.name = "GrabRay"
	ray.target_position = Vector3(0.0, 0.0, -GRAB_DISTANCE)
	ray.collide_with_areas = true
	ray.collide_with_bodies = true
	camera.add_child(ray)
	_build_button()

func _build_button() -> void:
	var layer := CanvasLayer.new()
	layer.name = "UniversalGrabControls"
	layer.layer = 3
	var root := Control.new()
	root.set_anchors_and_offsets_preset(Control.PRESET_FULL_RECT)
	root.mouse_filter = Control.MOUSE_FILTER_IGNORE
	layer.add_child(root)

	grab_button = Button.new()
	grab_button.name = "UniversalGrabButton"
	grab_button.text = "GRAB"
	grab_button.visible = false
	grab_button.custom_minimum_size = Vector2(150.0, 56.0)
	grab_button.set_anchors_preset(Control.PRESET_CENTER_BOTTOM)
	grab_button.position = Vector2(-75.0, -112.0)
	grab_button.add_theme_font_size_override("font_size", 20)
	grab_button.pressed.connect(_on_grab_button_pressed)
	root.add_child(grab_button)

	throw_button = Button.new()
	throw_button.name = "ThrowButton"
	throw_button.text = "↗ THROW"
	throw_button.visible = false
	throw_button.custom_minimum_size = Vector2(132.0, 56.0)
	throw_button.set_anchors_preset(Control.PRESET_CENTER_BOTTOM)
	throw_button.position = Vector2(84.0, -112.0)
	throw_button.add_theme_font_size_override("font_size", 19)
	throw_button.pressed.connect(_on_throw_button_pressed)
	root.add_child(throw_button)

	# A high-contrast centre reticle appears only while an object is held and aimed.
	aiming_dot_outer = ColorRect.new()
	aiming_dot_outer.name = "ThrowAimingDot"
	aiming_dot_outer.color = Color(0.04, 0.05, 0.05, 0.9)
	aiming_dot_outer.size = Vector2(9.0, 9.0)
	aiming_dot_outer.set_anchors_preset(Control.PRESET_CENTER)
	aiming_dot_outer.position = Vector2(-4.5, -4.5)
	aiming_dot_outer.mouse_filter = Control.MOUSE_FILTER_IGNORE
	aiming_dot_outer.visible = false
	root.add_child(aiming_dot_outer)
	var aiming_dot_inner := ColorRect.new()
	aiming_dot_inner.name = "AimingDotCore"
	aiming_dot_inner.color = Color(0.96, 0.98, 0.94, 1.0)
	aiming_dot_inner.position = Vector2(3.0, 3.0)
	aiming_dot_inner.size = Vector2(3.0, 3.0)
	aiming_dot_inner.mouse_filter = Control.MOUSE_FILTER_IGNORE
	aiming_dot_outer.add_child(aiming_dot_inner)
	actor.add_child(layer)

func _physics_process(_delta: float) -> void:
	_update_target()
	_update_button()

func _update_target() -> void:
	target_object = null
	target_surface = null
	ray.force_raycast_update()
	if not ray.is_colliding():
		return
	var collider := ray.get_collider()
	if not collider is Node:
		return
	if held_object == null:
		if collider is RigidBody3D and collider.is_in_group("world_lab_grabbable"):
			if collider.has_method("can_be_grabbed") and collider.can_be_grabbed(actor):
				target_object = collider
	else:
		if collider.is_in_group("world_lab_support_surface") and collider.has_method("get_placement_position"):
			target_surface = collider

func _update_button() -> void:
	if held_object == null:
		grab_button.visible = target_object != null
		grab_button.text = "GRAB"
	else:
		grab_button.visible = true
		grab_button.text = "PLACE" if target_surface != null else "DROP"
	throw_button.visible = held_object != null
	aiming_dot_outer.visible = held_object != null

func _on_grab_button_pressed() -> void:
	if held_object == null:
		if is_instance_valid(target_object):
			grab_object(target_object)
	else:
		var surface := target_surface
		if is_instance_valid(surface):
			place_on_surface(surface)
		else:
			release_object()

func _on_throw_button_pressed() -> void:
	throw_object()

func grab_object(object: RigidBody3D) -> bool:
	if held_object != null or not is_instance_valid(object):
		return false
	if not object.is_in_group("world_lab_grabbable") or not object.can_be_grabbed(actor):
		return false
	held_object = object
	original_parent = object.get_parent()
	original_collision_layer = object.collision_layer
	original_collision_mask = object.collision_mask
	object.freeze = true
	object.sleeping = false
	object.linear_velocity = Vector3.ZERO
	object.angular_velocity = Vector3.ZERO
	object.collision_layer = 0
	object.collision_mask = 0
	object.reparent(camera, true)
	object.global_transform = camera.global_transform
	object.position = Vector3(0.0, -0.12, -HOLD_DISTANCE)
	object.rotation = Vector3.ZERO
	if object.has_method("on_grabbed"):
		object.on_grabbed(actor)
	return true

func place_on_surface(surface: Node3D) -> bool:
	if held_object == null or not is_instance_valid(surface):
		return false
	if not surface.is_in_group("world_lab_support_surface") or not surface.has_method("get_placement_position"):
		return false
	var hit_position := surface.global_position
	if ray.is_colliding() and ray.get_collider() == surface:
		hit_position = ray.get_collision_point()
	var placement: Vector3 = surface.get_placement_position(hit_position, held_object)
	return release_object(placement)

func throw_object() -> bool:
	if held_object == null or not is_instance_valid(held_object):
		return false
	var object := held_object
	var throw_direction := (camera.global_basis * Vector3(0.0, 0.0, -1.0)).normalized()
	var throw_impulse := throw_direction * maxf(object.mass, 0.05) * 7.5
	if not release_object():
		return false
	object.apply_central_impulse(throw_impulse)
	return true

func release_object(at_position: Variant = null) -> bool:
	if held_object == null or not is_instance_valid(held_object):
		held_object = null
		return false
	var object := held_object
	var world_transform := object.global_transform
	if at_position is Vector3:
		world_transform.origin = at_position
	var destination := original_parent if is_instance_valid(original_parent) else actor.get_parent()
	object.reparent(destination, true)
	object.global_transform = world_transform
	object.collision_layer = original_collision_layer
	object.collision_mask = original_collision_mask
	object.freeze = false
	object.sleeping = false
	if object.has_method("on_released"):
		object.on_released(actor)
	held_object = null
	original_parent = null
	return true

func _unhandled_input(event: InputEvent) -> void:
	if event is InputEventKey and event.pressed and not event.echo:
		if event.keycode == KEY_G:
			_on_grab_button_pressed()
		elif event.keycode == KEY_T:
			throw_object()
