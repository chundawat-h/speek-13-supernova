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
   // Provide getters for each field. No setters[cite: 76].
    public TokenType getType() {
        return type;
    }

    public String getValue() {
        return value;
    }

    public int getLine() {
        return line;
    }

   
    // Helper method to make printing your token list readable during debugging
    @Override
    public String toString() {
        return String.format("[%s: '%s' (Line %d)]", type, value, line);
    }
}

