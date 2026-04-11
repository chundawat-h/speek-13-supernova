# SPEEK Interpreter 🚀

A custom, fully-functional tree-walk interpreter built from scratch in pure Java. This project parses and executes the **SPEEK** programming language, featuring lexical scanning, recursive descent parsing, and state-based Abstract Syntax Tree (AST) evaluation.

## ✨ Features

- **Custom Lexical Scanner:** Tokenizes raw text, handles strings, numbers, and dynamically converts IDE spaces (4 spaces) into strict Tab (`\t`) tokens.
- **Recursive Descent Parser:** Enforces operator precedence (BODMAS) and constructs a robust Abstract Syntax Tree.
- **Indentation-Aware Block Scoping:** Supports infinitely nested `if` and `repeat` blocks, gracefully resolving the dangling block problem.
- **Turing Complete:** Supports variable assignment, unary/binary math, conditionals, loops, and standard output.
- **CLI Integration:** Executes `.speek` files directly from the terminal using standard I/O.
- **Automated Testing:** Includes a built-in regression test suite for continuous validation.

## 🛠️ Architecture

The interpreter pipeline is divided into three distinct phases:
1. **Phase 1: Tokenizer (`Tokenizer.java`)** - Reads raw source code and converts it into a stream of syntax tokens.
2. **Phase 2: Parser (`Parser.java`)** - Analyzes the token stream, checks grammar rules, and builds the Abstract Syntax Tree (AST) using recursive descent.
3. **Phase 3: Evaluator (`Interpreter.java` & `Environment.java`)** - Traverses the AST, evaluates expressions, manages dynamic variable state in memory, and executes instructions.

## 📖 SPEEK Language Syntax

### Variables & Math
```text
let x be 10
let y be -5
let result be x - y * 2
say result
```

### Strings & Output
```text
let name be "Developer"
say "Hello, "
say name
```

### Conditionals
**Note**: Block bodies must be indented using a Tab (or 4 spaces).

```Plaintext
let score be 85
if score is greater than 50 then
    say "Pass"
```

### Loops & Nested Blocks
```Plaintext
let limit be 3
if limit is greater than 0 then
    repeat limit times
        say "Looping!"
```

# 🚀 Getting Started
## Prerequisites
Java Development Kit (JDK) 8 or higher.

### Installation

Clone the repository:
```Bash
git clone https://github.com/Sitare-University/class-project-speek-13-supernova.git
cd speek-interpreter
```

### Compilation
Compile the source code:
```Bash
javac *.java
```

## Usage
Create a file named speek.speek and add your code. Run the interpreter via the command line:

```Bash
java Main speek.speek
```

## 🧪 Testing
This project includes an automated regression testing suite (SpeekTestSuite.java). To run the core tests and edge cases (including nested blocks and unary operator checks):

```Bash
java SpeekTestSuite
```

## 👨‍💻 Author
#### Himanshu Srivastav