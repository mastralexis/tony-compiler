package gr.hua.dit.compiler;

import gr.hua.dit.compiler.ast.Program;
import gr.hua.dit.compiler.symbols.SymbolTable;
import gr.hua.dit.compiler.utils.ASTPrinter;
import gr.hua.dit.compiler.utils.ArgumentParser;
import gr.hua.dit.compiler.utils.SymbolTablePrinter;
import gr.hua.dit.compiler.utils.TokenPrinter;
import gr.hua.dit.compiler.visitors.ReturnChecker;
import gr.hua.dit.compiler.visitors.ScopeChecker;
import gr.hua.dit.compiler.visitors.TypeChecker;
import java_cup.runtime.Symbol;

import java.io.FileReader;
import java.io.Reader;

public class Compiler {
    private ArgumentParser args;
    private SymbolTable globalSymbolTable;

    public Compiler(ArgumentParser args) {
        this.args = args;
        this.globalSymbolTable = new SymbolTable();
    }

    public void compile() throws Exception {
        Program program = parseFile();
        if (program == null) return;
        analyzeSemantics(program);
    }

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

    private void analyzeSemantics(Program program) throws Exception {
        System.out.println("Semantic Analysis: Scope Checking");
        globalSymbolTable.setPrintSymbols(args.isPrintSymbols());
        program.accept(new ScopeChecker());

        System.out.println("Semantic Analysis: Type Checking");
        SymbolTable typeCheckTable = new SymbolTable();
        program.accept(new TypeChecker(typeCheckTable));

        System.out.println("Semantic Analysis Phase 3: Control Flow Analysis");
        program.accept(new ReturnChecker());

        if (args.isPrintSymbols()) {
            System.out.println("--- GLOBAL SYMBOL TABLE ---");
            SymbolTablePrinter.print(globalSymbolTable);
        }
    }
}
