import EVALUATOR.Interpreter;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class Main {
    public static void main(String[] args) {
        // 1. Check if the user actually provided a file path when running the program
        if (args.length < 1) {
            System.out.println("Usage: java Main <path_to_file.speek>");
            System.exit(1); // Exit with an error code
        }

        // The file path is the first argument passed in the terminal
        String filePath = args[0];

        try {
            // 2. Read the entire contents of the file into a single String
            String sourceCode = new String(Files.readAllBytes(Paths.get(filePath)));

            // Printing source code
            // System.out.println("Source code: " + sourceCode);

            // 3. Pass that String to the Interpreter
            Interpreter interpreter = new Interpreter();
            interpreter.run(sourceCode);

        } catch (IOException e) {
            // Handle the case where the file doesn't exist or can't be read
            System.err.println("Could not read file '" + filePath + "'. Error: " + e.getMessage());
        }
    }
}
