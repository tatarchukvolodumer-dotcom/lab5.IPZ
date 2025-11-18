package work5.visitor;

/**
 * Клас для кузова автомобіля.
 */
public class Body implements CarPart {
    private String state = "подряпини";
    private double repairCost = 200.0;
    private int repairTime = 3;

    @Override
    public void accept(Operation operation) {
        operation.apply(this);
    }

    public double getRepairCost() {
        return repairCost;
    }

    public int getRepairTime() {
        return repairTime;
    }
}
