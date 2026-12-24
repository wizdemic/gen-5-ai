PRAGMA foreign_keys = ON;   -- per connection, so it must be set again here

INSERT INTO damage_class (id, identifier)
SELECT CAST(id AS INTEGER), identifier
FROM raw_move_damage_classes;

INSERT INTO type (id, identifier, name)
SELECT CAST(t.id AS INTEGER), t.identifier, n.name
FROM raw_types AS t
JOIN raw_type_names AS n
  ON n.type_id = t.id
 AND n.local_language_id = '9'                -- English; compared as TEXT because raw is TEXT
WHERE CAST(t.id AS INTEGER) BETWEEN 1 AND 17;  -- drops Fairy, Stellar, unknown, Shadow

INSERT INTO nature (id, identifier, name, increased_stat_id, decreased_stat_id)
SELECT CAST(r.id AS INTEGER),
       r.identifier,
       n.name,
       CASE WHEN r.increased_stat_id = r.decreased_stat_id THEN NULL
            ELSE CAST(r.increased_stat_id AS INTEGER) END,
       CASE WHEN r.increased_stat_id = r.decreased_stat_id THEN NULL
            ELSE CAST(r.decreased_stat_id AS INTEGER) END
FROM raw_natures AS r
JOIN raw_nature_names AS n
  ON n.nature_id = r.id
 AND n.local_language_id = '9';

INSERT INTO type_efficacy (attacking_type_id, defending_type_id, factor)
SELECT CAST(damage_type_id AS INTEGER),
       CAST(target_type_id AS INTEGER),
       CAST(damage_factor  AS INTEGER)
FROM raw_type_efficacy
WHERE CAST(damage_type_id AS INTEGER) BETWEEN 1 AND 17
  AND CAST(target_type_id AS INTEGER) BETWEEN 1 AND 17;

UPDATE type_efficacy
SET factor = (
    SELECT CAST(p.damage_factor AS INTEGER)
    FROM raw_type_efficacy_past AS p
    WHERE CAST(p.damage_type_id AS INTEGER) = type_efficacy.attacking_type_id
      AND CAST(p.target_type_id AS INTEGER) = type_efficacy.defending_type_id
      AND CAST(p.generation_id  AS INTEGER) >= 5
    ORDER BY CAST(p.generation_id AS INTEGER)
    LIMIT 1
)
WHERE EXISTS (
    SELECT 1
    FROM raw_type_efficacy_past AS p
    WHERE CAST(p.damage_type_id AS INTEGER) = type_efficacy.attacking_type_id
      AND CAST(p.target_type_id AS INTEGER) = type_efficacy.defending_type_id
      AND CAST(p.generation_id  AS INTEGER) >= 5
);

INSERT INTO move_target (id, identifier)
SELECT CAST(id AS INTEGER), identifier
FROM raw_move_targets;

INSERT INTO move_meta_category (id, identifier)
SELECT CAST(id AS INTEGER), identifier
FROM raw_move_meta_categories;

INSERT INTO learn_method (id, identifier)
SELECT CAST(id AS INTEGER), identifier
FROM raw_pokemon_move_methods
WHERE CAST(id as INTEGER) BETWEEN 1 AND 4;

INSERT INTO item_category (id, identifier)
SELECT CAST(id AS INTEGER), identifier
FROM raw_item_categories;

INSERT INTO item_fling_effect (id, identifier)
SELECT CAST(id AS INTEGER), identifier
FROM raw_item_fling_effects;

INSERT INTO ability (id, identifier, name)
SELECT CAST(a.id AS INTEGER), a.identifier, an.name
FROM raw_abilities AS a
JOIN raw_ability_names AS an
  ON an.ability_id = a.id
 AND an.local_language_id = '9'                -- English only: one row per ability
WHERE CAST(a.generation_id AS INTEGER) <= 5
  AND a.is_main_series = '1';                  -- drops the 60 Conquest abilities (ids 10001+)

CREATE TEMP TABLE move_change_after_bw AS
SELECT c.*, CAST(vg."order" AS INTEGER) AS vg_order
FROM raw_move_changelog AS c
JOIN raw_version_groups AS vg ON vg.id = c.changed_in_version_group_id
WHERE CAST(vg."order" AS INTEGER) >
      (SELECT CAST("order" AS INTEGER) FROM raw_version_groups WHERE identifier = 'black-white');

-- One row per Gen 5 move. Each changeable column: the earliest post-BW changelog value for that
-- column (a blank cell means "not changed in that row"), otherwise the current value.
CREATE TEMP TABLE gen5_move AS
SELECT
    CAST(m.id AS INTEGER) AS id,
    m.identifier,
    CAST(m.damage_class_id AS INTEGER) AS damage_class_id,
    COALESCE((SELECT CAST(c.type_id AS INTEGER) FROM move_change_after_bw c
              WHERE c.move_id = m.id AND c.type_id <> '' ORDER BY c.vg_order LIMIT 1),
             CAST(m.type_id AS INTEGER)) AS type_id,
    COALESCE((SELECT CAST(c.power AS INTEGER) FROM move_change_after_bw c
              WHERE c.move_id = m.id AND c.power <> '' ORDER BY c.vg_order LIMIT 1),
             CAST(NULLIF(m.power, '') AS INTEGER)) AS power,
    COALESCE((SELECT CAST(c.accuracy AS INTEGER) FROM move_change_after_bw c
              WHERE c.move_id = m.id AND c.accuracy <> '' ORDER BY c.vg_order LIMIT 1),
             CAST(NULLIF(m.accuracy, '') AS INTEGER)) AS accuracy,
    COALESCE((SELECT CAST(c.pp AS INTEGER) FROM move_change_after_bw c
              WHERE c.move_id = m.id AND c.pp <> '' ORDER BY c.vg_order LIMIT 1),
             CAST(m.pp AS INTEGER)) AS pp,
    COALESCE((SELECT CAST(c.priority AS INTEGER) FROM move_change_after_bw c
              WHERE c.move_id = m.id AND c.priority <> '' ORDER BY c.vg_order LIMIT 1),
             CAST(m.priority AS INTEGER)) AS priority,
    COALESCE((SELECT CAST(c.target_id AS INTEGER) FROM move_change_after_bw c
              WHERE c.move_id = m.id AND c.target_id <> '' ORDER BY c.vg_order LIMIT 1),
             CAST(m.target_id AS INTEGER)) AS target_id,
    COALESCE((SELECT CAST(c.effect_id AS INTEGER) FROM move_change_after_bw c
              WHERE c.move_id = m.id AND c.effect_id <> '' ORDER BY c.vg_order LIMIT 1),
             CAST(m.effect_id AS INTEGER)) AS effect_id,
    COALESCE((SELECT CAST(c.effect_chance AS INTEGER) FROM move_change_after_bw c
              WHERE c.move_id = m.id AND c.effect_chance <> '' ORDER BY c.vg_order LIMIT 1),
             CAST(NULLIF(m.effect_chance, '') AS INTEGER)) AS effect_chance
FROM raw_moves AS m
WHERE CAST(m.generation_id AS INTEGER) <= 5
  AND CAST(m.id AS INTEGER) < 10000;           -- drops Shadow moves

-- ---------------------------------------------------------------------------
-- d  move_effect, move_ailment: only ids that Gen 5 moves use
-- ---------------------------------------------------------------------------
INSERT INTO move_effect (id, short_effect)
SELECT CAST(p.move_effect_id AS INTEGER), p.short_effect
FROM raw_move_effect_prose AS p
WHERE p.local_language_id = '9'
  AND CAST(p.move_effect_id AS INTEGER) IN (SELECT effect_id FROM gen5_move);

-- 0 = none is not stored (move.ailment_id is NULL instead). -1 = unknown is kept for now:
-- tri-attack, telekinesis, smack-down (open decision, docs/schema-design.md).
INSERT INTO move_ailment (id, identifier)
SELECT CAST(a.id AS INTEGER), a.identifier
FROM raw_move_meta_ailments AS a
WHERE CAST(a.id AS INTEGER) <> 0
  AND a.id IN (SELECT mm.meta_ailment_id
               FROM raw_move_meta AS mm
               WHERE CAST(mm.move_id AS INTEGER) IN (SELECT id FROM gen5_move));

-- ---------------------------------------------------------------------------
-- e  pokemon: Gen 5 values per part, then pivot rows into columns
-- ---------------------------------------------------------------------------

-- Stats: a past row replaces ONE stat. Smallest past generation >= 5, otherwise current.
CREATE TEMP TABLE gen5_stat AS
SELECT CAST(s.pokemon_id AS INTEGER) AS pokemon_id,
       CAST(s.stat_id AS INTEGER)    AS stat_id,
       COALESCE((SELECT CAST(p.base_stat AS INTEGER)
                 FROM raw_pokemon_stats_past AS p
                 WHERE p.pokemon_id = s.pokemon_id AND p.stat_id = s.stat_id
                   AND CAST(p.generation_id AS INTEGER) >= 5
                 ORDER BY CAST(p.generation_id AS INTEGER) LIMIT 1),
                CAST(s.base_stat AS INTEGER)) AS base_stat
FROM raw_pokemon_stats AS s
WHERE CAST(s.pokemon_id AS INTEGER) BETWEEN 1 AND 649
  AND CAST(s.stat_id AS INTEGER) BETWEEN 1 AND 6;

-- Types: past rows replace the WHOLE type set (Clefairy's Gen 5 row is slot 1 Normal only).
CREATE TEMP TABLE gen5_type AS
WITH past_gen AS (
    SELECT pokemon_id, MIN(CAST(generation_id AS INTEGER)) AS g
    FROM raw_pokemon_types_past
    WHERE CAST(generation_id AS INTEGER) >= 5
    GROUP BY pokemon_id
)
SELECT CAST(p.pokemon_id AS INTEGER) AS pokemon_id,
       CAST(p.slot AS INTEGER)       AS slot,
       CAST(p.type_id AS INTEGER)    AS type_id
FROM raw_pokemon_types_past AS p
JOIN past_gen AS pg ON pg.pokemon_id = p.pokemon_id AND CAST(p.generation_id AS INTEGER) = pg.g
UNION ALL
SELECT CAST(t.pokemon_id AS INTEGER), CAST(t.slot AS INTEGER), CAST(t.type_id AS INTEGER)
FROM raw_pokemon_types AS t
WHERE t.pokemon_id NOT IN (SELECT pokemon_id FROM past_gen);

-- Abilities: a past row replaces ONE slot; a blank ability_id means the slot did not exist yet.
CREATE TEMP TABLE gen5_ability AS
WITH slots AS (
    SELECT pokemon_id, slot FROM raw_pokemon_abilities
    UNION
    SELECT pokemon_id, slot FROM raw_pokemon_abilities_past WHERE CAST(generation_id AS INTEGER) >= 5
)
SELECT CAST(s.pokemon_id AS INTEGER) AS pokemon_id,
       CAST(s.slot AS INTEGER)       AS slot,
       CASE
           WHEN EXISTS (SELECT 1 FROM raw_pokemon_abilities_past AS p
                        WHERE p.pokemon_id = s.pokemon_id AND p.slot = s.slot
                          AND CAST(p.generation_id AS INTEGER) >= 5)
           THEN (SELECT CAST(NULLIF(p.ability_id, '') AS INTEGER)
                 FROM raw_pokemon_abilities_past AS p
                 WHERE p.pokemon_id = s.pokemon_id AND p.slot = s.slot
                   AND CAST(p.generation_id AS INTEGER) >= 5
                 ORDER BY CAST(p.generation_id AS INTEGER) LIMIT 1)
           ELSE (SELECT CAST(a.ability_id AS INTEGER)
                 FROM raw_pokemon_abilities AS a
                 WHERE a.pokemon_id = s.pokemon_id AND a.slot = s.slot)
       END AS ability_id
FROM slots AS s
WHERE CAST(s.pokemon_id AS INTEGER) BETWEEN 1 AND 649;

-- Pivot: one row per Pokémon, MAX(CASE ...) picks the value for each column.
INSERT INTO pokemon (id, identifier, name, type1_id, type2_id,
                     hp, attack, defense, sp_attack, sp_defense, speed,
                     ability1_id, ability2_id, hidden_ability_id, gender_rate, weight)
SELECT CAST(p.id AS INTEGER),
       p.identifier,
       sn.name,
       (SELECT type_id FROM gen5_type t WHERE t.pokemon_id = CAST(p.id AS INTEGER) AND t.slot = 1),
       (SELECT type_id FROM gen5_type t WHERE t.pokemon_id = CAST(p.id AS INTEGER) AND t.slot = 2),
       (SELECT MAX(CASE WHEN stat_id = 1 THEN base_stat END) FROM gen5_stat s WHERE s.pokemon_id = CAST(p.id AS INTEGER)),
       (SELECT MAX(CASE WHEN stat_id = 2 THEN base_stat END) FROM gen5_stat s WHERE s.pokemon_id = CAST(p.id AS INTEGER)),
       (SELECT MAX(CASE WHEN stat_id = 3 THEN base_stat END) FROM gen5_stat s WHERE s.pokemon_id = CAST(p.id AS INTEGER)),
       (SELECT MAX(CASE WHEN stat_id = 4 THEN base_stat END) FROM gen5_stat s WHERE s.pokemon_id = CAST(p.id AS INTEGER)),
       (SELECT MAX(CASE WHEN stat_id = 5 THEN base_stat END) FROM gen5_stat s WHERE s.pokemon_id = CAST(p.id AS INTEGER)),
       (SELECT MAX(CASE WHEN stat_id = 6 THEN base_stat END) FROM gen5_stat s WHERE s.pokemon_id = CAST(p.id AS INTEGER)),
       (SELECT ability_id FROM gen5_ability a WHERE a.pokemon_id = CAST(p.id AS INTEGER) AND a.slot = 1),
       (SELECT ability_id FROM gen5_ability a WHERE a.pokemon_id = CAST(p.id AS INTEGER) AND a.slot = 2),
       (SELECT ability_id FROM gen5_ability a WHERE a.pokemon_id = CAST(p.id AS INTEGER) AND a.slot = 3),
       CAST(sp.gender_rate AS INTEGER),
       CAST(p.weight AS INTEGER)
FROM raw_pokemon AS p
JOIN raw_pokemon_species AS sp ON sp.id = p.species_id
JOIN raw_pokemon_species_names AS sn
  ON sn.pokemon_species_id = sp.id
 AND sn.local_language_id = '9'
WHERE CAST(p.id AS INTEGER) BETWEEN 1 AND 649   -- default forms only (form ids are 10001+)
  AND p.is_default = '1';

-- ---------------------------------------------------------------------------
-- f  move: Gen 5 values + move_meta + flags
-- ---------------------------------------------------------------------------
INSERT INTO move (id, identifier, name, type_id, damage_class_id, power, accuracy, pp, priority,
                  target_id, effect_id, effect_chance,
                  meta_category_id, ailment_id, ailment_chance, min_hits, max_hits, min_turns, max_turns,
                  drain, healing, crit_rate, flinch_chance, stat_chance,
                  is_contact, is_protectable, is_mirrorable, is_reflectable, is_snatchable, is_punch,
                  is_sound, is_heal, is_gravity_blocked, thaws_user, is_charge, is_recharge)
SELECT g.id, g.identifier, n.name, g.type_id, g.damage_class_id, g.power, g.accuracy, g.pp, g.priority,
       g.target_id, g.effect_id, g.effect_chance,
       CAST(mm.meta_category_id AS INTEGER),
       NULLIF(CAST(mm.meta_ailment_id AS INTEGER), 0),   -- 0 = none -> NULL
       CAST(mm.ailment_chance AS INTEGER),
       CAST(NULLIF(mm.min_hits, '')  AS INTEGER),
       CAST(NULLIF(mm.max_hits, '')  AS INTEGER),
       CAST(NULLIF(mm.min_turns, '') AS INTEGER),
       CAST(NULLIF(mm.max_turns, '') AS INTEGER),
       CAST(mm.drain AS INTEGER),
       CAST(mm.healing AS INTEGER),
       CAST(mm.crit_rate AS INTEGER),
       CAST(mm.flinch_chance AS INTEGER),
       CAST(mm.stat_chance AS INTEGER),
       -- flag ids from move_flags.csv; EXISTS returns 0 or 1
       EXISTS (SELECT 1 FROM raw_move_flag_map f WHERE CAST(f.move_id AS INTEGER) = g.id AND f.move_flag_id = '1'),   -- contact
       EXISTS (SELECT 1 FROM raw_move_flag_map f WHERE CAST(f.move_id AS INTEGER) = g.id AND f.move_flag_id = '4'),   -- protect
       EXISTS (SELECT 1 FROM raw_move_flag_map f WHERE CAST(f.move_id AS INTEGER) = g.id AND f.move_flag_id = '7'),   -- mirror
       EXISTS (SELECT 1 FROM raw_move_flag_map f WHERE CAST(f.move_id AS INTEGER) = g.id AND f.move_flag_id = '5'),   -- reflectable
       EXISTS (SELECT 1 FROM raw_move_flag_map f WHERE CAST(f.move_id AS INTEGER) = g.id AND f.move_flag_id = '6'),   -- snatch
       EXISTS (SELECT 1 FROM raw_move_flag_map f WHERE CAST(f.move_id AS INTEGER) = g.id AND f.move_flag_id = '8'),   -- punch
       EXISTS (SELECT 1 FROM raw_move_flag_map f WHERE CAST(f.move_id AS INTEGER) = g.id AND f.move_flag_id = '9'),   -- sound
       EXISTS (SELECT 1 FROM raw_move_flag_map f WHERE CAST(f.move_id AS INTEGER) = g.id AND f.move_flag_id = '13'),  -- heal
       EXISTS (SELECT 1 FROM raw_move_flag_map f WHERE CAST(f.move_id AS INTEGER) = g.id AND f.move_flag_id = '10'),  -- gravity
       EXISTS (SELECT 1 FROM raw_move_flag_map f WHERE CAST(f.move_id AS INTEGER) = g.id AND f.move_flag_id = '11'),  -- defrost
       EXISTS (SELECT 1 FROM raw_move_flag_map f WHERE CAST(f.move_id AS INTEGER) = g.id AND f.move_flag_id = '2'),   -- charge
       EXISTS (SELECT 1 FROM raw_move_flag_map f WHERE CAST(f.move_id AS INTEGER) = g.id AND f.move_flag_id = '3')    -- recharge
FROM gen5_move AS g
JOIN raw_move_meta AS mm ON CAST(mm.move_id AS INTEGER) = g.id
JOIN raw_move_names AS n
  ON CAST(n.move_id AS INTEGER) = g.id
 AND n.local_language_id = '9';

-- ---------------------------------------------------------------------------
-- g  move_stat_change: who is affected is inferred (PokéAPI does not record it)
--    damage-raise (7)            -> user, even for drops (Close Combat, Overheat)
--    target user / user-and-allies (7, 13) -> user (Swords Dance, Howl, Shell Smash, Stockpile)
--    everything else             -> target (Growl, Bubble Beam, Swagger, Memento, Defog)
-- ---------------------------------------------------------------------------
INSERT INTO move_stat_change (move_id, stat_id, change, affects)
SELECT g.id,
       CAST(s.stat_id AS INTEGER),
       CAST(s.change AS INTEGER),
       CASE
           WHEN m.meta_category_id = 7      THEN 'user'
           WHEN g.target_id IN (7, 13)      THEN 'user'
           ELSE 'target'
       END
FROM raw_move_meta_stat_changes AS s
JOIN gen5_move AS g ON g.id = CAST(s.move_id AS INTEGER)
JOIN move      AS m ON m.id = g.id
WHERE g.identifier <> 'rapid-spin';   -- its +1 Speed was added in Gen 8; this table has no history

-- ---------------------------------------------------------------------------
-- h  item, berry, machine, pokemon_move
-- ---------------------------------------------------------------------------

-- Gen 5 items: those with a Gen 5 game index.
INSERT INTO item (id, identifier, name, category_id, fling_power, fling_effect_id)
SELECT CAST(i.id AS INTEGER),
       i.identifier,
       n.name,
       CAST(i.category_id AS INTEGER),
       CAST(NULLIF(i.fling_power, '') AS INTEGER),
       CAST(NULLIF(i.fling_effect_id, '') AS INTEGER)
FROM raw_items AS i
JOIN raw_item_names AS n
  ON n.item_id = i.id
 AND n.local_language_id = '9'
WHERE i.id IN (SELECT item_id FROM raw_item_game_indices WHERE generation_id = '5');

INSERT INTO berry (item_id, natural_gift_power, natural_gift_type_id)
SELECT CAST(b.item_id AS INTEGER),
       CAST(b.natural_gift_power AS INTEGER),
       CAST(b.natural_gift_type_id AS INTEGER)
FROM raw_berries AS b
WHERE CAST(b.item_id AS INTEGER) IN (SELECT id FROM item);

-- BW TMs and HMs (version group 11).
INSERT INTO machine (machine_number, item_id, move_id)
SELECT CAST(machine_number AS INTEGER), CAST(item_id AS INTEGER), CAST(move_id AS INTEGER)
FROM raw_machines
WHERE version_group_id = '11';

-- BW learnsets. DISTINCT: the PK has no "order" column, so identical rows collapse into one.
INSERT INTO pokemon_move (pokemon_id, move_id, learn_method_id, level)
SELECT DISTINCT CAST(pokemon_id AS INTEGER),
                CAST(move_id AS INTEGER),
                CAST(pokemon_move_method_id AS INTEGER),
                CAST(level AS INTEGER)
FROM raw_pokemon_moves
WHERE version_group_id = '11'
  AND CAST(pokemon_move_method_id AS INTEGER) BETWEEN 1 AND 4
  AND CAST(pokemon_id AS INTEGER) IN (SELECT id FROM pokemon);

-- ---------------------------------------------------------------------------
-- i  build_info (the PokéAPI commit is added by the build script, which can run git)
-- ---------------------------------------------------------------------------
INSERT INTO build_info (key, value) VALUES
    ('schema_version', '1'),
    ('game', 'black-white'),
    ('built_at', datetime('now'));

DROP TABLE move_change_after_bw;
DROP TABLE gen5_move;
DROP TABLE gen5_stat;
DROP TABLE gen5_type;
DROP TABLE gen5_ability;