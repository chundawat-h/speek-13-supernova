package PARSER.INSTRUCTION;
import PARSER.EXPRESSION.Expression;
import PARSER.Environment;

import java.util.List;

public class RepeatInstruction implements Instruction {
    private final Expression countExpression;
    private final List<Instruction> body;

    // Store: the repeat count and a List<Instruction> for the body. [cite: 181]
    public RepeatInstruction(Expression countExpression, List<Instruction> body) {
        this.countExpression = countExpression;
        this.body = body;
    }

    @Override
    public void execute(Environment env) {
        // 1. Evaluate how many times we need to loop
        Object result = countExpression.evaluate(env);

        // 2. Ensure it evaluated to a number
        if (result instanceof Double) {
            int count = ((Double) result).intValue();

            // 3. Loop that many times [cite: 185]
            for (int i = 0; i < count; i++) {
                // Execute every instruction inside the body [cite: 185]
                for (Instruction instruction : body) {
                    instruction.execute(env);
                }
            }
        } else {
            throw new RuntimeException("Repeat count must be a number.");
        }
    }
}
