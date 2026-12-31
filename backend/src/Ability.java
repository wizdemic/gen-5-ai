public enum Ability {
    // Changes something in the Lenora fight
    BIG_PECKS("Big Pecks"),          // Defense can't be lowered by the opponent
    BLAZE("Blaze"),                  // Fire moves x1.5 at 1/3 HP or less
    INNER_FOCUS("Inner Focus"),      // can't flinch
    INTIMIDATE("Intimidate"),        // -1 Attack to the opponent on switch-in
    OVERGROW("Overgrow"),            // Grass moves x1.5 at 1/3 HP or less
    REGENERATOR("Regenerator"),      // heals 1/3 max HP on switching out
    SHEER_FORCE("Sheer Force"),      // x1.3 power on moves with added effects, which are removed
    STURDY("Sturdy"),                // survives any one hit from full HP with 1 HP
    SUPER_LUCK("Super Luck"),        // +1 crit stage
    TORRENT("Torrent"),              // Water moves x1.5 at 1/3 HP or less
    UNAWARE("Unaware"),              // ignores the opponent's stat stages
    VITAL_SPIRIT("Vital Spirit"),    // can't fall asleep

    // Only matters if the player has a held item
    GLUTTONY("Gluttony"),            // eats HP-triggered Berries at 1/2 HP instead of 1/4
    KLUTZ("Klutz"),                  // own held item has no effect
    UNBURDEN("Unburden"),            // doubles Speed after losing its held item

    // Does nothing useful in this fight
    FOREWARN("Forewarn"),            // reveals the opponent's strongest move on switch-in
    GUTS("Guts"),                    // Attack x1.5 while statused; Lenora only causes sleep
    HEALER("Healer"),                // only helps an ally
    HYDRATION("Hydration"),          // needs rain
    ILLUMINATE("Illuminate"),        // no battle effect
    KEEN_EYE("Keen Eye"),            // accuracy can't be lowered; Lenora has no such moves
    LIGHTNING_ROD("Lightning Rod"),  // immune to Electric, +1 Sp. Atk when hit by it
    LIMBER("Limber"),                // can't be paralyzed
    MOTOR_DRIVE("Motor Drive"),      // immune to Electric, +1 Speed when hit by it
    PICKUP("Pickup"),                // picks up an item the opponent used
    RUN_AWAY("Run Away"),            // no effect in trainer battles
    SAND_FORCE("Sand Force"),        // needs a sandstorm
    SAND_RUSH("Sand Rush"),          // needs a sandstorm
    SWIFT_SWIM("Swift Swim"),        // needs rain
    SYNCHRONIZE("Synchronize");      // passes back burn, poison or paralysis, not sleep

    private final String displayName;

    Ability(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
