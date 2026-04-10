package EVALUATOR;

import java.util.List;
import TOKENIZER.*;
import PARSER.*;
import PARSER.INSTRUCTION.*;

public class Interpreter {

    public void run(String sourceCode) {
        try {
            // Step 1: Pass sourceCode to a new Tokenizer and get the token list.
            Tokenizer tokenizer = new Tokenizer(sourceCode);
            List<Token> tokens = tokenizer.tokenize();

            // Step 2: Pass the token list to a new Parser and get the instruction list.
            Parser parser = new Parser(tokens);
            List<Instruction> instructions = parser.parse();

            // Step 3: Create a new Environment, then execute each instruction.
            Environment env = new Environment();
            for (Instruction instruction : instructions) {
                instruction.execute(env);
            }

        } catch (RuntimeException e) {
            // If anything goes wrong in Phase 1, 2, or 3, we catch it here and print a clean error.
            System.err.println("SPEEK Error: " + e.getMessage());
        }
    }
}
