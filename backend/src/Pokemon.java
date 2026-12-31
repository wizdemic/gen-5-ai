import java.util.*;

public class Pokemon {
    private Species pokemonSpecies;
    private Nature pokemonNature;
    private Gender pokemonGender;
    private Ability pokemonAbility;
    private int pokemonLevel;
    private EnumMap<StatType, Integer> pokemonIVs;
    private ArrayList<Move> pokemonMoves;
    private int startHp;
    private int startAttack;
    private int startDefence;
    private int startSpAttack;
    private int startSpDefence;
    private int startSpeed;

    public Pokemon(Species pokemonSpecies, Nature pokemonNature, Gender pokemonGender, Ability pokemonAbility,
            int pokemonLevel, EnumMap<StatType, Integer> pokemonIVs, ArrayList<Move> pokemonMoves) {
        if (pokemonMoves.isEmpty() || pokemonMoves.size() > 4) {
            throw new IllegalArgumentException("A Pokemon needs 1-4 moves: " + pokemonMoves);
        }
        if (new HashSet<>(pokemonMoves).size() != pokemonMoves.size()) {
            throw new IllegalArgumentException("Moves must all be different: " + pokemonMoves);
        }
        this.pokemonSpecies = pokemonSpecies;
        this.pokemonNature = pokemonNature;
        this.pokemonGender = pokemonGender;
        this.pokemonAbility = pokemonAbility;
        this.pokemonLevel = pokemonLevel;
        this.pokemonIVs = pokemonIVs;
        this.pokemonMoves = pokemonMoves;
        calculateStartingStats();
    }

    public Species getPokemonSpecies() {
        return this.pokemonSpecies;
    }

    public Nature getPokemonNature() {
        return this.pokemonNature;
    }

    public Gender getPokemonGender() {
        return this.pokemonGender;
    }

    public Ability getPokemonAbility() {
        return this.pokemonAbility;
    }

    public int getPokemonLevel() {
        return this.pokemonLevel;
    }

    public EnumMap<StatType, Integer> getPokemonIVs() {
        return this.pokemonIVs;
    }

    public ArrayList<Move> getPokemonMoves() {
        return this.pokemonMoves;
    }

    public int getStartHp() {
        return this.startHp;
    }

    public int getStartAttack() {
        return this.startAttack;
    }

    public int getStartDefence() {
        return this.startDefence;
    }

    public int getStartSpAttack() {
        return this.startSpAttack;
    }

    public int getStartSpDefence() {
        return this.startSpDefence;
    }

    public int getStartSpeed() {
        return this.startSpeed;
    }

    private void calculateStartingStats() {
        this.startHp = StatCalculator.calculate(StatType.HP, this.pokemonSpecies.getBaseStat(StatType.HP),
                this.pokemonIVs.get(StatType.HP), this.pokemonLevel, this.pokemonNature);

        this.startAttack = StatCalculator.calculate(StatType.ATTACK, this.pokemonSpecies.getBaseStat(StatType.ATTACK),
                this.pokemonIVs.get(StatType.ATTACK), this.pokemonLevel, this.pokemonNature);

        this.startDefence = StatCalculator.calculate(StatType.DEFENCE,
                this.pokemonSpecies.getBaseStat(StatType.DEFENCE),
                this.pokemonIVs.get(StatType.DEFENCE), this.pokemonLevel, this.pokemonNature);

        this.startSpAttack = StatCalculator.calculate(StatType.SPATTACK,
                this.pokemonSpecies.getBaseStat(StatType.SPATTACK),
                this.pokemonIVs.get(StatType.SPATTACK), this.pokemonLevel, this.pokemonNature);

        this.startSpDefence = StatCalculator.calculate(StatType.SPDEFENCE,
                this.pokemonSpecies.getBaseStat(StatType.SPDEFENCE),
                this.pokemonIVs.get(StatType.SPDEFENCE), this.pokemonLevel, this.pokemonNature);

        this.startSpeed = StatCalculator.calculate(StatType.SPEED, this.pokemonSpecies.getBaseStat(StatType.SPEED),
                this.pokemonIVs.get(StatType.SPEED), this.pokemonLevel, this.pokemonNature);
    }
}
