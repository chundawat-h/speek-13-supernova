package PARSER.INSTRUCTION;

import PARSER.Environment;

public interface Instruction {
    // Execute this instruction, reading and writing variables via the Environment.
    void execute(Environment env);
}
