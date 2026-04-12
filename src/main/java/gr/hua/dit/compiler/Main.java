package gr.hua.dit.compiler;

import gr.hua.dit.compiler.utils.TokenPrinter;

import java.io.*;

public class Main {

    public static void main(String[] args) {
        if (args.length == 0) {
            System.err.println("Usage: java -jar compiler-0.0.2.jar [-printTokens] <input_file.tony>");
            System.exit(1);
        }

        boolean printTokens = false;
        String fileName = null;

        // if -printTokens exists then printTokens == true
        // everything else it assumes it is the name of the file
        for (String arg : args) {
            if (arg.equals("-printTokens")) {
                printTokens = true;
            } else {
                fileName = arg;
            }
        }

        if (fileName == null) {
            System.err.println("Error: No input file specified.");
            System.exit(1);
        }

        try {
            Reader reader = new FileReader(fileName);
            Lexer l = new Lexer(reader);

            // if printTokens is specified in the arguments print the tokens
            if (printTokens) {
                TokenPrinter.printTokens(l);
            } else {
                System.out.println("Compiling file: " + fileName);
                System.out.println("Compilation successful (Parser is disabled for Phase 1).");
            }

            System.exit(0);

        } catch (FileNotFoundException e) {
            System.err.println("Error: File not found: " + fileName);
            System.exit(1);
        } catch (Exception e) {
            System.err.println("Error during execution: " + e.getMessage());
            System.exit(1);
        }
    }
}
