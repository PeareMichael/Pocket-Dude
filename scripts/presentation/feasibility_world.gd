extends Node3D

const SimulationRunnerScript = preload("res://scripts/simulation/simulation_runner.gd")

var simulation: SimulationRunner
var agent_visuals: Array[MeshInstance3D] = []
var camera: Camera3D
var drag_active: bool = false
var last_pointer_position: Vector2 = Vector2.ZERO

func _ready() -> void:
	simulation = SimulationRunnerScript.new(6)
	_build_terrain()
	_build_structures()
	_build_agents()
	_build_camera()

func _process(delta: float) -> void:
	simulation.advance_frame(delta)
	for index in range(agent_visuals.size()):
		agent_visuals[index].position = simulation.world.agents[index].position + Vector3(0.0, 0.45, 0.0)

func _build_terrain() -> void:
	var ground := MeshInstance3D.new()
	var plane := PlaneMesh.new()
	plane.size = Vector2(28.0, 28.0)
	ground.mesh = plane
	var material := StandardMaterial3D.new()
	material.albedo_color = Color(0.19, 0.29, 0.24)
	material.roughness = 1.0
	ground.material_override = material
	add_child(ground)

func _build_structures() -> void:
	_add_box(Vector3(-5.0, 0.8, -3.5), Vector3(2.8, 1.6, 2.8), Color(0.43, 0.39, 0.32))
	_add_box(Vector3(5.0, 0.55, 3.0), Vector3(2.2, 1.1, 2.2), Color(0.36, 0.43, 0.52))
	_add_box(Vector3(0.0, 0.25, -7.0), Vector3(5.0, 0.5, 1.2), Color(0.46, 0.47, 0.39))

func _add_box(at: Vector3, dimensions: Vector3, tint: Color) -> void:
	var object := MeshInstance3D.new()
	var mesh := BoxMesh.new()
	mesh.size = dimensions
	object.mesh = mesh
	object.position = at
	var material := StandardMaterial3D.new()
	material.albedo_color = tint
	material.roughness = 0.9
	object.material_override = material
	add_child(object)

func _build_agents() -> void:
	for agent in simulation.world.agents:
		var visual := MeshInstance3D.new()
		var sphere := SphereMesh.new()
		sphere.radius = 0.38
		sphere.height = 0.76
		visual.mesh = sphere
		visual.position = agent.position + Vector3(0.0, 0.45, 0.0)
		var material := StandardMaterial3D.new()
		material.albedo_color = Color(0.78, 0.72, 0.39)
		material.roughness = 0.65
		visual.material_override = material
		add_child(visual)
		agent_visuals.append(visual)

func _build_camera() -> void:
	camera = Camera3D.new()
	camera.projection = Camera3D.PROJECTION_ORTHOGONAL
	camera.size = 24.0
	camera.position = Vector3(0.0, 18.0, 18.0)
	camera.rotation_degrees = Vector3(-45.0, 0.0, 0.0)
	add_child(camera)
	camera.current = true

func _unhandled_input(event: InputEvent) -> void:
	if event is InputEventMouseButton:
		if event.button_index == MOUSE_BUTTON_WHEEL_UP and event.pressed:
			camera.size = maxf(8.0, camera.size * 0.9)
		elif event.button_index == MOUSE_BUTTON_WHEEL_DOWN and event.pressed:
			camera.size = minf(42.0, camera.size * 1.1)
		elif event.button_index == MOUSE_BUTTON_LEFT:
			drag_active = event.pressed
			last_pointer_position = event.position
	elif event is InputEventMouseMotion and drag_active:
		_pan_camera(event.position - last_pointer_position)
		last_pointer_position = event.position
	elif event is InputEventScreenTouch:
		drag_active = event.pressed
		last_pointer_position = event.position
	elif event is InputEventScreenDrag and drag_active:
		_pan_camera(event.position - last_pointer_position)
		last_pointer_position = event.position

func _pan_camera(pointer_delta: Vector2) -> void:
	var scale_factor := camera.size * 0.002
	camera.position.x -= pointer_delta.x * scale_factor
	camera.position.z -= pointer_delta.y * scale_factor
