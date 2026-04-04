package PARSER.EXPRESSION;
import PARSER.Environment;

public class BinaryOpNode implements Expression {
    private final Expression left;
    private final String operator;
    private final Expression right;

    // Store the three components of a binary operation [cite: 116, 117]
    public BinaryOpNode(Expression left, String operator, Expression right) {
        this.left = left;
        this.operator = operator;
        this.right = right;
    }

    @Override
    public Object evaluate(Environment env) {
        // 1. Evaluate both sides to get their final values [cite: 120, 121]
        double leftVal = (double) left.evaluate(env);
        double rightVal = (double) right.evaluate(env);

        // 2. Apply the operator to the two results [cite: 122]
        switch (operator) {
            case "+":
                return leftVal + rightVal;
            case "-":
                return leftVal - rightVal;
            case "*":
                return leftVal * rightVal;
            case "/":
                return leftVal / rightVal;
            case ">":
                return leftVal > rightVal;
            default:
                throw new RuntimeException("Unknown operator: " + operator);
        }
    }
}