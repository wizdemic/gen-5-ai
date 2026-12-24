-- Cleaned Gen 5 (Black/White) reference schema.
-- Tables are created in dependency order so every foreign key points to an existing table.
-- Booleans are INTEGER 0/1. Stat ids follow the Java Stat enum (1 hp .. 8 evasion).

PRAGMA foreign_keys = ON;

-- ---------------------------------------------------------------------------
-- Types
-- ---------------------------------------------------------------------------

-- type table
CREATE TABLE type (
    id          INTEGER PRIMARY KEY CHECK (id BETWEEN 1 AND 17),
    identifier  TEXT    NOT NULL UNIQUE,
    name        TEXT    NOT NULL
) STRICT;

-- type efficacy table
CREATE TABLE type_efficacy (
    attacking_type_id  INTEGER NOT NULL REFERENCES type (id),
    defending_type_id  INTEGER NOT NULL REFERENCES type (id),
    factor             INTEGER NOT NULL CHECK (factor IN (0, 50, 100, 200)),
    PRIMARY KEY (attacking_type_id, defending_type_id)
) STRICT;

-- ---------------------------------------------------------------------------
-- Move lookups
-- ---------------------------------------------------------------------------

-- damage table
CREATE TABLE damage_class (
    id          INTEGER PRIMARY KEY CHECK (id BETWEEN 1 AND 3),
    identifier  TEXT    NOT NULL UNIQUE
) STRICT;

-- move target table
CREATE TABLE move_target (
    id          INTEGER PRIMARY KEY,
    identifier  TEXT    NOT NULL UNIQUE
) STRICT;

-- move effect table
-- id is PokéAPI's effect id (the guide's Move Effect number + 1)
CREATE TABLE move_effect (
    id            INTEGER PRIMARY KEY,
    short_effect  TEXT    NOT NULL
) STRICT;

-- move meta category table
CREATE TABLE move_meta_category (
    id          INTEGER PRIMARY KEY,
    identifier  TEXT    NOT NULL UNIQUE
) STRICT;

-- move ailment table
CREATE TABLE move_ailment (
    id          INTEGER PRIMARY KEY CHECK (id <> 0),
    identifier  TEXT    NOT NULL UNIQUE
) STRICT;

-- ---------------------------------------------------------------------------
-- Pokémon
-- ---------------------------------------------------------------------------

-- ability table
CREATE TABLE ability (
    id          INTEGER PRIMARY KEY,
    identifier  TEXT    NOT NULL UNIQUE,
    name        TEXT    NOT NULL
) STRICT;

-- pokemon table
CREATE TABLE pokemon (
    id                 INTEGER PRIMARY KEY CHECK (id BETWEEN 1 AND 649),
    identifier         TEXT    NOT NULL UNIQUE,
    name               TEXT    NOT NULL,
    type1_id           INTEGER NOT NULL REFERENCES type (id),
    type2_id           INTEGER          REFERENCES type (id),
    hp                 INTEGER NOT NULL CHECK (hp         > 0),
    attack             INTEGER NOT NULL CHECK (attack     > 0),
    defense            INTEGER NOT NULL CHECK (defense    > 0),
    sp_attack          INTEGER NOT NULL CHECK (sp_attack  > 0),
    sp_defense         INTEGER NOT NULL CHECK (sp_defense > 0),
    speed              INTEGER NOT NULL CHECK (speed      > 0),
    ability1_id        INTEGER NOT NULL REFERENCES ability (id),
    ability2_id        INTEGER          REFERENCES ability (id),
    hidden_ability_id  INTEGER          REFERENCES ability (id),
    gender_rate        INTEGER NOT NULL CHECK (gender_rate BETWEEN -1 AND 8),  -- eighths female, -1 genderless
    weight             INTEGER NOT NULL CHECK (weight > 0),                    -- hectograms
    CHECK (type2_id IS NULL OR type2_id <> type1_id)
) STRICT;

-- learn method table
CREATE TABLE learn_method (
    id          INTEGER PRIMARY KEY CHECK (id BETWEEN 1 AND 4),
    identifier  TEXT    NOT NULL UNIQUE
) STRICT;

-- ---------------------------------------------------------------------------
-- Moves
-- ---------------------------------------------------------------------------

-- move table
CREATE TABLE move (
    id                  INTEGER PRIMARY KEY,
    identifier          TEXT    NOT NULL UNIQUE,
    name                TEXT    NOT NULL,
    type_id             INTEGER NOT NULL REFERENCES type (id),
    damage_class_id     INTEGER NOT NULL REFERENCES damage_class (id),
    power               INTEGER CHECK (power > 0),                    -- NULL: status or calculated power
    accuracy            INTEGER CHECK (accuracy BETWEEN 1 AND 100),   -- NULL: never misses
    pp                  INTEGER NOT NULL CHECK (pp > 0),
    priority            INTEGER NOT NULL CHECK (priority BETWEEN -7 AND 5),
    target_id           INTEGER NOT NULL REFERENCES move_target (id),
    effect_id           INTEGER NOT NULL REFERENCES move_effect (id),
    effect_chance       INTEGER CHECK (effect_chance BETWEEN 1 AND 100),

    -- from move_meta
    meta_category_id    INTEGER NOT NULL REFERENCES move_meta_category (id),
    ailment_id          INTEGER          REFERENCES move_ailment (id),  -- NULL: no ailment
    ailment_chance      INTEGER NOT NULL CHECK (ailment_chance BETWEEN 0 AND 100),
    min_hits            INTEGER CHECK (min_hits > 0),
    max_hits            INTEGER CHECK (max_hits > 0),
    min_turns           INTEGER CHECK (min_turns > 0),
    max_turns           INTEGER CHECK (max_turns > 0),
    drain               INTEGER NOT NULL CHECK (drain BETWEEN -100 AND 100),  -- negative: recoil
    healing             INTEGER NOT NULL CHECK (healing BETWEEN -100 AND 100),
    crit_rate           INTEGER NOT NULL CHECK (crit_rate >= 0),              -- stage bonus
    flinch_chance       INTEGER NOT NULL CHECK (flinch_chance BETWEEN 0 AND 100),
    stat_chance         INTEGER NOT NULL CHECK (stat_chance BETWEEN 0 AND 100), -- 0: always (status moves)

    -- from move_flag_map (Gen 5 relevant flags only)
    is_contact          INTEGER NOT NULL DEFAULT 0 CHECK (is_contact         IN (0, 1)),
    is_protectable      INTEGER NOT NULL DEFAULT 0 CHECK (is_protectable     IN (0, 1)),
    is_mirrorable       INTEGER NOT NULL DEFAULT 0 CHECK (is_mirrorable      IN (0, 1)),
    is_reflectable      INTEGER NOT NULL DEFAULT 0 CHECK (is_reflectable     IN (0, 1)),
    is_snatchable       INTEGER NOT NULL DEFAULT 0 CHECK (is_snatchable      IN (0, 1)),
    is_punch            INTEGER NOT NULL DEFAULT 0 CHECK (is_punch           IN (0, 1)),
    is_sound            INTEGER NOT NULL DEFAULT 0 CHECK (is_sound           IN (0, 1)),
    is_heal             INTEGER NOT NULL DEFAULT 0 CHECK (is_heal            IN (0, 1)),
    is_gravity_blocked  INTEGER NOT NULL DEFAULT 0 CHECK (is_gravity_blocked IN (0, 1)),
    thaws_user          INTEGER NOT NULL DEFAULT 0 CHECK (thaws_user         IN (0, 1)),
    is_charge           INTEGER NOT NULL DEFAULT 0 CHECK (is_charge          IN (0, 1)),
    is_recharge         INTEGER NOT NULL DEFAULT 0 CHECK (is_recharge        IN (0, 1)),

    CHECK ((min_hits  IS NULL) = (max_hits  IS NULL) AND (min_hits  IS NULL OR min_hits  <= max_hits)),
    CHECK ((min_turns IS NULL) = (max_turns IS NULL) AND (min_turns IS NULL OR min_turns <= max_turns))
) STRICT;

-- move state change table
CREATE TABLE move_stat_change (
    move_id  INTEGER NOT NULL REFERENCES move (id),
    stat_id  INTEGER NOT NULL CHECK (stat_id BETWEEN 2 AND 8),     -- attack .. evasion
    change   INTEGER NOT NULL CHECK (change BETWEEN -6 AND 6 AND change <> 0),
    affects  TEXT    NOT NULL CHECK (affects IN ('user', 'target')),
    PRIMARY KEY (move_id, stat_id)
) STRICT;

-- pokemon move table
CREATE TABLE pokemon_move (
    pokemon_id       INTEGER NOT NULL REFERENCES pokemon (id),
    move_id          INTEGER NOT NULL REFERENCES move (id),
    learn_method_id  INTEGER NOT NULL REFERENCES learn_method (id),
    level            INTEGER NOT NULL CHECK (level BETWEEN 0 AND 100),  -- 0 unless level-up
    PRIMARY KEY (pokemon_id, move_id, learn_method_id, level)
) STRICT;

-- ---------------------------------------------------------------------------
-- Natures
-- ---------------------------------------------------------------------------

-- nature table
CREATE TABLE nature (
    id                 INTEGER PRIMARY KEY,
    identifier         TEXT    NOT NULL UNIQUE,
    name               TEXT    NOT NULL,
    increased_stat_id  INTEGER CHECK (increased_stat_id BETWEEN 2 AND 6),
    decreased_stat_id  INTEGER CHECK (decreased_stat_id BETWEEN 2 AND 6),
    CHECK (
        (increased_stat_id IS NULL AND decreased_stat_id IS NULL)
        OR (increased_stat_id IS NOT NULL AND decreased_stat_id IS NOT NULL
            AND increased_stat_id <> decreased_stat_id)
    )
) STRICT;

-- ---------------------------------------------------------------------------
-- Items
-- ---------------------------------------------------------------------------

-- item category table
CREATE TABLE item_category (
    id          INTEGER PRIMARY KEY,
    identifier  TEXT    NOT NULL UNIQUE
) STRICT;

-- item fling effect table
CREATE TABLE item_fling_effect (
    id          INTEGER PRIMARY KEY,
    identifier  TEXT    NOT NULL UNIQUE
) STRICT;

-- item table
CREATE TABLE item (
    id               INTEGER PRIMARY KEY,
    identifier       TEXT    NOT NULL UNIQUE,
    name             TEXT    NOT NULL,
    category_id      INTEGER NOT NULL REFERENCES item_category (id),
    fling_power      INTEGER CHECK (fling_power > 0),                 -- NULL: cannot be flung
    fling_effect_id  INTEGER REFERENCES item_fling_effect (id)
) STRICT;

-- berry table
CREATE TABLE berry (
    item_id               INTEGER PRIMARY KEY REFERENCES item (id),
    natural_gift_power    INTEGER NOT NULL CHECK (natural_gift_power > 0),
    natural_gift_type_id  INTEGER NOT NULL REFERENCES type (id)
) STRICT;

-- TM/HM table
-- TM01-95 = 1-95, HM01-06 = 101-106
CREATE TABLE machine (
    machine_number  INTEGER PRIMARY KEY
                    CHECK (machine_number BETWEEN 1 AND 95 OR machine_number BETWEEN 101 AND 106),
    item_id         INTEGER NOT NULL UNIQUE REFERENCES item (id),
    move_id         INTEGER NOT NULL REFERENCES move (id)
) STRICT;

-- ---------------------------------------------------------------------------
-- Build metadata
-- ---------------------------------------------------------------------------

-- e.g. pokeapi_commit, schema_version, built_at
CREATE TABLE build_info (
    key    TEXT PRIMARY KEY,
    value  TEXT NOT NULL
) STRICT;
