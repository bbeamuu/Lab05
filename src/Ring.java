public class Ring implements RingAcces {

    private double hpBonus;
    private double attackBonus;
    private double defBonus;

    public Ring(double hpBonus, double attackBonus, double defBonus) {
        this.hpBonus = hpBonus;
        this.attackBonus = attackBonus;
        this.defBonus = defBonus;
    }

    @Override
    public double getHPBonus() {
        return hpBonus;
    }

    @Override
    public double getAttackBonus() {
        return attackBonus;
    }

    @Override
    public double getDefBonus() {
        return defBonus;
    }
}