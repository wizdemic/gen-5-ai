import java.util.*;

public enum Type {
    NORMAL,
    FIRE,
    WATER,
    ELECTRIC,
    GRASS,
    ICE,
    FIGHTING,
    POISON,
    GROUND,
    FLYING,
    PSYCHIC,
    BUG,
    ROCK,
    GHOST,
    DRAGON,
    DARK,
    STEEL;

    private static final int[][] TYPECHART = new int[17][17];
    static {
        for (int[] row : TYPECHART) {
            Arrays.fill(row, 100);
        }
        // Normal
        allocateFactor(NORMAL, ROCK, 50);
        allocateFactor(NORMAL, GHOST, 0);
        allocateFactor(NORMAL, STEEL, 50);
        // Fire
        allocateFactor(FIRE, FIRE, 50);
        allocateFactor(FIRE, WATER, 50);
        allocateFactor(FIRE, GRASS, 200);
        allocateFactor(FIRE, ICE, 200);
        allocateFactor(FIRE, BUG, 200);
        allocateFactor(FIRE, ROCK, 50);
        allocateFactor(FIRE, DRAGON, 50);
        allocateFactor(FIRE, STEEL, 200);
        // Water
        allocateFactor(WATER, FIRE, 200);
        allocateFactor(WATER, WATER, 50);
        allocateFactor(WATER, GRASS, 50);
        allocateFactor(WATER, GROUND, 200);
        allocateFactor(WATER, ROCK, 200);
        allocateFactor(WATER, DRAGON, 50);
        // Electric
        allocateFactor(ELECTRIC, WATER, 200);
        allocateFactor(ELECTRIC, ELECTRIC, 50);
        allocateFactor(ELECTRIC, GRASS, 50);
        allocateFactor(ELECTRIC, GROUND, 0);
        allocateFactor(ELECTRIC, FLYING, 200);
        allocateFactor(ELECTRIC, DRAGON, 50);
        // Grass
        allocateFactor(GRASS, FIRE, 50);
        allocateFactor(GRASS, WATER, 200);
        allocateFactor(GRASS, GRASS, 50);
        allocateFactor(GRASS, POISON, 50);
        allocateFactor(GRASS, GROUND, 200);
        allocateFactor(GRASS, FLYING, 50);
        allocateFactor(GRASS, BUG, 50);
        allocateFactor(GRASS, ROCK, 200);
        allocateFactor(GRASS, DRAGON, 50);
        allocateFactor(GRASS, STEEL, 50);
        // Ice
        allocateFactor(ICE, FIRE, 50);
        allocateFactor(ICE, WATER, 50);
        allocateFactor(ICE, GRASS, 200);
        allocateFactor(ICE, ICE, 50);
        allocateFactor(ICE, GROUND, 200);
        allocateFactor(ICE, FLYING, 200);
        allocateFactor(ICE, DRAGON, 200);
        allocateFactor(ICE, STEEL, 50);
        // Fighting
        allocateFactor(FIGHTING, NORMAL, 200);
        allocateFactor(FIGHTING, ICE, 200);
        allocateFactor(FIGHTING, POISON, 50);
        allocateFactor(FIGHTING, FLYING,50);
        allocateFactor(FIGHTING, PSYCHIC, 50);
        allocateFactor(FIGHTING, BUG, 50);
        allocateFactor(FIGHTING, ROCK, 200);
        allocateFactor(FIGHTING, GHOST, 0);
        allocateFactor(FIGHTING, DARK, 200);
        allocateFactor(FIGHTING, STEEL, 200);
        // Poison
        allocateFactor(POISON, GRASS, 200);
        allocateFactor(POISON, POISON, 50);
        allocateFactor(POISON, GROUND, 50);
        allocateFactor(POISON, ROCK, 50);
        allocateFactor(POISON, GHOST, 50);
        allocateFactor(POISON, STEEL, 0);
        // Ground
        allocateFactor(GROUND, FIRE, 200);
        allocateFactor(GROUND, ELECTRIC, 200);
        allocateFactor(GROUND, GRASS, 50);
        allocateFactor(GROUND, POISON, 200);
        allocateFactor(GROUND, FLYING, 0);
        allocateFactor(GROUND, BUG, 50);
        allocateFactor(GROUND, ROCK, 200);
        allocateFactor(GROUND, STEEL, 200);
        // Flying
        allocateFactor(FLYING, ELECTRIC, 50);
        allocateFactor(FLYING, GRASS, 200);
        allocateFactor(FLYING, FIGHTING, 200);
        allocateFactor(FLYING, BUG, 200);
        allocateFactor(FLYING, ROCK, 50);
        allocateFactor(FLYING, STEEL, 50);
        // Psychic
        allocateFactor(PSYCHIC, FIGHTING, 200);
        allocateFactor(PSYCHIC, POISON, 200);
        allocateFactor(PSYCHIC, PSYCHIC, 50);
        allocateFactor(PSYCHIC, DARK, 0);
        allocateFactor(PSYCHIC, STEEL, 50);
        // Bug
        allocateFactor(BUG, FIRE, 50);
        allocateFactor(BUG, GRASS, 200);
        allocateFactor(BUG, FIGHTING, 50);
        allocateFactor(BUG, POISON, 50);
        allocateFactor(BUG, FLYING, 50);
        allocateFactor(BUG, PSYCHIC, 200);
        allocateFactor(BUG, GHOST, 50);
        allocateFactor(BUG, DARK, 200);
        allocateFactor(BUG, STEEL, 50);
        // Rock
        allocateFactor(ROCK, FIRE, 200);
        allocateFactor(ROCK, ICE, 200);
        allocateFactor(ROCK, FIGHTING, 50);
        allocateFactor(ROCK, GROUND, 50);
        allocateFactor(ROCK, FLYING, 200);
        allocateFactor(ROCK, BUG, 200);
        allocateFactor(ROCK, STEEL, 50);
        // Ghost
        allocateFactor(GHOST, NORMAL, 0);
        allocateFactor(GHOST, PSYCHIC, 200);
        allocateFactor(GHOST, GHOST, 200);
        allocateFactor(GHOST, DARK, 50);
        allocateFactor(GHOST, STEEL, 50);
        // Dragon
        allocateFactor(DRAGON, DRAGON, 200);
        allocateFactor(DRAGON, STEEL, 50);
        // Dark
        allocateFactor(DARK, FIGHTING, 50);
        allocateFactor(DARK, PSYCHIC, 200);
        allocateFactor(DARK, GHOST, 200);
        allocateFactor(DARK, DARK, 50);
        allocateFactor(DARK, STEEL, 50);
        // Steel
        allocateFactor(STEEL, FIRE, 50);
        allocateFactor(STEEL, WATER, 50);
        allocateFactor(STEEL, ELECTRIC, 50);
        allocateFactor(STEEL, ICE, 200);
        allocateFactor(STEEL, ROCK, 200);
        allocateFactor(STEEL, STEEL, 50);
    }

    private static void allocateFactor(Type attacker, Type defender, int factor) {
        TYPECHART[attacker.ordinal()][defender.ordinal()] = factor;
    }

    public static void main(String[] args) {
        int ordinalNumber = 0;
        for (int[] row : TYPECHART) {
            System.out.print(ordinalNumber + ": ");
            for (int i : row) {
                System.out.print(i);
                System.out.print(" ");
            }
            System.out.println();
            ordinalNumber++;
        }
    }

}