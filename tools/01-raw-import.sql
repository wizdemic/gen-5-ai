.mode csv
-- versions (for filtering everything)
.import pokeapi/data/v2/csv/versions.csv raw_versions
.import pokeapi/data/v2/csv/version_groups.csv raw_version_groups
.import pokeapi/data/v2/csv/generations.csv raw_generations
-- types
.import pokeapi/data/v2/csv/types.csv raw_types
.import pokeapi/data/v2/csv/type_efficacy.csv raw_type_efficacy
.import pokeapi/data/v2/csv/type_efficacy_past.csv raw_type_efficacy_past
-- stats
.import pokeapi/data/v2/csv/stats.csv raw_stats
-- species
.import pokeapi/data/v2/csv/pokemon_species.csv raw_pokemon_species
-- battle variants
.import pokeapi/data/v2/csv/pokemon.csv raw_pokemon
-- base stats
.import pokeapi/data/v2/csv/pokemon_stats.csv raw_pokemon_stats
.import pokeapi/data/v2/csv/pokemon_stats_past.csv raw_pokemon_stats_past
-- typings
.import pokeapi/data/v2/csv/pokemon_types.csv raw_pokemon_types
.import pokeapi/data/v2/csv/pokemon_types_past.csv raw_pokemon_types_past
-- abilities
.import pokeapi/data/v2/csv/abilities.csv raw_abilities
.import pokeapi/data/v2/csv/pokemon_abilities.csv raw_pokemon_abilities
.import pokeapi/data/v2/csv/pokemon_abilities_past.csv raw_pokemon_abilities_past
-- moves
.import pokeapi/data/v2/csv/moves.csv raw_moves
.import pokeapi/data/v2/csv/move_changelog.csv raw_move_changelog
-- move details
.import pokeapi/data/v2/csv/move_meta.csv raw_move_meta
.import pokeapi/data/v2/csv/move_meta_stat_changes.csv raw_move_meta_stat_changes
.import pokeapi/data/v2/csv/move_flag_map.csv raw_move_flag_map
.import pokeapi/data/v2/csv/move_flags.csv raw_move_flags
.import pokeapi/data/v2/csv/move_targets.csv raw_move_targets
.import pokeapi/data/v2/csv/move_damage_classes.csv raw_move_damage_classes
.import pokeapi/data/v2/csv/move_meta_ailments.csv raw_move_meta_ailments
.import pokeapi/data/v2/csv/move_meta_categories.csv raw_move_meta_categories
-- natures
.import pokeapi/data/v2/csv/natures.csv raw_natures
-- items
.import pokeapi/data/v2/csv/items.csv raw_items
.import pokeapi/data/v2/csv/item_game_indices.csv raw_item_game_indices
.import pokeapi/data/v2/csv/item_categories.csv raw_item_categories
.import pokeapi/data/v2/csv/item_pockets.csv raw_item_pockets
.import pokeapi/data/v2/csv/item_flag_map.csv raw_item_flag_map
.import pokeapi/data/v2/csv/item_flags.csv raw_item_flags
.import pokeapi/data/v2/csv/berries.csv raw_berries
-- genders
.import pokeapi/data/v2/csv/genders.csv raw_genders
-- display names (filter to English, local_language_id = 9, when cleaning)
.import pokeapi/data/v2/csv/type_names.csv raw_type_names
.import pokeapi/data/v2/csv/pokemon_species_names.csv raw_pokemon_species_names
.import pokeapi/data/v2/csv/ability_names.csv raw_ability_names
.import pokeapi/data/v2/csv/move_names.csv raw_move_names
.import pokeapi/data/v2/csv/nature_names.csv raw_nature_names
.import pokeapi/data/v2/csv/item_names.csv raw_item_names
-- move effect descriptions
.import pokeapi/data/v2/csv/move_effect_prose.csv raw_move_effect_prose
-- learnsets
.import pokeapi/data/v2/csv/pokemon_moves.csv raw_pokemon_moves
.import pokeapi/data/v2/csv/pokemon_move_methods.csv raw_pokemon_move_methods
-- TMs / HMs
.import pokeapi/data/v2/csv/machines.csv raw_machines
-- fling effects
.import pokeapi/data/v2/csv/item_fling_effects.csv raw_item_fling_effects
