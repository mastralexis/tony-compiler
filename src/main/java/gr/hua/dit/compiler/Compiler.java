package gr.hua.dit.compiler;

import gr.hua.dit.compiler.ast.Program;
import gr.hua.dit.compiler.symbols.SymbolTable;
import gr.hua.dit.compiler.utils.ASTPrinter;
import gr.hua.dit.compiler.utils.ArgumentParser;
import gr.hua.dit.compiler.utils.SymbolTablePrinter;
import gr.hua.dit.compiler.utils.TokenPrinter;
import gr.hua.dit.compiler.visitors.ScopeChecker;
import gr.hua.dit.compiler.visitors.TypeChecker;
import java_cup.runtime.Symbol;

import java.io.FileReader;
import java.io.Reader;

/**
 * This class hosts the compilation process
 *      It reads the tony file and generates tokens,
 *      from the tokens it builds the AST
 *      Does Semantic Analysis on the AST ( Scope Building, Type Checking )
 */
public class Compiler {
    private ArgumentParser args;
    private SymbolTable globalSymbolTable;

    public Compiler(ArgumentParser args) {
        this.args = args;
        this.globalSymbolTable = new SymbolTable();
    }

    public void compile() throws Exception {
        Program program = parseFile();
        if (program == null) return; // if -printTokens is selected stop here
        analyzeSemantics(program);
    }

    /**
     * Performs lexical and syntax analysis on the input file
     * Generates tokens and builds the AST
     * @return The root of the AST, or null if -printTokens flag was given
     * @throws Exception If a parser errors cccurs
     */
    private Program parseFile() throws Exception {
        Reader reader = new FileReader(args.getFileName());
        Lexer lexer = new Lexer(reader);

        if (args.isPrintTokens()) {
            TokenPrinter.printTokens(lexer);
            return null;
        }

        System.out.println("Compiling file: " + args.getFileName());
        Parser parser = new Parser(lexer);
        Symbol result = parser.parse();
        Program program = (Program) result.value;

        if (args.isPrintAST()) ASTPrinter.print(program);
        return program;
    }

    /**
     * Does semantic analysis on the AST
     * @param program The program node of the ast
     * @throws Exception If a semantic error occurs
     */
    private void analyzeSemantics(Program program) throws Exception {
        globalSymbolTable.setPrintSymbols(args.isPrintSymbols());

        System.out.println("Semantic Analysis: Scope Checking");
        program.accept(new ScopeChecker(globalSymbolTable));

        System.out.println("Semantic Analysis: Type Checking");
        program.accept(new TypeChecker(globalSymbolTable));

        if (args.isPrintSymbols()) {
            System.out.println("--- GLOBAL SYMBOL TABLE ---");
            SymbolTablePrinter.print(globalSymbolTable);
        }
    }
}
