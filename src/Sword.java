
public class Sword extends Equipment {

    private double baseDamage;

    //ให้ค่าเวลต่อค่าตี
    public Sword(int level, double baseDamage) {
        super(level);
        this.baseDamage = baseDamage;
    }

    //เวลอัพบวกค่าตี
    public double getDamage() {
        return baseDamage * (1 + 0.1 * level);
    }

    @Override
    public double getRunSpeedDecrease(double baseRunSpeed) {
        return baseRunSpeed * (0.1 + 0.04 * level);
    }

    public void levelUp() {
        level++;
    }
}
