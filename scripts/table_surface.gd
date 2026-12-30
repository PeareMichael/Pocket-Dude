extends StaticBody3D

const TOP_HEIGHT := 0.88
const TOP_HALF_EXTENTS := Vector2(0.78, 0.52)

func _ready() -> void:
	add_to_group("world_lab_support_surface")

func get_placement_position(hit_position: Vector3, held_object: Node3D) -> Vector3:
	var half_height := 0.12
	var collision := held_object.get_node_or_null("CollisionShape3D")
	if collision != null and collision.shape is CylinderShape3D:
		half_height = collision.shape.height * 0.5
	var local_hit := to_local(hit_position)
	local_hit.x = clampf(local_hit.x, -TOP_HALF_EXTENTS.x + 0.12, TOP_HALF_EXTENTS.x - 0.12)
	local_hit.z = clampf(local_hit.z, -TOP_HALF_EXTENTS.y + 0.12, TOP_HALF_EXTENTS.y - 0.12)
	return to_global(Vector3(local_hit.x, TOP_HEIGHT + half_height, local_hit.z))
