package gr.hua.dit.compiler.utils;

/**
 * Parses command-line arguments to configure the compiler's execution flags
 * Supports flags for debugging
 *      -printTokens: Printing Tokens
 *      -printAST: Printing a basic AST representation
 *      -printSymbols: Prints the Symbol Table after Semantic Analysis
 */
public class ArgumentParser {
    private boolean printTokens = false;
    private boolean printAST = false;
    private boolean printSymbols = false;
    private String fileName = null;

    public ArgumentParser(String[] args) {
        if (args.length == 0) {
            printUsageAndExit();
        }

        for (String arg : args) {
            if (arg.equals("-printTokens")) {
                printTokens = true;
            }
            else if (arg.equals("-printAST")) {
                printAST = true;
            }
            else if (arg.equals("-printSymbols")) {
                printSymbols = true;
            }
            else if (arg.startsWith("-")) {
                System.err.println("Warning: Unknown flag " + arg);
            }
            else {
                if (fileName == null) {
                    fileName = arg;
                }
                else {
                    System.err.println("Warning: Multiple files specified. Ignoring " + arg);
                }
            }
        }

        if (fileName == null) {
            System.err.println("Error: No input file specified.");
            printUsageAndExit();
        }
    }

    private void printUsageAndExit() {
        System.err.println("Usage: java -jar compiler-0.0.2.jar [-printTokens] [-printAST] [-printSymbols] <input_file>");
        System.exit(1);
    }

    public boolean isPrintTokens() { return printTokens; }
    public boolean isPrintAST() { return printAST; }
    public boolean isPrintSymbols() { return printSymbols; }
    public String getFileName() { return fileName; }
}
