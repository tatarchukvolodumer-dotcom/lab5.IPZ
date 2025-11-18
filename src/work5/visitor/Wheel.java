package work5.visitor;

/**
 * Клас для колеса автомобіля.
 */
public class Wheel implements CarPart {
    private String state = "пошкоджено";
    private double repairCost = 100.0;
    private int replacementTime = 1;

    @Override
    public void accept(Operation operation) {
        operation.apply(this);
    }

    public double getRepairCost() {
        return repairCost;
    }

    public int getReplacementTime() {
        return replacementTime;
    }
}
