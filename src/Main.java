
public class Main {

    public static void main(String[] args) {

        // สร้างตลค. กับ มอน

        RPGCharacter hero = new RPGCharacter(1, 10);
        RPGCharacter monster = new RPGCharacter(1, 10);

        System.out.println("=======================");
        System.out.println("       RPG GAME ");
        System.out.println("=======================");

        // สร้างของ

        Sword sword = new Sword(1, 20);
        Shield shield = new Shield(1, 10);
        Ring ring = new Ring(20, 10, 5);
        Boots boots = new Boots(2);

        // ใสส่ของ  ถอดใช้เป็น  hero.equipSword(null); ไรงี้

        hero.equipSword(sword);
        hero.equipShield(shield);
        hero.equipRing(ring);
        hero.equipBoots(boots);

        // โชว์สแตท

        System.out.println("\n===== HERO STATUS =====");

        System.out.println("Level: " + hero.getLevel());
        System.out.println("HP: " + hero.getCurrentHP());
        System.out.println("Max HP: " + hero.getMaxHP());
        System.out.println("Mana: " + hero.getCurrentMana());
        System.out.println("Max Mana: " + hero.getMaxMana());
        System.out.println("Run Speed: " + hero.getRunSpeed());

        // โจมตี

        System.out.println("\n===== ATTACK =====");

        hero.attack(monster);

        System.out.println("Monster HP: " + monster.getCurrentHP());

        // โดนโจมตี

        System.out.println("\n===== TAKE DAMAGE =====");

        System.out.println("Monster attacks Hero!");
        hero.takeDamage(15);

        // สายเมจ

        System.out.println("\n===== MAGE =====");

        MageCharacter mage = new MageCharacter(1, 10);

        System.out.println("Initial Mana: " + mage.getCurrentMana());

        mage.castSpell();
        mage.useMana(20);

        System.out.println("Mana after spell: " + mage.getCurrentMana());

        mage.recoverMana(10);

        System.out.println("Mana after recovery: " + mage.getCurrentMana());

        // ทดสอบใช้มานา
        mage.useMana(100);

        // สายต่อสู้

        System.out.println("\n===== WARRIOR =====");

        WarriorCharacter warrior = new WarriorCharacter(1, 10);

        warrior.attack();
        warrior.skill();
        warrior.blockDamage();

        // ทดสอบของที่ใส่

        System.out.println("\n===== ACCESSORY STAT =====");

        Ring testRing = new Ring(20, 10, 5);
        Boots testBoots = new Boots(2);

        RPGCharacter accessoryHero = new RPGCharacter(1, 10);

        accessoryHero.equipRing(testRing);
        accessoryHero.equipBoots(testBoots);

        System.out.println("HP with Ring: " + accessoryHero.getMaxHP());
        System.out.println("Run Speed with Boots: " + accessoryHero.getRunSpeed());

        // เวลอัพ

        System.out.println("\n===== LEVEL UP =====");

        hero.levelUp();

        System.out.println("Level: " + hero.getLevel());
        System.out.println("Max HP: " + hero.getMaxHP());
        System.out.println("Current HP: " + hero.getCurrentHP());
        System.out.println("Max Mana: " + hero.getMaxMana());
        System.out.println("Current Mana: " + hero.getCurrentMana());

        // สแตทตอนจบการต่อสู้

        System.out.println("\n===== FINAL HERO STATUS =====");

        System.out.println("Level: " + hero.getLevel());
        System.out.println("HP: " + hero.getCurrentHP());
        System.out.println("Max HP: " + hero.getMaxHP());
        System.out.println("Mana: " + hero.getCurrentMana());
        System.out.println("Max Mana: " + hero.getMaxMana());
        System.out.println("Run Speed: " + hero.getRunSpeed());

    }
}
