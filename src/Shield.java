public class Shield extends Equipment {

    private double baseDefense;

    //ให้ค่าเวลต่อค่ากัน
    public Shield(int level, double baseDefense) {
        super(level);
        this.baseDefense = baseDefense;

    }
    //เวลอัพบวกค่ากัน
    public double getDefense() {
        return baseDefense * (1 + 0.05*level);
    }


    @Override
    public double getRunSpeedDecrease(double baseRunSpeed) {
        return baseRunSpeed * (0.1 + 0.08*level);

    }

    public void levelUp() {
        level++;

    }


}