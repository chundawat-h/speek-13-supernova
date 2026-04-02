package TOKENIZER;

public enum TokenType {
    // 1. Literals (Values and Names)
    NUMBER,       // e.g., 10, 3.14
    STRING,       // e.g., "Sitare", "Hello"
    IDENTIFIER,   // Variable names e.g., x, result, score

    // 2. TOKENIZER Specific Keywords
    LET,
    BE,
    SAY,
    IF,
    IS,
    GREATER,
    THAN,
    THEN,
    REPEAT,
    TIMES,

    // 3. Mathematical Operators
    PLUS,         // +
    MINUS,        // -
    MULTIPLY,     // *
    DIVIDE,       // /

    // 4. Structural Tokens
    NEWLINE,      // Helpful for knowing when an instruction ends
    TAB,          // Added: To track block indentation
    EOF           // End of File (Mandatory)
}
