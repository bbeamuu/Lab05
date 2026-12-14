public class WarriorCharacter extends RPGCharacter implements Warrior {

    public WarriorCharacter(int level, double baseRunSpeed) {
        super(level, baseRunSpeed);
    }

    @Override
    public void attack() {
        System.out.println("Warrior attacks!");
    }

    @Override
    public void skill() {
        System.out.println("Warrior uses skill!");
    }

    @Override
    public void blockDamage() {
        System.out.println("Warrior blocks damage!");
    }
}