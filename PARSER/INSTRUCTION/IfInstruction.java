package PARSER.INSTRUCTION;
import PARSER.EXPRESSION.Expression;
import PARSER.Environment;

import java.util.List;

public class IfInstruction implements Instruction {
    private final Expression condition;
    private final List<Instruction> body;

    // Store: the condition expression and a List<Instruction> for the body.
    public IfInstruction(Expression condition, List<Instruction> body) {
        this.condition = condition;
        this.body = body;
    }

    @Override
    public void execute(Environment env) {
        // Evaluate the condition.
        Object result = condition.evaluate(env);

        // Check if the result is true, then execute each instruction in the body.
        if (result instanceof Boolean && (Boolean) result) {
            for (Instruction instruction : body) {
                instruction.execute(env);
            }
        }
    }
}
