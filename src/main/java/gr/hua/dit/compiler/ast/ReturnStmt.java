package gr.hua.dit.compiler.ast;

import gr.hua.dit.compiler.visitors.Visitor;

/**
 * Represents a return statement node in the AST
 */
public class ReturnStmt extends Stmt {
    private Expr e;

    /**
     * Constructor
     * @param e The expression representing the value to be returned
     *          ( it may be null if used in a void function )
     */
    public ReturnStmt(Expr e) {
        this.e = e;
    }

    public Expr getE() { return e; }

    @Override
    public <T> T accept(Visitor<T> v) throws Exception {
        return v.visit(this);
    }
}
