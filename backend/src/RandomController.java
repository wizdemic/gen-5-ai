import java.util.*;

public class RandomController {
    private static Random rng = new Random();

    RandomController() {
    }

    public static int randomNature() {
        return rng.nextInt(25);
    }

    public static Gender randomGender(Species species) {
        return rng.nextInt(8) < species.getGenderRate() ? Gender.FEMALE : Gender.MALE;
    }

    public static int randomIV() {
        return rng.nextInt(32);
    }

    public static int randomAbility() {
        return rng.nextInt(2);
    }

    public static int randomMove(int learnsetNum) {
        return rng.nextInt(learnsetNum);
    }

    public static int randomEncounter(int numEncounters) {
        return rng.nextInt(numEncounters);
    }
}