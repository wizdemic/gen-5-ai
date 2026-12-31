import java.util.*;

public class Trainer {
    private String trainerName;
    private ArrayList<Pokemon> trainerParty;

    public Trainer (String trainerName, ArrayList<Pokemon> trainerParty) {
        if (trainerName.equals(null) || trainerParty.isEmpty() || trainerParty.size() > 6) {
            throw new IllegalArgumentException();
        }
        this.trainerName = trainerName;
        this.trainerParty = trainerParty;
    }

    private String getTrainerName() {
        return this.trainerName;
    }

    private ArrayList<Pokemon> getTrainerParty() {
        return this.trainerParty;
    }
}