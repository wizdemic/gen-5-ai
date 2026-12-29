public enum Move {
    // Physical
    ARM_THRUST(MoveCategory.PHYSICAL, Type.FIGHTING, 15, 100, 20, 0),
    ASSURANCE(MoveCategory.PHYSICAL, Type.DARK, 50, 100, 10, 0),
    BIDE(MoveCategory.PHYSICAL, Type.NORMAL, 0, 0, 10, 1),
    BIND(MoveCategory.PHYSICAL, Type.NORMAL, 15, 85, 20, 0),
    BITE(MoveCategory.PHYSICAL, Type.DARK, 60, 100, 25, 0),
    CRUNCH(MoveCategory.PHYSICAL, Type.DARK, 80, 100, 15, 0),
    DIG(MoveCategory.PHYSICAL, Type.GROUND, 80, 100, 10, 0),
    DOUBLE_KICK(MoveCategory.PHYSICAL, Type.FIGHTING, 30, 100, 30, 0),
    DOUBLE_SLAP(MoveCategory.PHYSICAL, Type.NORMAL, 15, 85, 10, 0),
    FLAME_CHARGE(MoveCategory.PHYSICAL, Type.FIRE, 50, 100, 20, 0),
    FURY_CUTTER(MoveCategory.PHYSICAL, Type.BUG, 20, 95, 20, 0),
    FURY_SWIPES(MoveCategory.PHYSICAL, Type.NORMAL, 18, 80, 15, 0),
    HEADBUTT(MoveCategory.PHYSICAL, Type.NORMAL, 70, 100, 15, 0),
    HEART_STAMP(MoveCategory.PHYSICAL, Type.PSYCHIC, 60, 100, 25, 0),
    LICK(MoveCategory.PHYSICAL, Type.GHOST, 20, 100, 30, 0),
    LOW_KICK(MoveCategory.PHYSICAL, Type.FIGHTING, 0, 100, 20, 0),
    LOW_SWEEP(MoveCategory.PHYSICAL, Type.FIGHTING, 60, 100, 20, 0),
    METAL_CLAW(MoveCategory.PHYSICAL, Type.STEEL, 50, 95, 35, 0),
    POUND(MoveCategory.PHYSICAL, Type.NORMAL, 40, 100, 35, 0),
    PURSUIT(MoveCategory.PHYSICAL, Type.DARK, 40, 100, 20, 0),
    QUICK_ATTACK(MoveCategory.PHYSICAL, Type.NORMAL, 40, 100, 30, 1),
    RAPID_SPIN(MoveCategory.PHYSICAL, Type.NORMAL, 20, 100, 40, 0),
    RAZOR_SHELL(MoveCategory.PHYSICAL, Type.WATER, 75, 95, 10, 0),
    RETALIATE(MoveCategory.PHYSICAL, Type.NORMAL, 70, 100, 5, 0),
    ROCK_BLAST(MoveCategory.PHYSICAL, Type.ROCK, 25, 90, 10, 0),
    ROCK_SMASH(MoveCategory.PHYSICAL, Type.FIGHTING, 40, 100, 15, 0),
    ROCK_THROW(MoveCategory.PHYSICAL, Type.ROCK, 50, 90, 15, 0),
    SCRATCH(MoveCategory.PHYSICAL, Type.NORMAL, 40, 100, 35, 0),
    SECRET_POWER(MoveCategory.PHYSICAL, Type.NORMAL, 70, 100, 20, 0),
    SEISMIC_TOSS(MoveCategory.PHYSICAL, Type.FIGHTING, 0, 100, 20, 0),
    TACKLE(MoveCategory.PHYSICAL, Type.NORMAL, 50, 100, 35, 0),
    TAKE_DOWN(MoveCategory.PHYSICAL, Type.NORMAL, 90, 85, 20, 0),
    VINE_WHIP(MoveCategory.PHYSICAL, Type.GRASS, 35, 100, 15, 0),
    VITAL_THROW(MoveCategory.PHYSICAL, Type.FIGHTING, 70, 0, 10, -1),
    WAKE_UP_SLAP(MoveCategory.PHYSICAL, Type.FIGHTING, 60, 100, 10, 0),
    WRAP(MoveCategory.PHYSICAL, Type.NORMAL, 15, 90, 20, 0),

    // Special
    AIR_CUTTER(MoveCategory.SPECIAL, Type.FLYING, 55, 95, 25, 0),
    BUBBLE(MoveCategory.SPECIAL, Type.WATER, 20, 100, 30, 0),
    BUBBLE_BEAM(MoveCategory.SPECIAL, Type.WATER, 65, 100, 20, 0),
    CONFUSION(MoveCategory.SPECIAL, Type.PSYCHIC, 50, 100, 25, 0),
    EMBER(MoveCategory.SPECIAL, Type.FIRE, 40, 100, 25, 0),
    GUST(MoveCategory.SPECIAL, Type.FLYING, 40, 100, 35, 0),
    INCINERATE(MoveCategory.SPECIAL, Type.FIRE, 30, 100, 15, 0),
    LEAF_TORNADO(MoveCategory.SPECIAL, Type.GRASS, 65, 90, 10, 0),
    MUD_SHOT(MoveCategory.SPECIAL, Type.GROUND, 55, 95, 15, 0),
    MUD_SLAP(MoveCategory.SPECIAL, Type.GROUND, 20, 100, 10, 0),
    PSYBEAM(MoveCategory.SPECIAL, Type.PSYCHIC, 65, 100, 20, 0),
    PSYWAVE(MoveCategory.SPECIAL, Type.PSYCHIC, 0, 80, 15, 0),
    ROUND(MoveCategory.SPECIAL, Type.NORMAL, 60, 100, 15, 0),
    SHOCK_WAVE(MoveCategory.SPECIAL, Type.ELECTRIC, 60, 0, 20, 0),
    SMOG(MoveCategory.SPECIAL, Type.POISON, 20, 70, 20, 0),
    WATER_GUN(MoveCategory.SPECIAL, Type.WATER, 40, 100, 25, 0),

    // Status
    AQUA_RING(MoveCategory.STATUS, Type.WATER, 0, 0, 20, 0),
    ASSIST(MoveCategory.STATUS, Type.NORMAL, 0, 0, 20, 0),
    ATTRACT(MoveCategory.STATUS, Type.NORMAL, 0, 100, 15, 0),
    CHARGE(MoveCategory.STATUS, Type.ELECTRIC, 0, 0, 20, 0),
    CONFUSE_RAY(MoveCategory.STATUS, Type.GHOST, 0, 100, 10, 0),
    DEFENSE_CURL(MoveCategory.STATUS, Type.NORMAL, 0, 0, 40, 0),
    DETECT(MoveCategory.STATUS, Type.FIGHTING, 0, 0, 5, 4),
    FOCUS_ENERGY(MoveCategory.STATUS, Type.NORMAL, 0, 0, 30, 0),
    GROWL(MoveCategory.STATUS, Type.NORMAL, 0, 100, 40, 0),
    GROWTH(MoveCategory.STATUS, Type.NORMAL, 0, 0, 40, 0),
    HARDEN(MoveCategory.STATUS, Type.NORMAL, 0, 0, 30, 0),
    HELPING_HAND(MoveCategory.STATUS, Type.NORMAL, 0, 0, 20, 5),
    HYPNOSIS(MoveCategory.STATUS, Type.PSYCHIC, 0, 60, 20, 0),
    IMPRISON(MoveCategory.STATUS, Type.PSYCHIC, 0, 0, 10, 0),
    IRON_DEFENSE(MoveCategory.STATUS, Type.STEEL, 0, 0, 15, 0),
    LEECH_SEED(MoveCategory.STATUS, Type.GRASS, 0, 90, 10, 0),
    LEER(MoveCategory.STATUS, Type.NORMAL, 0, 100, 30, 0),
    LUCKY_CHANT(MoveCategory.STATUS, Type.NORMAL, 0, 0, 30, 0),
    MOONLIGHT(MoveCategory.STATUS, Type.NORMAL, 0, 0, 5, 0),
    MUD_SPORT(MoveCategory.STATUS, Type.GROUND, 0, 0, 15, 0),
    ODOR_SLEUTH(MoveCategory.STATUS, Type.NORMAL, 0, 0, 40, 0),
    REFRESH(MoveCategory.STATUS, Type.NORMAL, 0, 0, 20, 0),
    ROOST(MoveCategory.STATUS, Type.FLYING, 0, 0, 10, 0),
    SAND_ATTACK(MoveCategory.STATUS, Type.GROUND, 0, 100, 15, 0),
    SUPERSONIC(MoveCategory.STATUS, Type.NORMAL, 0, 55, 20, 0),
    TAIL_WHIP(MoveCategory.STATUS, Type.NORMAL, 0, 100, 30, 0),
    THUNDER_WAVE(MoveCategory.STATUS, Type.ELECTRIC, 0, 100, 20, 0),
    TORMENT(MoveCategory.STATUS, Type.DARK, 0, 100, 15, 0),
    WATER_SPORT(MoveCategory.STATUS, Type.WATER, 0, 0, 15, 0),
    WORK_UP(MoveCategory.STATUS, Type.NORMAL, 0, 0, 30, 0),
    YAWN(MoveCategory.STATUS, Type.NORMAL, 0, 0, 10, 0);

    private final MoveCategory moveCategory;
    private final Type moveType;
    private final int moveBasePower;
    private final int moveBaseAccuracy;
    private final int movePowerPoints;
    private final int movePriority; // ignore SPEED, higher number always moves first

    Move(MoveCategory moveCategory, Type moveType, int moveBasePower,
         int moveBaseAccuracy, int movePowerPoints, int movePriority) {
        this.moveCategory = moveCategory;
        this.moveType = moveType;
        this.moveBasePower = moveBasePower;
        this.moveBaseAccuracy = moveBaseAccuracy;
        this.movePowerPoints = movePowerPoints;
        this.movePriority = movePriority;
    }

    public MoveCategory getMoveCategory() {
        return moveCategory;
    }

    public Type getMoveType() {
        return moveType;
    }

    public int getMoveBasePower() {
        return moveBasePower;
    }

    public int getMoveBaseAccuracy() {
        return moveBaseAccuracy;
    }

    public int getMovePowerPoints() {
        return movePowerPoints;
    }

    public int getMovePriority() {
        return movePriority;
    }

    // for moves that never roll for accuracy, stored as 0
    public boolean skipsAccuracyCheck() {
        return moveBaseAccuracy == 0;
    }
}