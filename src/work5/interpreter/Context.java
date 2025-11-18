package work5.interpreter;

import java.util.HashMap;
import java.util.Map;

/**
 * Клас для збереження значень змінних.
 */
public class Context {
    private Map<String, Boolean> values = new HashMap<>();

    public void setValue(String variable, boolean value) {
        values.put(variable, value);
    }

    public boolean getValue(String variable) {
        return values.get(variable);
    }
}
