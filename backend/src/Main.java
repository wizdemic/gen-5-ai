import java.util.*;

public class Main {

    private static final int MAX_LEVEL_CAP = 20;
    private static final int MAX_PARTY_SIZE = 6;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Species> caught = createEncounters();
        // List<Species> caught = chooseEncounters(scanner);
        List<Species> party = chooseParty(scanner, caught);

        chooseEvolutions(scanner, party);

        List<Pokemon> battleParty = createPokemons(party);

        System.out.println("\nYour team:");
        for (Pokemon pokemon : battleParty) {
            System.out.println("- " + pokemon.getPokemonSpecies().getDisplayName());
            System.out.println("Gender: " + pokemon.getPokemonGender().getGender());
            System.out.println("Level: " + pokemon.getPokemonLevel());
            System.out.println("---");
            int i = 1;
            for (Move move : pokemon.getPokemonMoves()) {
                System.out.println("Move " + i + ": " + move.getMoveDisplayName());
                i++;
            }
        }
    }

    /**
     * Goes through the areas one at a time. One catch per area, no repeated lines.
     */
    static List<Species> chooseEncounters(Scanner scanner) {
        List<Species> caught = new ArrayList<>();

        for (EncounterArea area : EncounterArea.values()) {
            List<Species> options = area.getOptions(caught);

            System.out.println("\n=== " + area.getDisplayName() + " ===");
            printOptions(options);

            int choice = readChoice(scanner, 1, options.size());
            Species picked = options.get(choice - 1);
            caught.add(picked);
            System.out.println("You caught " + picked.getDisplayName() + "!");
        }
        return caught;
    }

    /** There are 7 areas but only 6 party slots, so one may have to stay behind. */
    static List<Species> chooseParty(Scanner scanner, List<Species> caught) {
        List<Species> party = new ArrayList<>(caught);
        while (party.size() > MAX_PARTY_SIZE) {
            System.out.println("\nYou can only bring " + MAX_PARTY_SIZE + ". Who stays behind?");
            printOptions(party);
            party.remove(readChoice(scanner, 1, party.size()) - 1);
        }
        return party;
    }

    /** Offers each Pokemon its evolution, if it can happen by the level cap. */
    static void chooseEvolutions(Scanner scanner, List<Species> party) {
        for (int i = 0; i < party.size(); i++) {
            Species evolution = findEvolution(party.get(i));
            if (evolution != null) {
                System.out.println("\nEvolve " + party.get(i).getDisplayName() + " into "
                        + evolution.getDisplayName() + "?");
                System.out.println("1. Yes");
                System.out.println("2. No");
                if (readChoice(scanner, 1, 2) == 1) {
                    party.set(i, evolution);
                }
            }
        }
    }

    private static Species findEvolution(Species species) {
        for (Species other : Species.values()) {
            boolean byLevel = other.getEvolutionLevel() > 0 && other.getEvolutionLevel() <= MAX_LEVEL_CAP;
            boolean byFriendship = other == Species.SWOOBAT;
            if (other.getEvolvesFrom() == species && (byLevel || byFriendship)) {
                return other;
            }
        }
        return null;
    }

    private static List<Species> createEncounters() {
        List<Species> caught = new ArrayList<Species>();
        for (EncounterArea area : EncounterArea.values()) {
            List<Species> options = area.getOptions(caught);

            System.out.println("\n=== " + area.getDisplayName() + " ===");
            printOptions(options);

            Species picked = options.get(RandomController.randomEncounter(options.size()));
            caught.add(picked);
            System.out.println("You caught " + picked.getDisplayName() + "!");
        }
        return caught;
    }

    private static List<Pokemon> createPokemons(List<Species> party) {
        ArrayList<Pokemon> battleParty = new ArrayList<Pokemon>();
        for (Species species : party) {
            Nature battleNature = Nature.values()[RandomController.randomNature()];
            Gender battleGender = RandomController.randomGender(species);
            int battleLevel = MAX_LEVEL_CAP;
            Ability battleAbility = createAbility(species);
            EnumMap<StatType, Integer> battleIVs = createIVs();
            ArrayList<Move> battleMoves = createMoves(species);
            battleParty.add(new Pokemon(species, battleNature, battleGender, battleAbility, battleLevel, battleIVs,
                    battleMoves));
        }
        return battleParty;
    }

    private static Ability createAbility(Species species) {
        if (species.getAbility2() != null) {
            if (RandomController.randomAbility() + 1 == 1) {
                return species.getAbility1();
            } else {
                return species.getAbility2();
            }
        }
        return species.getAbility1();
    }

    private static EnumMap<StatType, Integer> createIVs() {
        EnumMap<StatType, Integer> IVMap = new EnumMap<>(StatType.class);
        for (StatType statType : StatType.values()) {
            IVMap.put(statType, RandomController.randomIV());
        }
        return IVMap;
    }

    private static ArrayList<Move> createMoves(Species species) {
        ArrayList<Move> battleMoves = new ArrayList<Move>();
        List<Move> learnsetMoves = new ArrayList<>(Learnsets.getMoves(species));
        for (int i = 0; i < 4; i++) {
            int rand = RandomController.randomMove(learnsetMoves.size());
            Move selectedMove = learnsetMoves.get(rand);
            battleMoves.add(selectedMove);
            learnsetMoves.remove(selectedMove);
        }
        return battleMoves;
    }

    private static void printOptions(List<Species> options) {
        for (int i = 0; i < options.size(); i++) {
            System.out.println((i + 1) + ". " + options.get(i).getDisplayName());
        }
    }

    private static int readChoice(Scanner scanner, int min, int max) {
        while (true) {
            System.out.print("> ");
            try {
                int choice = Integer.parseInt(scanner.nextLine().trim());
                if (choice >= min && choice <= max) {
                    return choice;
                }
            } catch (NumberFormatException e) {

            }
            System.out.println("Enter a number from " + min + " to " + max + ".");
        }

    }
}
