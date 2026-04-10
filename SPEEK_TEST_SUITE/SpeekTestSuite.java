package SPEEK_TEST_SUITE;
import java.util.ArrayList;
import java.util.List;
import EVALUATOR.Interpreter;

public class SpeekTestSuite {

    // 1. A simple container for our test cases
    public static void main(String[] args) {
        List<TestCase> tests = new ArrayList<>();

        // --- CORE PDF TEST CASES ---

        // Program 1: Arithmetic and variables [cite: 348-354]
        tests.add(new TestCase("Program 1 - Arithmetic",
                "let x be 10\n" +
                        "let y be 3\n" +
                        "let result be x + y * 2\n" +
                        "say result"
        ));

        // Program 2: String output [cite: 355-361]
        tests.add(new TestCase("Program 2 - Strings",
                "let name be \"Sitare\"\n" +
                        "say name\n" +
                        "say \"Hello from SPEEK\""
        ));

        // Program 3: Conditional (Updated with \t for block parsing) [cite: 362-367]
        tests.add(new TestCase("Program 3 - Conditional",
                "let score be 85\n" +
                        "if score is greater than 50 then\n" +
                        "\tsay \"Pass\""
        ));

        // Program 4: Loop (Updated with \t for block parsing) [cite: 368-379]
        tests.add(new TestCase("Program 4 - Loop",
                "let i be 1\n" +
                        "repeat 4 times\n" +
                        "\tsay i\n" +
                        "\tlet i be i + 1"
        ));

        // --- CUSTOM EDGE CASES (Add your own here!) ---

        tests.add(new TestCase("Edge Case 1 - Conditional Fails (Should print nothing)",
                "let score be 40\n" +
                        "if score is greater than 50 then\n" +
                        "\tsay \"Pass\"\n" +
                        "say \"Check complete.\""
        ));

        tests.add(new TestCase("Edge Case 2 - Unary Operator",
                "let x be -10\n" +
                        "let y be x - -10\n" +
                        "let z be -x - y\n" +
                        "say x\n" +
                        "say y\n" +
                        "say z\n" +
                        "say \"Check complete.\""
        ));


        // --- THE TEST RUNNER ---
        System.out.println("========== STARTING SPEEK TEST SUITE ==========\n");
        Interpreter interpreter = new Interpreter();
        int passed = 0;

        for (int i = 0; i < tests.size(); i++) {
            TestCase test = tests.get(i);
            System.out.println("--- Running Test " + (i + 1) + ": " + test.name + " ---");

            try {
                // Run the interpreter on the test's source code
                interpreter.run(test.sourceCode);
                passed++;
            } catch (Exception e) {
                // If the interpreter throws a RuntimeException, we catch it here
                // so the rest of the test suite can continue running.
                System.err.println("❌ TEST CRASHED: " + e.getMessage());
            }

            System.out.println(); // Blank line for readability
        }

        System.out.println("========== TEST SUITE COMPLETE ==========");
        System.out.println("Successfully executed " + passed + " out of " + tests.size() + " tests.");
    }
}
