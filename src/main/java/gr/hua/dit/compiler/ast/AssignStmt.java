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

    public Expr getVar() { return var; }
    public Expr getE() { return e; }

    @Override
    public <T> T accept(Visitor<T> v) throws Exception {
        return v.visit(this);
    }
}
