
public class MageCharacter extends RPGCharacter implements Mage {

    public MageCharacter(int level, double baseRunSpeed) {
        super(level, baseRunSpeed);
    }

    @Override
    public void castSpell() {
        System.out.println("Mage casts a spell!");
    }

    @Override
    public void useMana(double mana) {
        if (mana > 0 && getCurrentMana() >= mana) {
            setCurrentMana(getCurrentMana() - mana);
            System.out.println("Mana used: " + mana);
        } else {
            System.out.println("Not enough Mana!");
        }
    }

    @Override
    public void recoverMana(double mana) {
        if (mana > 0) {
            setCurrentMana(getCurrentMana() + mana);
            System.out.println("Mana recovered: " + mana);
        }
    }
}
