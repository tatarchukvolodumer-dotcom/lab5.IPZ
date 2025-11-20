package work5.interpreter;

/**
 * Клас, який виконує інтерпретацію виразів відповідно до граматики.
 */
public class Interpreter {

    /**
     * Метод для інтерпретації виразу в контексті.
     *
     * @param expression вираз, який потрібно інтерпретувати
     * @param context контекст, що містить значення змінних
     * @return результат інтерпретації виразу
     */
    public boolean interpret(Expression expression, Context context) {
        return expression.interpret(context);
    }
}
