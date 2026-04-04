package PARSER.EXPRESSION;
import PARSER.Environment;

public class StringNode implements Expression {
    private final String value;

    // Store the string value. Set it in the constructor. No setters.
    public StringNode(String value) {
        this.value = value;
    }

    @Override
    public Object evaluate(Environment env) {
        // Return the stored string.
        return value;
    }
}
