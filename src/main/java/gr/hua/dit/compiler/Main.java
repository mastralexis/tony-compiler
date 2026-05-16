package gr.hua.dit.compiler;

import gr.hua.dit.compiler.ast.Program;
import gr.hua.dit.compiler.errors.SemanticException;
import gr.hua.dit.compiler.symbols.SymbolTable;
import gr.hua.dit.compiler.utils.ASTPrinter;
import gr.hua.dit.compiler.utils.ArgumentParser;
import gr.hua.dit.compiler.utils.SymbolTablePrinter;
import gr.hua.dit.compiler.utils.TokenPrinter;
import gr.hua.dit.compiler.visitors.ScopeChecker;
import gr.hua.dit.compiler.visitors.TypeChecker;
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
        ArgumentParser argParser = new ArgumentParser(args);

        try {

            Compiler compiler = new Compiler(argParser);
            compiler.compile();
            System.out.println("Compilation completed");
            
        } catch (FileNotFoundException e) {
            System.err.println("Error: File not found: " + argParser.getFileName());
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
