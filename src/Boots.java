public class Boots implements BootsAcces {

    private double speedBonus;

    public Boots(double speedBonus) {
        this.speedBonus = speedBonus;
    }

    @Override
    public double getSpeedBonus() {
        return speedBonus;
    }

    @Override
    public void applySpeed() {
        System.out.println("Speed bonus applied: " + speedBonus);
    }

    @Override
    public void removeSpeed() {
        System.out.println("Speed bonus removed: " + speedBonus);
    }
}