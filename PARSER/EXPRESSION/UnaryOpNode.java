package PARSER.EXPRESSION;
import PARSER.Environment;

public class UnaryOpNode implements Expression {
    private final String operator;
    private final Expression right;

    // Store the operator (like "-") and the expression it applies to
    public UnaryOpNode(String operator, Expression right) {
        this.operator = operator;
        this.right = right;
    }

    @Override
    public Object evaluate(Environment env) {
        // Evaluate the right side first
        Object rightVal = right.evaluate(env);

        if (rightVal instanceof Double) {
            double value = (Double) rightVal;
            // If the operator is a minus, negate the value
            if (operator.equals("-")) {
                return -value;
            }
        }

        throw new RuntimeException("Unknown unary operator: " + operator);
    }
}
