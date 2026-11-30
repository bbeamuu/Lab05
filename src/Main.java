
public class Main {

    public static void main(String[] args) {

        // สร้างตลค.
        RPGCharacter hero = new RPGCharacter(1, 10);
        RPGCharacter monster = new RPGCharacter(1, 8);

        // สร้างดาบโล่
        Sword sword = new Sword(1, 20);
        Shield shield = new Shield(1, 10);

        // ถือของ
        hero.equipSword(sword);
        hero.equipShield(shield);

        // แสดงสถานะเรา
        System.out.println("===== HERO STATUS =====");
        System.out.println("Level: " + hero.getLevel());
        System.out.println("HP: " + hero.getCurrentHP());
        System.out.println("Max HP: " + hero.getMaxHP());
        System.out.println("Mana: " + hero.getCurrentMana());
        System.out.println("Max Mana: " + hero.getMaxMana());
        System.out.println("Run Speed: " + hero.getRunSpeed());

        // โจมตีมอน
        System.out.println("\n===== ATTACK =====");
        hero.attack(monster);

        // แสดงสถานะมอน
        System.out.println("Monster HP: " + monster.getCurrentHP());

        // โดนมอนตี
        System.out.println("\n===== TAKE DAMAGE =====");
        monster.attack(hero);

        // แสดงสถานะล่าสุด
        System.out.println("\n===== FINAL STATUS =====");
        System.out.println("Hero HP: " + hero.getCurrentHP());
        System.out.println("Hero Mana: " + hero.getCurrentMana());
        System.out.println("Hero Run Speed: " + hero.getRunSpeed());

        // เวลอัพ
        hero.levelUp();

        System.out.println("\n===== LEVEL UP =====");
        System.out.println("Level: " + hero.getLevel());
        System.out.println("Max HP: " + hero.getMaxHP());
        System.out.println("Max Mana: " + hero.getMaxMana());
    }
}
