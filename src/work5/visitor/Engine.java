package work5.visitor;

/**
 * Клас для двигуна автомобіля.
 */
public class Engine implements CarPart {
    private String state = "пошкоджено";
    private double repairCost = 500.0;
    private int repairTime = 2;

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
