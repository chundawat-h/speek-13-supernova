package PARSER;

import java.util.HashMap;
import java.util.Map;

public class Environment {
    // Use a Map<String, Object> to store variable names and their values.
    private final Map<String, Object> values = new HashMap<>();

    // Store or update the value for the given variable name.
    public void set(String name, Object value) {
        values.put(name, value);
    }

    // Return the current value of the variable.
    public Object get(String name) {
        if (values.containsKey(name)) {
            return values.get(name);
        }

        // If the variable has not been defined, throw a RuntimeException
        // with a helpful message.
        throw new RuntimeException("Variable not defined: " + name);
    }
}
