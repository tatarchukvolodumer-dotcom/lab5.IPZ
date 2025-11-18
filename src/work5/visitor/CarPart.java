package work5.visitor;

/**
 * Інтерфейс для елементів автомобіля.
 * Використовується для прийому операцій від відвідувача.
 */
public interface CarPart {
    void accept(Operation operation);
}
