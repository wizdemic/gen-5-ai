import java.util.List;

/**
 * Traits shared by every Pokemon of a species. Values are Black/White, taken
 * from data/gen5.db.
 *
 * Order: name, type 1, type 2, HP, Attack, Defence, Sp. Atk, Sp. Def, Speed,
 * ability slot 1, ability slot 2, gender rate, weight, evolves from, evolution
 * level
 */
public enum Species {
        // Starters
        SNIVY("Snivy", Type.GRASS, null, 45, 45, 55, 45, 55, 63,
                        Ability.OVERGROW, null, 1, 81, null, 0),
        SERVINE("Servine", Type.GRASS, null, 60, 60, 75, 60, 75, 83,
                        Ability.OVERGROW, null, 1, 160, SNIVY, 17),
        TEPIG("Tepig", Type.FIRE, null, 65, 63, 45, 45, 45, 45,
                        Ability.BLAZE, null, 1, 99, null, 0),
        PIGNITE("Pignite", Type.FIRE, Type.FIGHTING, 90, 93, 55, 70, 55, 55,
                        Ability.BLAZE, null, 1, 555, TEPIG, 17),
        OSHAWOTT("Oshawott", Type.WATER, null, 55, 55, 45, 63, 45, 45,
                        Ability.TORRENT, null, 1, 59, null, 0),
        DEWOTT("Dewott", Type.WATER, null, 75, 75, 60, 83, 60, 60,
                        Ability.TORRENT, null, 1, 245, OSHAWOTT, 17),

        // Routes 1-3 and the Dreamyard
        PATRAT("Patrat", Type.NORMAL, null, 45, 55, 39, 35, 39, 42,
                        Ability.RUN_AWAY, Ability.KEEN_EYE, 4, 116, null, 0),
        WATCHOG("Watchog", Type.NORMAL, null, 60, 85, 69, 60, 69, 77,
                        Ability.ILLUMINATE, Ability.KEEN_EYE, 4, 270, PATRAT, 20),
        LILLIPUP("Lillipup", Type.NORMAL, null, 45, 60, 45, 25, 45, 55,
                        Ability.VITAL_SPIRIT, Ability.PICKUP, 4, 41, null, 0),
        HERDIER("Herdier", Type.NORMAL, null, 65, 80, 65, 35, 65, 60,
                        Ability.INTIMIDATE, Ability.SAND_RUSH, 4, 147, LILLIPUP, 16),
        PURRLOIN("Purrloin", Type.DARK, null, 41, 50, 37, 50, 37, 66,
                        Ability.LIMBER, Ability.UNBURDEN, 4, 101, null, 0),
        LIEPARD("Liepard", Type.DARK, null, 64, 88, 50, 88, 50, 106,
                        Ability.LIMBER, Ability.UNBURDEN, 4, 375, PURRLOIN, 20),
        PANSAGE("Pansage", Type.GRASS, null, 50, 53, 48, 53, 48, 64,
                        Ability.GLUTTONY, null, 1, 105, null, 0),
        PANSEAR("Pansear", Type.FIRE, null, 50, 53, 48, 53, 48, 64,
                        Ability.GLUTTONY, null, 1, 110, null, 0),
        PANPOUR("Panpour", Type.WATER, null, 50, 53, 48, 53, 48, 64,
                        Ability.GLUTTONY, null, 1, 135, null, 0),
        MUNNA("Munna", Type.PSYCHIC, null, 76, 25, 45, 67, 55, 24,
                        Ability.FOREWARN, Ability.SYNCHRONIZE, 4, 233, null, 0),
        MUSHARNA("Musharna", Type.PSYCHIC, null, 116, 55, 85, 107, 95, 29,
                        Ability.FOREWARN, Ability.SYNCHRONIZE, 4, 605, MUNNA, 0), // Moon Stone
        PIDOVE("Pidove", Type.NORMAL, Type.FLYING, 50, 55, 50, 36, 30, 43,
                        Ability.BIG_PECKS, Ability.SUPER_LUCK, 4, 21, null, 0),
        BLITZLE("Blitzle", Type.ELECTRIC, null, 45, 60, 32, 50, 32, 76,
                        Ability.LIGHTNING_ROD, Ability.MOTOR_DRIVE, 4, 298, null, 0),

        // Wellspring Cave
        ROGGENROLA("Roggenrola", Type.ROCK, null, 55, 75, 85, 25, 25, 15,
                        Ability.STURDY, null, 4, 180, null, 0),
        WOOBAT("Woobat", Type.PSYCHIC, Type.FLYING, 55, 45, 43, 55, 43, 72,
                        Ability.UNAWARE, Ability.KLUTZ, 4, 21, null, 0),
        SWOOBAT("Swoobat", Type.PSYCHIC, Type.FLYING, 67, 57, 55, 77, 55, 114,
                        Ability.UNAWARE, Ability.KLUTZ, 4, 105, WOOBAT, 0), // friendship
        DRILBUR("Drilbur", Type.GROUND, null, 60, 85, 40, 30, 45, 68,
                        Ability.SAND_RUSH, Ability.SAND_FORCE, 4, 85, null, 0),

        // Shaking grass
        AUDINO("Audino", Type.NORMAL, null, 103, 60, 86, 60, 86, 50,
                        Ability.HEALER, Ability.REGENERATOR, 4, 310, null, 0),

        // Outer Pinwheel Forest
        TIMBURR("Timburr", Type.FIGHTING, null, 75, 80, 55, 25, 35, 35,
                        Ability.GUTS, Ability.SHEER_FORCE, 2, 125, null, 0),
        TYMPOLE("Tympole", Type.WATER, null, 50, 50, 40, 50, 40, 64,
                        Ability.SWIFT_SWIM, Ability.HYDRATION, 4, 45, null, 0),
        THROH("Throh", Type.FIGHTING, null, 120, 100, 85, 30, 85, 45,
                        Ability.GUTS, Ability.INNER_FOCUS, 0, 555, null, 0),
        SAWK("Sawk", Type.FIGHTING, null, 75, 125, 75, 30, 75, 85,
                        Ability.STURDY, Ability.INNER_FOCUS, 0, 510, null, 0);

        private final String displayName;
        private final Type type1;
        private final Type type2; // null if single-typed
        private final int baseHp;
        private final int baseAttack;
        private final int baseDefence;
        private final int baseSpAttack;
        private final int baseSpDefence;
        private final int baseSpeed;
        private final Ability ability1;
        private final Ability ability2; // null if the species has only one
        private final int genderRate; // chance of female, in eighths: 0 = always male, 4 = 50%
        private final int weight; // hectograms: 116 = 11.6 kg
        private final Species evolvesFrom; // null if it is the first in its line
        private final int evolutionLevel; // 0 if it doesn't evolve into this by level

        Species(String displayName, Type type1, Type type2,
                        int baseHp, int baseAttack, int baseDefence,
                        int baseSpAttack, int baseSpDefence, int baseSpeed,
                        Ability ability1, Ability ability2, int genderRate, int weight,
                        Species evolvesFrom, int evolutionLevel) {
                this.displayName = displayName;
                this.type1 = type1;
                this.type2 = type2;
                this.baseHp = baseHp;
                this.baseAttack = baseAttack;
                this.baseDefence = baseDefence;
                this.baseSpAttack = baseSpAttack;
                this.baseSpDefence = baseSpDefence;
                this.baseSpeed = baseSpeed;
                this.ability1 = ability1;
                this.ability2 = ability2;
                this.genderRate = genderRate;
                this.weight = weight;
                this.evolvesFrom = evolvesFrom;
                this.evolutionLevel = evolutionLevel;
        }

        public String getDisplayName() {
                return displayName;
        }

        public Type getType1() {
                return type1;
        }

        public Type getType2() {
                return type2;
        }

        public Ability getAbility1() {
                return ability1;
        }

        public Ability getAbility2() {
                return ability2;
        }

        public int getGenderRate() {
                return genderRate;
        }

        public int getWeight() {
                return weight;
        }

        public Species getEvolvesFrom() {
                return evolvesFrom;
        }

        public int getEvolutionLevel() {
                return evolutionLevel;
        }

        public int getBaseStat(StatType stat) {
                switch (stat) {
                        case HP:
                                return baseHp;
                        case ATTACK:
                                return baseAttack;
                        case DEFENCE:
                                return baseDefence;
                        case SPATTACK:
                                return baseSpAttack;
                        case SPDEFENCE:
                                return baseSpDefence;
                        case SPEED:
                                return baseSpeed;
                        default:
                                throw new IllegalArgumentException("Unknown stat: " + stat);
                }
        }

        /**
         * First Pokemon in the evolutionary line. Two species with the same one break
         * the dupes clause.
         */
        public Species getFirstInLine() {
                Species first = this;
                while (first.evolvesFrom != null) {
                        first = first.evolvesFrom;
                }
                return first;
        }

        public List<Ability> getAbilities() {
                if (ability2 == null) {
                        return List.of(ability1);
                } else {
                        return List.of(ability1, ability2);
                }
        }
}
