import java.util.*;

public enum Nature {

    ADAMANT(StatType.ATTACK, StatType.SPATTACK),
    BASHFUL(StatType.SPATTACK, StatType.SPATTACK),
    BOLD(StatType.DEFENCE, StatType.ATTACK),
    BRAVE(StatType.ATTACK, StatType.SPEED),
    CALM(StatType.SPDEFENCE, StatType.ATTACK),
    CAREFUL(StatType.SPDEFENCE, StatType.SPATTACK),
    DOCILE(StatType.DEFENCE, StatType.DEFENCE),
    GENTLE(StatType.SPDEFENCE, StatType.DEFENCE),
    HARDY(StatType.ATTACK, StatType.ATTACK),
    HASTY(StatType.SPEED, StatType.DEFENCE),
    IMPISH(StatType.DEFENCE, StatType.SPATTACK),
    JOLLY(StatType.SPEED, StatType.SPATTACK),
    LAX(StatType.DEFENCE, StatType.SPDEFENCE),
    LONELY(StatType.ATTACK, StatType.DEFENCE),
    MILD(StatType.SPATTACK, StatType.DEFENCE),
    MODEST(StatType.SPATTACK, StatType.ATTACK),
    NAIVE(StatType.SPEED, StatType.SPDEFENCE),
    NAUGHTY(StatType.ATTACK, StatType.SPDEFENCE),
    QUIET(StatType.SPATTACK, StatType.SPEED),
    QUIRKY(StatType.SPDEFENCE, StatType.SPDEFENCE),
    RASH(StatType.SPATTACK, StatType.SPDEFENCE),
    RELAXED(StatType.DEFENCE, StatType.SPEED),
    SASSY(StatType.SPDEFENCE, StatType.SPEED),
    SERIOUS(StatType.SPEED, StatType.SPEED),
    TIMID(StatType.SPEED, StatType.ATTACK);

    private final StatType statRaised;
    private final StatType statLowered;

    Nature(StatType statRaised, StatType statLowered) {
        this.statRaised = statRaised;
        this.statLowered = statLowered;
    }

    private StatType getStatRaised() {
        return this.statRaised;
    }

    private StatType getStatLowered() {
        return this.statLowered;
    }

    public int apply(StatType stat, int value) {
    if (statRaised == statLowered) return value;     // neutral nature
    if (stat == statRaised)  return value * 110 / 100;
    if (stat == statLowered) return value * 90 / 100;
    return value;
}

}