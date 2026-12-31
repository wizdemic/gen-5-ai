import java.util.*;

/** Level-up moves each species can know by level 20 (Black and White). */
public class Learnsets {
    private static final Map<Species, List<Move>> LEARNSETS = new EnumMap<>(Species.class);

    static {
        // Starters
        add(Species.SNIVY, Move.TACKLE, Move.LEER, Move.VINE_WHIP, Move.WRAP, Move.GROWTH,
                Move.LEAF_TORNADO, Move.LEECH_SEED);
        addEvolved(Species.SERVINE);
        add(Species.TEPIG, Move.TACKLE, Move.TAIL_WHIP, Move.EMBER, Move.ODOR_SLEUTH,
                Move.DEFENSE_CURL, Move.FLAME_CHARGE, Move.SMOG);
        addEvolved(Species.PIGNITE, Move.ARM_THRUST);
        add(Species.OSHAWOTT, Move.TACKLE, Move.TAIL_WHIP, Move.WATER_GUN, Move.WATER_SPORT,
                Move.FOCUS_ENERGY, Move.RAZOR_SHELL, Move.FURY_CUTTER);
        addEvolved(Species.DEWOTT);

        // Routes 1-3 and the Dreamyard
        add(Species.PATRAT, Move.TACKLE, Move.LEER, Move.BITE, Move.BIDE, Move.DETECT,
                Move.SAND_ATTACK, Move.CRUNCH, Move.HYPNOSIS);
        addEvolved(Species.WATCHOG, Move.CONFUSE_RAY);
        add(Species.LILLIPUP, Move.TACKLE, Move.LEER, Move.ODOR_SLEUTH, Move.BITE,
                Move.HELPING_HAND, Move.TAKE_DOWN, Move.WORK_UP);
        addEvolved(Species.HERDIER);
        add(Species.PURRLOIN, Move.SCRATCH, Move.GROWL, Move.ASSIST, Move.SAND_ATTACK,
                Move.FURY_SWIPES, Move.PURSUIT, Move.TORMENT);
        addEvolved(Species.LIEPARD);
        add(Species.PANSAGE, Move.SCRATCH, Move.LEER, Move.LICK, Move.VINE_WHIP,
                Move.FURY_SWIPES, Move.LEECH_SEED, Move.BITE);
        add(Species.PANSEAR, Move.SCRATCH, Move.LEER, Move.LICK, Move.INCINERATE,
                Move.FURY_SWIPES, Move.YAWN, Move.BITE);
        add(Species.PANPOUR, Move.SCRATCH, Move.LEER, Move.LICK, Move.WATER_GUN,
                Move.FURY_SWIPES, Move.WATER_SPORT, Move.BITE);
        add(Species.MUNNA, Move.DEFENSE_CURL, Move.PSYWAVE, Move.LUCKY_CHANT, Move.YAWN,
                Move.PSYBEAM, Move.IMPRISON, Move.MOONLIGHT, Move.HYPNOSIS);
        // Not addEvolved: Musharna is caught wild, so it never had Munna's moves
        add(Species.MUSHARNA, Move.PSYBEAM, Move.HYPNOSIS, Move.DEFENSE_CURL, Move.LUCKY_CHANT);
        add(Species.PIDOVE, Move.GUST, Move.GROWL, Move.LEER, Move.QUICK_ATTACK,
                Move.AIR_CUTTER, Move.ROOST);
        add(Species.BLITZLE, Move.QUICK_ATTACK, Move.TAIL_WHIP, Move.CHARGE, Move.SHOCK_WAVE,
                Move.THUNDER_WAVE, Move.FLAME_CHARGE);
        add(Species.AUDINO, Move.POUND, Move.GROWL, Move.HELPING_HAND, Move.REFRESH,
                Move.DOUBLE_SLAP, Move.ATTRACT, Move.SECRET_POWER);

        // Wellspring Cave
        add(Species.ROGGENROLA, Move.TACKLE, Move.HARDEN, Move.SAND_ATTACK, Move.HEADBUTT,
                Move.ROCK_BLAST, Move.MUD_SLAP, Move.IRON_DEFENSE);
        add(Species.WOOBAT, Move.CONFUSION, Move.ODOR_SLEUTH, Move.GUST, Move.ASSURANCE,
                Move.HEART_STAMP, Move.IMPRISON);
        addEvolved(Species.SWOOBAT);
        add(Species.DRILBUR, Move.SCRATCH, Move.MUD_SPORT, Move.RAPID_SPIN, Move.MUD_SLAP,
                Move.FURY_SWIPES, Move.METAL_CLAW, Move.DIG);

        // Outer Pinwheel Forest
        add(Species.TIMBURR, Move.POUND, Move.LEER, Move.FOCUS_ENERGY, Move.BIDE,
                Move.LOW_KICK, Move.ROCK_THROW, Move.WAKE_UP_SLAP);
        add(Species.TYMPOLE, Move.GROWL, Move.BUBBLE, Move.SUPERSONIC, Move.ROUND,
                Move.BUBBLE_BEAM, Move.MUD_SHOT, Move.AQUA_RING);
        add(Species.THROH, Move.BIND, Move.LEER, Move.BIDE, Move.FOCUS_ENERGY,
                Move.SEISMIC_TOSS, Move.VITAL_THROW);
        add(Species.SAWK, Move.LEER, Move.ROCK_SMASH, Move.BIDE, Move.FOCUS_ENERGY,
                Move.DOUBLE_KICK, Move.LOW_SWEEP);
    }

    private Learnsets() { }

    private static void add(Species species, Move... moves) {
        LEARNSETS.put(species, List.of(moves));
    }

    /** Everything the previous stage knows, plus any new moves. */
    private static void addEvolved(Species species, Move... newMoves) {
        List<Move> moves = new ArrayList<>(LEARNSETS.get(species.getEvolvesFrom()));
        moves.addAll(List.of(newMoves));
        LEARNSETS.put(species, List.copyOf(moves));
    }

    public static List<Move> getMoves(Species species) {
        return LEARNSETS.get(species);
    }
}