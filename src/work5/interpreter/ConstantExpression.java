package work5.interpreter;

/**
 * Клас для констант у логічних виразах.
 */
public class ConstantExpression implements Expression {
    private boolean value;

    public ConstantExpression(boolean value) {
        this.value = value;
    }

    @Override
    public boolean interpret(Context context) {
        return value;
    }
}
