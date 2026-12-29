public class Stat {
    private StatType statType;
    private int statNumber;

    public Stat(StatType statType, int statNumber) {
        this.statType = statType;
        this.statNumber = statNumber;
    }

    public StatType getstatType() {
        return this.statType;
    }

    public int getstatNumber() {
        return this.statNumber;
    }
}