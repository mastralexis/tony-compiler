package gr.hua.dit.compiler;

import gr.hua.dit.compiler.ast.Program;
import gr.hua.dit.compiler.errors.SemanticException;
import gr.hua.dit.compiler.symbols.SymbolTable;
import gr.hua.dit.compiler.utils.ASTPrinter;
import gr.hua.dit.compiler.utils.ArgumentParser;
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
        ArgumentParser argParser = new ArgumentParser(args);

        printSymbols = argParser.isPrintSymbols();
        String fileName = argParser.getFileName();

        try {
            Reader reader = new FileReader(fileName);
            Lexer l = new Lexer(reader);

            if (argParser.isPrintTokens()) {
                TokenPrinter.printTokens(l);
                return;
            }

            System.out.println("Compiling file: " + fileName);
            Parser p = new Parser(l);
            Symbol result = p.parse();
            Program program = (Program) result.value;

            if (argParser.isPrintAST()) ASTPrinter.print(program);

            System.out.println("Semantic Analysis");
            SymbolTable symbolTable = new SymbolTable();
            symbolTable.setPrintSymbols(printSymbols);
            program.sem(symbolTable);

            if (printSymbols) {
                System.out.println("GLOBAL SYMBOL TABLE");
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
