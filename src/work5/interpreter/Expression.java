package work5.interpreter;

/**
 * Інтерфейс для логічних виразів.
 * Містить метод для інтерпретації виразу.
 */
public interface Expression {
    boolean interpret(Context context);
}
