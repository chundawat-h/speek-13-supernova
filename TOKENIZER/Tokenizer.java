package TOKENIZER;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Tokenizer {
    // Store: the source string, current position, line number, and the list of tokens.
  private final String source;
  private int current = 0;
  private int line = 1;
  private final List<Token> tokens = new ArrayList<>();

    // A lookup table for our SPEEK keywords
  private static final Map<String, TokenType> KEYWORDS = new HashMap<>();
  static {
      KEYWORDS.put("let", TokenType.LET);
      KEYWORDS.put("be", TokenType.BE);
      KEYWORDS.put("say", TokenType.SAY);
      KEYWORDS.put("if", TokenType.IF);
      KEYWORDS.put("is", TokenType.IS); // You can map 'is' as the start of the condition
      KEYWORDS.put("greater", TokenType.GREATER); // Or handle them separately in your Enum
      KEYWORDS.put("than", TokenType.THAN);
      KEYWORDS.put("then", TokenType.THEN);
      KEYWORDS.put("repeat", TokenType.REPEAT);
      KEYWORDS.put("times", TokenType.TIMES);
  }

  public Tokenizer(String source) {
      this.source = source; // Store the source [cite: 194]
  }
  public List<Token> tokenize() {
        // Walk through source character by character [cite: 196]
        while (!isAtEnd()) {
            char c = advance();

            switch (c) {

				case '\r':
                    break;

                // Track 4 consecutive space for tab
                case ' ':
                    int spaceCount = 0;
                    while (peek() == ' ') {
                        advance();
                        spaceCount++;
                    }
                    for(int i = 0; i < spaceCount / 4; i++)
                        tokens.add(new Token(TokenType.TAB, "    ", line));
                    break;

                //  Track tab space for indentation
                case '\t':
                    tokens.add(new Token(TokenType.TAB, "\\t", line));
                    break;

                // Track line breaks
                case '\n':
                    line++;
                    tokens.add(new Token(TokenType.NEWLINE, "\\n", line));
                    break;

                // Single-character mathematical operators
                case '+':
                    tokens.add(new Token(TokenType.PLUS, "+", line));
                    break;
                case '*':
                    tokens.add(new Token(TokenType.MULTIPLY, "*", line));
                    break;
                case '-':
                    tokens.add(new Token(TokenType.MINUS, "-", line));
                    break;
                case '/':
                    tokens.add(new Token(TokenType.DIVIDE, "/", line));
                    break;

                // Strings start with a quote
                case '"':
                    readString();
                    break;

                default:
                    // If it's a digit, it's the start of a number
                    if (Character.isDigit(c)) {
                        readNumber(c);
                    }
                    // If it's a letter, it's a keyword or a variable name (identifier)
                    else if (Character.isLetter(c)) {
                        readIdentifierOrKeyword(c);
                    }
                    else {
                        throw new RuntimeException("Unexpected character '" + c + "' at line " + line);
                    }
                    break;
            }
        }

        // At the end, add a token of type EOF [cite: 198]
        tokens.add(new Token(TokenType.EOF, "", line));

        // Return the completed list [cite: 199]
        return tokens;
  }
  // --- HELPER METHODS ---

    private void readString() {
        StringBuilder sb = new StringBuilder();
        // Keep reading until we hit the closing quote or the end of the file
        while (!isAtEnd() && peek() != '"') {
            if (peek() == '\n') line++; // Handle multi-line strings if necessary
            sb.append(advance());
        }

        if (isAtEnd()) {
            throw new RuntimeException("Unterminated string at line " + line);
        }

        advance(); // Consume the closing '"'
        tokens.add(new Token(TokenType.STRING, sb.toString(), line));
    }

  private void readNumber(char firstChar) {
        StringBuilder sb = new StringBuilder();
        sb.append(firstChar);

        // Keep reading as long as the next character is a digit (or a decimal point)
        while (!isAtEnd() && (Character.isDigit(peek()) || peek() == '.')) {
            sb.append(advance());
        }

        tokens.add(new Token(TokenType.NUMBER, sb.toString(), line));
    }
	private void readIdentifierOrKeyword(char firstChar) {
        StringBuilder sb = new StringBuilder();
        sb.append(firstChar);

        // Keep reading as long as the next character is a letter or number (e.g., variable "x1")
        while (!isAtEnd() && Character.isLetterOrDigit(peek())) {
            sb.append(advance());
        }

        String text = sb.toString();
        // Check if this word is a reserved SPEEK keyword
        TokenType type = KEYWORDS.getOrDefault(text, TokenType.IDENTIFIER);

        tokens.add(new Token(type, text, line));
    }
	// Returns the current character and moves the pointer forward
    private char advance() {
        return source.charAt(current++);
    }

    // Looks at the current character without moving the pointer
    private char peek() {
        if (isAtEnd()) return '\0';
        return source.charAt(current);
    }

    // Checks if we have reached the end of the source code
    private boolean isAtEnd() {
        return current >= source.length();
    }
	  
}
