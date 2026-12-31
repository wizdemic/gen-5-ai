import java.util.*;

public enum EncounterArea {
    // In the order the player reaches them
    STARTER("Nuvema Town (starter)", Species.SNIVY, Species.TEPIG, Species.OSHAWOTT),
    ROUTE_1("Route 1", Species.PATRAT, Species.LILLIPUP),
    ROUTE_2("Route 2", Species.PATRAT, Species.LILLIPUP, Species.PURRLOIN),
    DREAMYARD("Dreamyard", Species.PATRAT, Species.PURRLOIN, Species.MUNNA, Species.MUSHARNA,
            Species.AUDINO),   // plus the gift monkey, added in getOptions
    ROUTE_3("Route 3", Species.PATRAT, Species.LILLIPUP, Species.PURRLOIN, Species.PIDOVE,
            Species.BLITZLE, Species.AUDINO),
    WELLSPRING_CAVE("Wellspring Cave", Species.ROGGENROLA, Species.WOOBAT, Species.DRILBUR),
    PINWHEEL_FOREST("Pinwheel Forest (outside)", Species.PIDOVE, Species.TYMPOLE, Species.TIMBURR,
            Species.THROH, Species.SAWK, Species.AUDINO);

    private final String displayName;
    private final List<Species> encounters;

    EncounterArea(String displayName, Species... encounters) {
        this.displayName = displayName;
        this.encounters = List.of(encounters);
    }

    public String getDisplayName() {
        return this.displayName;
    }

    /** What the player can still choose here, given what they have already caught. */
    public List<Species> getOptions(List<Species> caught) {
        List<Species> options = new ArrayList<>();
        if (this == DREAMYARD) {
            options.add(monkeyFor(caught.get(0)));   // the starter is always caught first
        }
        options.addAll(this.encounters);
        options.removeIf(option -> isDuplicate(option, caught));
        return options;
    }

    // Checks for Duplicates using first mon in evo line, according to dupes clause
    private static boolean isDuplicate(Species option, List<Species> caught) {
        for (Species species : caught) {
            if (species.getFirstInLine() == option.getFirstInLine()) {
                return true;
            }
        }
        return false;
    }

    // Ensures Dreamyard monkey corresponds to starter (if player wants dreamyard monkey)
    private static Species monkeyFor(Species starter) {
        switch (starter) {
            case SNIVY:    return Species.PANPOUR;
            case TEPIG:    return Species.PANSAGE;
            case OSHAWOTT: return Species.PANSEAR;
            default:       throw new IllegalArgumentException("Not a starter: " + starter);
        }
    }
}