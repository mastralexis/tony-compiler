package gr.hua.dit.compiler.ast;

import gr.hua.dit.compiler.errors.SemanticException;
import gr.hua.dit.compiler.symbols.SymbolTable;
import gr.hua.dit.compiler.types.Type;
import gr.hua.dit.compiler.visitors.Visitor;

/**
 * Represents an assignment statement node in the AST
 * Used for assigning the result of an expression to a specific variable or array index
 */
public class AssignStmt extends Stmt {

    private Expr var;
    private Expr e;

    /**
     * Constructor
     * @param var The left-hand side expression
     * @param e The right-hand side expression
     */
    public AssignStmt(Expr var, Expr e) {
        this.var = var;
        this.e = e;
    }

    /**
     * Prints the assignment operator
     * and its left and right-hand side expressions
     * @param indent string used to format the AST visually
     */
    @Override
    public void print(String indent) {
        System.out.println(indent + ":=");
        if (var != null) var.print(indent + "  ");
        if (e != null) e.print(indent + "  ");
    }

    /**
     * Semantic analysis on an assignment statement
     * It verifies that the left-hand side is a valid, mutable L-Value
     * and that both the left-hand and right-hand expressions evaluate to the exact same type
     * @param tbl The symbol table of the current scope
     * @throws SemanticException If the target is not an L-Value, is a string constant, or if there is a type mismatch
     */
    @Override
    public void sem(SymbolTable tbl) throws SemanticException {
        if (var != null) var.sem(tbl);
        if (e != null) e.sem(tbl);
        
        if (!var.isLValue()) throw new SemanticException("The expression before ':=' must be a valid L-Value", this);
        if (var.isStringConstant()) throw new SemanticException("Cannot assign a value to an element of a constant string", this);

        Type varType = var.getType();
        Type eType = e.getType();

        if (varType == null || eType == null || !varType.equals(eType)) {
             throw new SemanticException("Variable and the expression must be of the same type", this);
        }
    }

    @Override
    public <T> T accept(Visitor<T> v) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'accept'");
    }
}
