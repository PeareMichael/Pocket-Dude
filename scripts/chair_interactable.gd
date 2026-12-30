extends StaticBody3D

func _ready() -> void:
	add_to_group("world_lab_interactable")
	add_to_group("world_lab_chair")

func can_interact(actor: CharacterBody3D) -> bool:
	var seated_chair = actor.get("seated_chair")
	return seated_chair == null or seated_chair == self

func get_interaction_prompt(actor: CharacterBody3D) -> String:
	return "◉  STAND UP" if actor.get("seated_chair") == self else "◉  SIT"

func interact(actor: CharacterBody3D) -> void:
	if actor.get("seated_chair") == self:
		actor.stand_up()
	elif actor.get("seated_chair") == null:
		actor.sit_on(self)
