package PARSER;
import TOKENIZER.*;
import PARSER.INSTRUCTION.*;
import PARSER.EXPRESSION.*;
import java.util.ArrayList;
import java.util.List;

public class Parser {
    // Store: the token list and a current index tracking which token you are looking at right now[cite: 206].
    private final List<Token> tokens;
    private int current = 0;

    public Parser(List<Token> tokens) {
        // Store the token list[cite: 208].
        this.tokens = tokens;
    }

    // Read through tokens and build the list of Instructions[cite: 212].
    public List<Instruction> parse() {
        List<Instruction> instructions = new ArrayList<>();

        // Keep parsing instructions until we hit the end of the file
        while (!isAtEnd()) {
            // Ignore newlines and stray tabs between instructions
            if (match(TokenType.NEWLINE) || match(TokenType.TAB)) continue;

            instructions.add(parseInstruction(0));
        }

        return instructions; // Return the completed list[cite: 212].
    }

    // --- PARSING RULES (THE GRAMMAR) ---

    // --- Update parseInstruction to recognize 'repeat' ---
    private Instruction parseInstruction(int currentIndent) {
        if (match(TokenType.LET)) return parseAssign();
        if (match(TokenType.SAY)) return parsePrint();
        if (match(TokenType.IF))  return parseIf(currentIndent);
        if (match(TokenType.REPEAT)) return parseRepeat(currentIndent); // ADDED: Check for 'repeat' loops

        throw new RuntimeException("Expected an instruction at line " + peek().getLine());
    }

    // --- ADDED: Logic to parse loop blocks ---
    private Instruction parseRepeat(int currentIndent) {
        // 1. We matched 'repeat', so grab the number of times
        Expression count = parseExpression();

        // 2. Consume the keyword 'times'
        consume(TokenType.TIMES, "Expected 'times' after repeat count");

        // 3. Parse the indented body using our new helper!
        List<Instruction> body = parseBlock(currentIndent + 1);

        return new RepeatInstruction(count, body);
    }

    private Instruction parseAssign() {
        // We already matched 'let', so the next token MUST be the variable name
        Token nameToken = consume(TokenType.IDENTIFIER, "Expected variable name after 'let'.");
        String variableName = nameToken.getValue();

        // The next token MUST be 'be'
        consume(TokenType.BE, "Expected 'be' after variable name.");

        // Grab the value we are assigning
        Expression value = parseExpression();

        // Return the finished AST node!
        return new AssignInstruction(variableName, value);
    }

    private Instruction parsePrint() {
        // We already matched 'say', so grab the expression to print
        Expression value = parseExpression();
        return new PrintInstruction(value);
    }

    // --- EXPRESSION PARSING (ORDER OF OPERATIONS) ---

    // 1. Start here: handles + and - [cite: 220]
    private Expression parseExpression() {
        return parseTerm();
    }

    // 2. Term handles + and -
    private Expression parseTerm() {
        // First, grab the left side (which might be a factor) [cite: 223]
        Expression expr = parseFactor();

        // Check if there is a + or - after it
        while (match(TokenType.PLUS) || match(TokenType.MINUS)) {
            String operator = previous().getValue();
            Expression right = parseFactor(); // Grab the right side
            expr = new BinaryOpNode(expr, operator, right); // Combine them into a tree node
        }

        return expr;
    }

    // 3. Factor handles * and / [cite: 221]
    private Expression parseFactor() {
        // First, grab the primary value (number/variable) [cite: 223]
        Expression expr = parseUnary();

        // Check if there is a * or / after it
        while (match(TokenType.MULTIPLY) || match(TokenType.DIVIDE)) {
            String operator = previous().getValue();
            Expression right = parseUnary(); // Grab the right side
            expr = new BinaryOpNode(expr, operator, right); // Combine them
        }

        return expr;
    }

    // 3.5. Unary handles single-prefix operators like '-'
    private Expression parseUnary() {
        // If we see a minus sign right away, it's a negative number!
        if (match(TokenType.MINUS)) {
            String operator = previous().getValue();

            // We call parseUnary recursively here to allow things like --10
            Expression right = parseUnary();
            return new UnaryOpNode(operator, right);
        }

        // If no minus sign, just proceed to primary values (numbers/strings/vars)
        return parsePrimary();
    }

    // 4. Primary handles single values (the bottom of the tree)
    private Expression parsePrimary() {
        if (match(TokenType.NUMBER)) {
            double value = Double.parseDouble(previous().getValue());
            return new NumberNode(value);
        }

        // ADDED: Handle String tokens
        if (match(TokenType.STRING)) {
            // Retrieve the text value without the surrounding quotes
            return new StringNode(previous().getValue());
        }

        if (match(TokenType.IDENTIFIER)) {
            return new VariableNode(previous().getValue());
        }

        throw new RuntimeException("Expected an expression (number, string, or variable) at line " + peek().getLine());
    }

    // --- ADDED: Block Parsing Logic ---
    private List<Instruction> parseBlock(int currentIndent) {
        List<Instruction> body = new ArrayList<>();

        // Skip the newline immediately after 'then' or 'times'
        while (match(TokenType.NEWLINE));

        // Keep reading instructions ONLY if the line starts with a TAB
        while (checkIndentation(currentIndent)) {
            for(int i=0; i<currentIndent; i++) advance();
            body.add(parseInstruction(currentIndent));

            // After parsing the instruction, consume any newlines before checking for the next tab
            while (match(TokenType.NEWLINE));
        }

        return body;
    }

    private Instruction parseIf(int currentIndent) {
        // 1. Grab the left side of the condition (e.g., 'score')
        Expression left = parseExpression();

        // 2. Consume the SPEEK specific phrasing "is greater than"
        consume(TokenType.IS, "Expected 'is'");
        consume(TokenType.GREATER, "Expected 'greater'");
        consume(TokenType.THAN, "Expected 'than'");

        // 3. Grab the right side of the condition (e.g., '50')
        Expression right = parseExpression();

        // 4. Combine them into a condition expression using our upgraded BinaryOpNode
        Expression condition = new BinaryOpNode(left, ">", right);

        // 5. Consume 'then'
        consume(TokenType.THEN, "Expected 'then' after condition");

        // 6. Parse the indented body using our new helper!
        List<Instruction> body = parseBlock(currentIndent + 1);

        return new IfInstruction(condition, body);
    }

    // --- ADDED: Nested Block Indentation Checker ---
    private boolean checkIndentation(int expectedLevel) {
        // Prevent OutOfBounds errors
        if (current + expectedLevel >= tokens.size()) return false;

        // Check that we have the exact number of expected TABs
        for (int i = 0; i < expectedLevel; i++) {
            if (tokens.get(current + i).getType() != TokenType.TAB) {
                return false;
            }
        }

        // The very next token must NOT be a TAB (otherwise it's too deep)
        if (current + expectedLevel < tokens.size() &&
                tokens.get(current + expectedLevel).getType() == TokenType.TAB) {
            return false;
        }

        return true;
    }

    // --- NAVIGATION HELPERS ---

    // Checks if the current token matches the given type. If yes, it moves forward.
    private boolean match(TokenType type) {
        if (check(type)) {
            advance();
            return true;
        }
        return false;
    }

    // Forces the current token to be a specific type, otherwise crashes with your error message.
    private Token consume(TokenType type, String errorMessage) {
        if (check(type)) return advance();
        throw new RuntimeException(errorMessage + " at line " + peek().getLine());
    }

    // Checks the current token type without moving forward.
    private boolean check(TokenType type) {
        if (isAtEnd()) return false;
        return peek().getType() == type;
    }

    // Moves the pointer forward and returns the token we just passed.
    private Token advance() {
        if (!isAtEnd()) current++;
        return previous();
    }

    // Returns the token we are currently looking at.
    private Token peek() {
        return tokens.get(current);
    }

    // Returns the token immediately behind us.
    private Token previous() {
        return tokens.get(current - 1);
    }

    // Checks if we have reached the mandatory EOF token.
    private boolean isAtEnd() {
        return peek().getType() == TokenType.EOF;
    }
}