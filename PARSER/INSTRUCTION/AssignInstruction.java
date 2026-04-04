package PARSER.INSTRUCTION;
import PARSER.EXPRESSION.Expression;
import PARSER.Environment;

public class AssignInstruction implements Instruction {
    private final String variableName;
    private final Expression expression;

    // Store the variable name and the expression whose value will be assigned.
    public AssignInstruction(String variableName, Expression expression) {
        this.variableName = variableName;
        this.expression = expression;
    }

    @Override
    public void execute(Environment env) {
        // Evaluate the expression to get the final value
        Object result = expression.evaluate(env);

        // Store that result in the Environment under the variable name
        env.set(variableName, result);
    }
}