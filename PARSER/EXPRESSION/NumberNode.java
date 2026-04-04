package PARSER.EXPRESSION;
import PARSER.Environment;

public class NumberNode implements Expression {
    private final double value;

    // Store the numeric value. Set it in the constructor. No setters.
    public NumberNode(double value) {
        this.value = value;
    }

    @Override
    public Object evaluate(Environment env) {
        // Return the stored number.
        return value;
    }
}
