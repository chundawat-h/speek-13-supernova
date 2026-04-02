package TOKENIZER;

public class Token {
   // Fields:  type, raw text value, and the line number[cite: 72].
    private final TokenType type;
    private final String value;
    private final int line;

    // All fields must be set in the constructor[cite: 73].
    public Token(TokenType type, String value, int line) {
        this.type = type;
        this.value = value;
        this.line = line;
    }
}
