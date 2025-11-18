package work5.visitor;

/**
 * Інтерфейс для операцій, які можуть бути застосовані до елементів автомобіля.
 */
public interface Operation {
    void apply(Engine engine);
    void apply(Wheel wheel);
    void apply(Body body);
}
