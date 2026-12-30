extends RigidBody3D

@export var graspable := true

func _ready() -> void:
	add_to_group("world_lab_grabbable")

func can_be_grabbed(_actor: Node) -> bool:
	return graspable

func on_grabbed(_actor: Node) -> void:
	pass

func on_released(_actor: Node) -> void:
	pass
