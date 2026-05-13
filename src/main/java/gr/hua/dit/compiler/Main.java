package gr.hua.dit.compiler;

import gr.hua.dit.compiler.ast.Program;
import gr.hua.dit.compiler.errors.SemanticException;
import gr.hua.dit.compiler.symbols.SymbolTable;
import gr.hua.dit.compiler.utils.ASTPrinter;
import gr.hua.dit.compiler.utils.SymbolTablePrinter;
import gr.hua.dit.compiler.utils.TokenPrinter;
import java_cup.runtime.Symbol;

import java.io.*;

/**
 * Compiler entry point
 * It handles basic command-line arguments for
 *      1. -printTokens: Printing Tokens
 *      2. -printAST: Printing a basic AST representation
 *      3. -printSymbols: Prints the Symbol Table after Semantic Analysis
 */
public class Main {

    public static boolean printSymbols = false; // so FuncDef can access it

    public static void main(String[] args) {
        if (args.length == 0) {
            System.err.println("Usage: java -jar compiler-0.0.2.jar [-printTokens] [-printAST] <input_file.tony>");
            System.exit(1);
        }

        boolean printTokens = false;
        boolean printAST = false;
        String fileName = null;

        // parse the args
        for (String arg : args) {
            if (arg.equals("-printTokens")) {
                printTokens = true;
            } else if (arg.equals("-printAST")) {
                printAST = true;
            } else if (arg.equals("-printSymbols")) {
                printSymbols = true;
            } else if (arg.startsWith("-")) {
                System.err.println("Warning: Unknown flag " + arg);
            } else {
                fileName = arg; // assuming the last arg is the file
            }
        }

        if (fileName == null) {
            System.err.println("Error: No input file specified.");
            System.exit(1);
        }

        if (!fileName.endsWith(".tony")) { 
            System.err.println("Error: Expected .tony file.");
            System.exit(1);
        }

        try {
            Reader reader = new FileReader(fileName);
            Lexer l = new Lexer(reader);

            if (printTokens) {
                TokenPrinter.printTokens(l);
                return;
            }

            System.out.println("Compiling file: " + fileName);
            Parser p = new Parser(l);
            Symbol result = p.parse();
            Program program = (Program) result.value;

            if (printAST) ASTPrinter.print(program);

            System.out.println("Semantic Analysis");
            SymbolTable symbolTable = new SymbolTable();
            program.sem(symbolTable);

            if (printSymbols) {
                System.out.println("SYMBOL TABLE");
                SymbolTablePrinter.print(symbolTable);
            }

            System.out.println("Compilation completed");
            
        } catch (FileNotFoundException e) {
            System.err.println("Error: File not found: " + fileName);
            System.exit(1);
        } catch (SemanticException e) {
            System.err.println("Semantic Error: " + e.getMessage());
            System.exit(1);
        } catch (Exception e) {
            System.err.println("Error during execution: " + e.getMessage());
            System.exit(1);
        }
    }
}
