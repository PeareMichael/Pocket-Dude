extends Control

const RADIUS := 62.0
const DEAD_ZONE := 0.12

var player: CharacterBody3D
var touch_id := -1
var knob_offset := Vector2.ZERO
var base_center := Vector2.ZERO

func _ready() -> void:
	set_anchors_and_offsets_preset(Control.PRESET_FULL_RECT)
	mouse_filter = Control.MOUSE_FILTER_IGNORE
	base_center = Vector2(104.0, get_viewport_rect().size.y - 112.0)
	get_viewport().size_changed.connect(_layout)
	queue_redraw()

func _layout() -> void:
	base_center = Vector2(104.0, get_viewport_rect().size.y - 112.0)
	queue_redraw()

func _input(event: InputEvent) -> void:
	if event is InputEventScreenTouch:
		if event.pressed and touch_id == -1 and event.position.distance_to(base_center) <= RADIUS * 1.8:
			touch_id = event.index
			_update_axis(event.position)
			get_viewport().set_input_as_handled()
		elif not event.pressed and event.index == touch_id:
			touch_id = -1
			knob_offset = Vector2.ZERO
			if is_instance_valid(player):
				player.move_axis = Vector2.ZERO
			queue_redraw()
			get_viewport().set_input_as_handled()
	elif event is InputEventScreenDrag and event.index == touch_id:
		_update_axis(event.position)
		get_viewport().set_input_as_handled()

func _update_axis(position: Vector2) -> void:
	knob_offset = (position - base_center).limit_length(RADIUS)
	var axis := knob_offset / RADIUS
	if axis.length() < DEAD_ZONE:
		axis = Vector2.ZERO
	if is_instance_valid(player):
		player.move_axis = axis
	queue_redraw()

func _draw() -> void:
	if not OS.has_feature("mobile"):
		return
	draw_circle(base_center, RADIUS, Color(0.04, 0.06, 0.07, 0.48))
	draw_arc(base_center, RADIUS, 0.0, TAU, 48, Color(0.55, 1.0, 0.25, 0.85), 3.0, true)
	draw_circle(base_center + knob_offset, 27.0, Color(0.45, 0.95, 0.20, 0.78))
