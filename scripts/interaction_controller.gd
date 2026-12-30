extends Node

const INTERACTION_DISTANCE := 3.0

var actor: CharacterBody3D
var camera: Camera3D
var ray: RayCast3D
var prompt_button: Button
var current_target: Node

func configure(player: CharacterBody3D, player_camera: Camera3D) -> void:
	actor = player
	camera = player_camera
	ray = RayCast3D.new()
	ray.name = "InteractionRay"
	ray.target_position = Vector3(0.0, 0.0, -INTERACTION_DISTANCE)
	ray.collide_with_areas = true
	ray.collide_with_bodies = true
	camera.add_child(ray)
	_build_prompt()

func _build_prompt() -> void:
	var layer := CanvasLayer.new()
	layer.name = "InteractionControls"
	var root := Control.new()
	root.set_anchors_and_offsets_preset(Control.PRESET_FULL_RECT)
	# Let movement/look input pass through everywhere except the actual button.
	root.mouse_filter = Control.MOUSE_FILTER_IGNORE
	layer.add_child(root)

	prompt_button = Button.new()
	prompt_button.name = "InteractionButton"
	prompt_button.text = "◉  INTERACT"
	prompt_button.visible = false
	prompt_button.custom_minimum_size = Vector2(156.0, 54.0)
	prompt_button.set_anchors_preset(Control.PRESET_CENTER_BOTTOM)
	prompt_button.position = Vector2(-78.0, -112.0)
	prompt_button.pressed.connect(_perform_interaction)
	prompt_button.add_theme_font_size_override("font_size", 19)
	root.add_child(prompt_button)
	actor.add_child(layer)

func _physics_process(_delta: float) -> void:
	current_target = _find_target()
	prompt_button.visible = current_target != null
	if current_target != null:
		prompt_button.text = _prompt_for(current_target)

func _unhandled_input(event: InputEvent) -> void:
	if event is InputEventKey and event.pressed and not event.echo and event.keycode == KEY_E:
		_perform_interaction()

func _find_target() -> Node:
	var seated_chair = actor.get("seated_chair")
	if seated_chair != null and is_instance_valid(seated_chair):
		return seated_chair
	ray.force_raycast_update()
	if not ray.is_colliding():
		return null
	var collider := ray.get_collider()
	if collider is Node and collider.is_in_group("world_lab_interactable"):
		if collider.has_method("can_interact") and collider.can_interact(actor):
			return collider
	return null

func _prompt_for(target: Node) -> String:
	if target.has_method("get_interaction_prompt"):
		return target.get_interaction_prompt(actor)
	return "◉  INTERACT"

func _perform_interaction() -> void:
	if current_target == null or not is_instance_valid(current_target):
		return
	if current_target.has_method("interact"):
		current_target.interact(actor)
	current_target = _find_target()
	prompt_button.visible = current_target != null
	if current_target != null:
		prompt_button.text = _prompt_for(current_target)
