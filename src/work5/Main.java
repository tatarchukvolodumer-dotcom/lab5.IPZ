package work5;

import work5.visitor.*;
import work5.interpreter.*;

/**
 * Головний клас для демонстрації роботи шаблонів Visitor та Interpreter.
 * Цей клас демонструє, як працюють обидва шаблони, створюючи логічні вирази
 * для шаблону Interpreter і виконуючи операції ремонту для шаблону Visitor.
 */
public class Main {

    /**
     * Головний метод для демонстрації роботи шаблонів.
     * Виконується створення і обчислення логічних виразів для шаблону Interpreter,
     * а також виконання операцій з ремонту для шаблону Visitor.
     *
     * @param args аргументи командного рядка (не використовуються).
     */
    public static void main(String[] args) {

        // Демонстрація роботи шаблону Interpreter
        System.out.println("Демонстрація шаблону Interpreter:");

        // Створюємо контекст з початковими значеннями змінних
        work5.interpreter.Context context = new work5.interpreter.Context();
        context.setValue("x", true);
        context.setValue("y", false);
        context.setValue("z", true);

        // Створення логічного виразу (x AND y) OR (NOT z)
        work5.interpreter.Expression expression = new work5.interpreter.OrExpression(
                new work5.interpreter.AndExpression(new work5.interpreter.VariableExpression("x"), new work5.interpreter.VariableExpression("y")),
                new work5.interpreter.NotExpression(new work5.interpreter.VariableExpression("z"))
        );

        // Обчислення значення виразу
        boolean result = expression.interpret(context);

        // Виведення результату
        System.out.println("Результат виразу (x AND y) OR (NOT z): " + result);

        System.out.println("\n------------------------------------------------\n");

        // Демонстрація роботи шаблону Visitor
        System.out.println("Демонстрація шаблону Visitor:");

        // Створення елементів автомобіля
        work5.visitor.Car car = new work5.visitor.Car(new work5.visitor.Engine(), 4, new work5.visitor.Body());

        // Створення відвідувача для ремонту
        work5.visitor.RepairVisitor repairVisitor = new work5.visitor.RepairVisitor();
        car.accept(repairVisitor);

        // Виведення результату
        System.out.println("Загальна вартість ремонту: " + repairVisitor.getTotalCost());
        System.out.println("Загальний час ремонту: " + repairVisitor.getTotalTime() + " годин");
        repairVisitor.generateReport();
    }
}
