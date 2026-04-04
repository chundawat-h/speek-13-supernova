package PARSER.EXPRESSION;

import PARSER.Environment;

public interface Expression {
    // Evaluate this expression using the current variable store.
    Object evaluate(Environment env);
}