
public class RPGCharacter {

    private int level;

    private double maxHP;
    private double currentHP;

    private double maxMana;
    private double currentMana;

    private double baseRunSpeed;

    private Sword sword;
    private Shield shield;

    // constructor
    public RPGCharacter(int level, double baseRunSpeed) {
        this.level = level;
        this.baseRunSpeed = baseRunSpeed;

        this.maxHP = 100 + 10 * level;
        this.currentHP = maxHP;

        this.maxMana = 50 + 2 * level;
        this.currentMana = maxMana;
    }

    // เวลอัพ
    public void levelUp() {
        level++;

        maxHP = 100 + 10 * level;
        maxMana = 50 + 2 * level;

        currentHP = maxHP;
        currentMana = maxMana;
    }

    // ถือดาบ
    public void equipSword(Sword sword) {
        this.sword = sword;
    }

    // ถือโล่
    public void equipShield(Shield shield) {
        this.shield = shield;
    }

    // คำนวณค.เร็วเคลื่อนที่
    public double getRunSpeed() {
        double speed = baseRunSpeed * (0.1 + 0.03 * level);

        if (sword != null) {
            speed -= sword.getRunSpeedDecrease(baseRunSpeed);
        }

        if (shield != null) {
            speed -= shield.getRunSpeedDecrease(baseRunSpeed);
        }

        return Math.max(0, speed);
    }

    // โจมตี
    public void attack(RPGCharacter target) {
        double damage = 5;

        if (sword != null) {
            damage = sword.getDamage();
        }

        System.out.println("Damage: " + damage);

        target.takeDamage(damage);
    }

    // โดนตี
    public void takeDamage(double damage) {

        if (shield != null) {
            damage -= shield.getDefense();
        }

        damage = Math.max(0, damage);

        currentHP -= damage;
        currentHP = Math.max(0, currentHP);

        System.out.println("Received Damage: " + damage);
        System.out.println("Current HP: " + currentHP);
    }

    // getค่าต่างๆ
    public int getLevel() {
        return level;
    }

    public double getMaxHP() {
        return maxHP;
    }

    public double getCurrentHP() {
        return currentHP;
    }

    public double getMaxMana() {
        return maxMana;
    }

    public double getCurrentMana() {
        return currentMana;
    }

}
