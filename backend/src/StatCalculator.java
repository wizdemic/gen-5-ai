public class StatCalculator {

    private StatCalculator() { }

    public static int calculate(StatType statType, int base, int iv, int level, Nature nature) {
        if (iv < 0 || iv > 31) {
            throw new IllegalArgumentException("IV must be 0-31: " + iv);
        }

        int core = (2 * base + iv) * level / 100;   // floor according to pkmn mechanics, but 
                                                    // int division rounds down

        if (statType == StatType.HP) {
            return core + level + 10;
        }
        return nature.apply(statType, core + 5);
    }
}