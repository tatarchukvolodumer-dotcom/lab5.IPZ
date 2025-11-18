package work5.visitor;

/**
 * Клас для автомобіля, який містить компоненти (двигун, колеса, кузов).
 */
public class Car implements CarPart {
    private Engine engine;
    private Wheel[] wheels;
    private Body body;

    public Car(Engine engine, int numberOfWheels, Body body) {
        this.engine = engine;
        this.body = body;
        // Ініціалізація коліс
        this.wheels = new Wheel[numberOfWheels];
        for (int i = 0; i < numberOfWheels; i++) {
            this.wheels[i] = new Wheel(); // Ініціалізація кожного колеса
        }
    }

    @Override
    public void accept(Operation operation) {
        engine.accept(operation);
        for (Wheel wheel : wheels) {
            wheel.accept(operation); // Викликаємо accept для кожного колеса
        }
        body.accept(operation);
    }
}
