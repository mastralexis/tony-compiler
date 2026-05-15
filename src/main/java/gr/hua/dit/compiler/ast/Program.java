package gr.hua.dit.compiler.ast;

import gr.hua.dit.compiler.errors.SemanticException;
import gr.hua.dit.compiler.symbols.SymbolTable;
import gr.hua.dit.compiler.visitors.Visitor;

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

    /**
     * Does semantic analysis on the root of the program
     * It verifies that the main function exists and does not return anything
     * and doesnt accept any parameters.
     * Also invokes the semnantic analysis for the main function
     * @param tbl The global symbol table
     * @throws SemanticException If the main function is missing, has a return type or has parameters
     */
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

    @Override
    public <T> T accept(Visitor<T> v) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'accept'");
    }
}
