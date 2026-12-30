extends StaticBody3D

func _ready() -> void:
	add_to_group("world_lab_interactable")
	add_to_group("world_lab_chair")

func can_interact(actor: CharacterBody3D) -> bool:
	return actor.seated_chair == null or actor.seated_chair == self

func get_interaction_prompt(actor: CharacterBody3D) -> String:
	return "◉  STAND UP" if actor.seated_chair == self else "◉  SIT"

func interact(actor: CharacterBody3D) -> void:
	if actor.seated_chair == self:
		actor.stand_up()
	elif actor.seated_chair == null:
		actor.sit_on(self)
