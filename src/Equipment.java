public abstract class Equipment {

    protected int level;

    public Equipment(int level) {
        this.level = level;

    }

    public int getLevel() {
        return level;
    }

    public abstract double getRunSpeedDecrease(double baseRunSpeed);
}
