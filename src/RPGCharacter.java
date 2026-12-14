public class RPGCharacter {

    private int level;

    private double maxHP;
    private double currentHP;

    private double maxMana;
    private double currentMana;

    private double baseRunSpeed;

    private Sword sword;
    private Shield shield;
    private Ring ring;
    private Boots boots;

    // Constructor
    public RPGCharacter(int level, double baseRunSpeed) {
        this.level = level;
        this.baseRunSpeed = baseRunSpeed;

        this.maxHP = 100 + 10 * level;
        this.currentHP = maxHP;

        this.maxMana = 50 + 2 * level;
        this.currentMana = maxMana;
    }

    //bug
    // เวลอัพ
    public void levelUp() {
        level++;

        maxHP = 100 + 10 * level;

        if (ring != null) {
            maxHP += ring.getHPBonus();
        }

        maxMana = 50 + 2 * level;

        currentHP = maxHP;
        currentMana = maxMana;
    }

    // ใส่ดาบ
    public void equipSword(Sword sword) {
        this.sword = sword;
    }

    // ใส่โล่
    public void equipShield(Shield shield) {
        this.shield = shield;
    }

    // ใส่แหวน
    public void equipRing(Ring ring) {
        if (this.ring != null) {
            maxHP -= this.ring.getHPBonus();
            currentHP = Math.min(currentHP, maxHP);
        }

        this.ring = ring;

        if (ring != null) {
            maxHP += ring.getHPBonus();
            currentHP += ring.getHPBonus();
            currentHP = Math.min(currentHP, maxHP);
        }
    }

    // ใส่เกิบ
    public void equipBoots(Boots boots) {
        this.boots = boots;

        if (boots != null) {
            boots.applySpeed();
        }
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

        if (boots != null) {
            speed += boots.getSpeedBonus();
        }

        return Math.max(0, speed);
    }

    // ตี
    public void attack(RPGCharacter target) {
        double damage = 5;

        if (sword != null) {
            damage = sword.getDamage();
        }

        if (ring != null) {
            damage += ring.getAttackBonus();
        }

        System.out.println("Damage: " + damage);

        target.takeDamage(damage);
    }

    // โดนซัด
    public void takeDamage(double damage) {
        if (shield != null) {
            damage -= shield.getDefense();
        }

        if (ring != null) {
            damage -= ring.getDefBonus();
        }

        damage = Math.max(0, damage);

        currentHP -= damage;
        currentHP = Math.max(0, currentHP);

        System.out.println("Received Damage: " + damage);
        System.out.println("Current HP: " + currentHP);
    }

    // Get Level
    public int getLevel() {
        return level;
    }

    // Get Max HP
    public double getMaxHP() {
        return maxHP;
    }

    // Get Current HP
    public double getCurrentHP() {
        return currentHP;
    }

    // Get Max Mana
    public double getMaxMana() {
        return maxMana;
    }

    // Get Current Mana
    public double getCurrentMana() {
        return currentMana;
    }

    // Set Current Mana
    public void setCurrentMana(double mana) {
        this.currentMana = Math.max(0, Math.min(mana, maxMana));
    }
}