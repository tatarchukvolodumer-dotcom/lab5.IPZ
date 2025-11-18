package work5.visitor;

/**
 * Відвідувач для виконання операцій ремонту автомобіля.
 * Обчислює загальну вартість ремонту та час.
 */
public class RepairVisitor implements Operation {
    private double totalCost = 0;
    private int totalTime = 0;

    @Override
    public void apply(Engine engine) {
        totalCost += engine.getRepairCost();
        totalTime += engine.getRepairTime();
    }

    @Override
    public void apply(Wheel wheel) {
        totalCost += wheel.getRepairCost();
        totalTime += wheel.getReplacementTime();
    }

    @Override
    public void apply(Body body) {
        totalCost += body.getRepairCost();
        totalTime += body.getRepairTime();
    }

    public double getTotalCost() {
        return totalCost;
    }

    public int getTotalTime() {
        return totalTime;
    }

    public void generateReport() {
        System.out.println("Звіт про ремонт:");
        System.out.println("Загальна вартість ремонту: " + totalCost);
        System.out.println("Загальний час ремонту: " + totalTime + " годин");
    }
}
