package gr.hua.dit.compiler.ast;

import gr.hua.dit.compiler.errors.SemanticException;
import gr.hua.dit.compiler.symbols.SymbolTable;

/**
 * The root node of the AST
 * a program consists of a main function
 */
public class Program extends ASTNode {
    private FuncDef mainFunction;

    public Program(FuncDef mainFunction) {
        this.mainFunction = mainFunction;
    }

    /**
     * Prints program and the main function
     * @param indent string used to format the AST visually
     */
    @Override
    public void print(String indent) {
        System.out.println(indent + "Program");
        if (mainFunction != null) {
            mainFunction.print(indent + "  ");
        }
    }

    @Override
    public void sem(SymbolTable tbl) throws SemanticException {
        if (mainFunction == null) 
            throw new SemanticException("Program must have a main function");

        Header h = mainFunction.getHeader();
        if (h != null) {
            if (h.getReturnType() != null) {
                throw new SemanticException("The main program must not return a result");
            }
            if (h.getFormals() != null && !h.getFormals().isEmpty()) {
                throw new SemanticException("The main program must not accept parameters");
            }
        }

        mainFunction.sem(tbl);
        tbl.checkUnresolvedFuntions();
    }
}
