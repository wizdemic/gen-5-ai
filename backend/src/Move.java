public enum Move {
    // Physical
    ARM_THRUST("Arm Thrust", MoveCategory.PHYSICAL, Type.FIGHTING, 15, 100, 20, 0),
    ASSURANCE("Assurance", MoveCategory.PHYSICAL, Type.DARK, 50, 100, 10, 0),
    BIDE("Bide", MoveCategory.PHYSICAL, Type.NORMAL, 0, 0, 10, 1),
    BIND("Bind", MoveCategory.PHYSICAL, Type.NORMAL, 15, 85, 20, 0),
    BITE("Bite", MoveCategory.PHYSICAL, Type.DARK, 60, 100, 25, 0),
    CRUNCH("Crunch", MoveCategory.PHYSICAL, Type.DARK, 80, 100, 15, 0),
    DIG("Dig", MoveCategory.PHYSICAL, Type.GROUND, 80, 100, 10, 0),
    DOUBLE_KICK("Double Kick", MoveCategory.PHYSICAL, Type.FIGHTING, 30, 100, 30, 0),
    DOUBLE_SLAP("Double Slap", MoveCategory.PHYSICAL, Type.NORMAL, 15, 85, 10, 0),
    FLAME_CHARGE("Flame Charge", MoveCategory.PHYSICAL, Type.FIRE, 50, 100, 20, 0),
    FURY_CUTTER("Fury Cutter", MoveCategory.PHYSICAL, Type.BUG, 20, 95, 20, 0),
    FURY_SWIPES("Fury Swipes", MoveCategory.PHYSICAL, Type.NORMAL, 18, 80, 15, 0),
    HEADBUTT("Headbutt", MoveCategory.PHYSICAL, Type.NORMAL, 70, 100, 15, 0),
    HEART_STAMP("Heart Stamp", MoveCategory.PHYSICAL, Type.PSYCHIC, 60, 100, 25, 0),
    LICK("Lick", MoveCategory.PHYSICAL, Type.GHOST, 20, 100, 30, 0),
    LOW_KICK("Low Kick", MoveCategory.PHYSICAL, Type.FIGHTING, 0, 100, 20, 0),
    LOW_SWEEP("Low Sweep", MoveCategory.PHYSICAL, Type.FIGHTING, 60, 100, 20, 0),
    METAL_CLAW("Metal Claw", MoveCategory.PHYSICAL, Type.STEEL, 50, 95, 35, 0),
    POUND("Pound", MoveCategory.PHYSICAL, Type.NORMAL, 40, 100, 35, 0),
    PURSUIT("Pursuit", MoveCategory.PHYSICAL, Type.DARK, 40, 100, 20, 0),
    QUICK_ATTACK("Quick Attack", MoveCategory.PHYSICAL, Type.NORMAL, 40, 100, 30, 1),
    RAPID_SPIN("Rapid Spin", MoveCategory.PHYSICAL, Type.NORMAL, 20, 100, 40, 0),
    RAZOR_SHELL("Razor Shell", MoveCategory.PHYSICAL, Type.WATER, 75, 95, 10, 0),
    RETALIATE("Retaliate", MoveCategory.PHYSICAL, Type.NORMAL, 70, 100, 5, 0),
    ROCK_BLAST("Rock Blast", MoveCategory.PHYSICAL, Type.ROCK, 25, 90, 10, 0),
    ROCK_SMASH("Rock Smash", MoveCategory.PHYSICAL, Type.FIGHTING, 40, 100, 15, 0),
    ROCK_THROW("Rock Throw", MoveCategory.PHYSICAL, Type.ROCK, 50, 90, 15, 0),
    SCRATCH("Scratch", MoveCategory.PHYSICAL, Type.NORMAL, 40, 100, 35, 0),
    SECRET_POWER("Secret Power", MoveCategory.PHYSICAL, Type.NORMAL, 70, 100, 20, 0),
    SEISMIC_TOSS("Seismic Toss", MoveCategory.PHYSICAL, Type.FIGHTING, 0, 100, 20, 0),
    TACKLE("Tackle", MoveCategory.PHYSICAL, Type.NORMAL, 50, 100, 35, 0),
    TAKE_DOWN("Take Down", MoveCategory.PHYSICAL, Type.NORMAL, 90, 85, 20, 0),
    VINE_WHIP("Vine Whip", MoveCategory.PHYSICAL, Type.GRASS, 35, 100, 15, 0),
    VITAL_THROW("Vital Throw", MoveCategory.PHYSICAL, Type.FIGHTING, 70, 0, 10, -1),
    WAKE_UP_SLAP("Wake-Up Slap", MoveCategory.PHYSICAL, Type.FIGHTING, 60, 100, 10, 0),
    WRAP("Wrap", MoveCategory.PHYSICAL, Type.NORMAL, 15, 90, 20, 0),

    // Special
    AIR_CUTTER("Air Cutter", MoveCategory.SPECIAL, Type.FLYING, 55, 95, 25, 0),
    BUBBLE("Bubble", MoveCategory.SPECIAL, Type.WATER, 20, 100, 30, 0),
    BUBBLE_BEAM("Bubble Beam", MoveCategory.SPECIAL, Type.WATER, 65, 100, 20, 0),
    CONFUSION("Confusion", MoveCategory.SPECIAL, Type.PSYCHIC, 50, 100, 25, 0),
    EMBER("Ember", MoveCategory.SPECIAL, Type.FIRE, 40, 100, 25, 0),
    GUST("Gust", MoveCategory.SPECIAL, Type.FLYING, 40, 100, 35, 0),
    INCINERATE("Incinerate", MoveCategory.SPECIAL, Type.FIRE, 30, 100, 15, 0),
    LEAF_TORNADO("Leaf Tornado", MoveCategory.SPECIAL, Type.GRASS, 65, 90, 10, 0),
    MUD_SHOT("Mud Shot", MoveCategory.SPECIAL, Type.GROUND, 55, 95, 15, 0),
    MUD_SLAP("Mud-Slap", MoveCategory.SPECIAL, Type.GROUND, 20, 100, 10, 0),
    PSYBEAM("Psybeam", MoveCategory.SPECIAL, Type.PSYCHIC, 65, 100, 20, 0),
    PSYWAVE("Psywave", MoveCategory.SPECIAL, Type.PSYCHIC, 0, 80, 15, 0),
    ROUND("Round", MoveCategory.SPECIAL, Type.NORMAL, 60, 100, 15, 0),
    SHOCK_WAVE("Shock Wave", MoveCategory.SPECIAL, Type.ELECTRIC, 60, 0, 20, 0),
    SMOG("Smog", MoveCategory.SPECIAL, Type.POISON, 20, 70, 20, 0),
    WATER_GUN("Water Gun", MoveCategory.SPECIAL, Type.WATER, 40, 100, 25, 0),

    // Status
    AQUA_RING("Aqua Ring", MoveCategory.STATUS, Type.WATER, 0, 0, 20, 0),
    ASSIST("Assist", MoveCategory.STATUS, Type.NORMAL, 0, 0, 20, 0),
    ATTRACT("Attract", MoveCategory.STATUS, Type.NORMAL, 0, 100, 15, 0),
    CHARGE("Charge", MoveCategory.STATUS, Type.ELECTRIC, 0, 0, 20, 0),
    CONFUSE_RAY("Confuse Ray", MoveCategory.STATUS, Type.GHOST, 0, 100, 10, 0),
    DEFENSE_CURL("Defense Curl", MoveCategory.STATUS, Type.NORMAL, 0, 0, 40, 0),
    DETECT("Detect", MoveCategory.STATUS, Type.FIGHTING, 0, 0, 5, 4),
    FOCUS_ENERGY("Focus Energy", MoveCategory.STATUS, Type.NORMAL, 0, 0, 30, 0),
    GROWL("Growl", MoveCategory.STATUS, Type.NORMAL, 0, 100, 40, 0),
    GROWTH("Growth", MoveCategory.STATUS, Type.NORMAL, 0, 0, 40, 0),
    HARDEN("Harden", MoveCategory.STATUS, Type.NORMAL, 0, 0, 30, 0),
    HELPING_HAND("Helping Hand", MoveCategory.STATUS, Type.NORMAL, 0, 0, 20, 5),
    HYPNOSIS("Hypnosis", MoveCategory.STATUS, Type.PSYCHIC, 0, 60, 20, 0),
    IMPRISON("Imprison", MoveCategory.STATUS, Type.PSYCHIC, 0, 0, 10, 0),
    IRON_DEFENSE("Iron Defense", MoveCategory.STATUS, Type.STEEL, 0, 0, 15, 0),
    LEECH_SEED("Leech Seed", MoveCategory.STATUS, Type.GRASS, 0, 90, 10, 0),
    LEER("Leer", MoveCategory.STATUS, Type.NORMAL, 0, 100, 30, 0),
    LUCKY_CHANT("Lucky Chant", MoveCategory.STATUS, Type.NORMAL, 0, 0, 30, 0),
    MOONLIGHT("Moonlight", MoveCategory.STATUS, Type.NORMAL, 0, 0, 5, 0),
    MUD_SPORT("Mud Sport", MoveCategory.STATUS, Type.GROUND, 0, 0, 15, 0),
    ODOR_SLEUTH("Odor Sleuth", MoveCategory.STATUS, Type.NORMAL, 0, 0, 40, 0),
    REFRESH("Refresh", MoveCategory.STATUS, Type.NORMAL, 0, 0, 20, 0),
    ROOST("Roost", MoveCategory.STATUS, Type.FLYING, 0, 0, 10, 0),
    SAND_ATTACK("Sand Attack", MoveCategory.STATUS, Type.GROUND, 0, 100, 15, 0),
    SUPERSONIC("Supersonic", MoveCategory.STATUS, Type.NORMAL, 0, 55, 20, 0),
    TAIL_WHIP("Tail Whip", MoveCategory.STATUS, Type.NORMAL, 0, 100, 30, 0),
    THUNDER_WAVE("Thunder Wave", MoveCategory.STATUS, Type.ELECTRIC, 0, 100, 20, 0),
    TORMENT("Torment", MoveCategory.STATUS, Type.DARK, 0, 100, 15, 0),
    WATER_SPORT("Water Sport", MoveCategory.STATUS, Type.WATER, 0, 0, 15, 0),
    WORK_UP("Work Up", MoveCategory.STATUS, Type.NORMAL, 0, 0, 30, 0),
    YAWN("Yawn", MoveCategory.STATUS, Type.NORMAL, 0, 0, 10, 0);

    private final String moveDisplayName;
    private final MoveCategory moveCategory;
    private final Type moveType;
    private final int moveBasePower;
    private final int moveBaseAccuracy;
    private final int movePowerPoints;
    private final int movePriority; // ignore SPEED, higher number always moves first

    Move(String moveDisplayName, MoveCategory moveCategory, Type moveType, int moveBasePower,
         int moveBaseAccuracy, int movePowerPoints, int movePriority) {
        this.moveDisplayName = moveDisplayName;
        this.moveCategory = moveCategory;
        this.moveType = moveType;
        this.moveBasePower = moveBasePower;
        this.moveBaseAccuracy = moveBaseAccuracy;
        this.movePowerPoints = movePowerPoints;
        this.movePriority = movePriority;
    }

    public String getMoveDisplayName() {
        return this.moveDisplayName;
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