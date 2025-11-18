package work5.interpreter;

/**
 * Клас для змінних у логічних виразах.
 */
public class VariableExpression implements Expression {
    private String variable;

    public VariableExpression(String variable) {
        this.variable = variable;
    }

    @Override
    public boolean interpret(Context context) {
        return context.getValue(variable);
    }
}
