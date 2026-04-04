package PARSER.EXPRESSION;
import PARSER.Environment;

public class VariableNode implements Expression {
    private final String name;

    // Store the variable name as a String. Set it in the constructor. No setters.
    public VariableNode(String name) {
        this.name = name;
    }

    @Override
    public Object evaluate(Environment env) {
        // Ask the Environment for the current value of this variable.
        return env.get(name);
    }
}
