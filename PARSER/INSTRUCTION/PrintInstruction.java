package PARSER.INSTRUCTION;
import PARSER.EXPRESSION.Expression;
import PARSER.Environment;

public class PrintInstruction implements Instruction {
    private final Expression expression;

    // Store the expression to print.
    public PrintInstruction(Expression expression) {
        this.expression = expression;
    }

    @Override
    public void execute(Environment env) {
        // Evaluate the expression and print the result to standard output.
        Object result = expression.evaluate(env);
        if ((result instanceof Double)) {
            if ((double) result % 1 == 0)
                System.out.println(((Double) result).intValue());
            else
                System.out.println(result);
        } else {
            System.out.println(result);
        }
    }
}
