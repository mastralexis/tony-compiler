package gr.hua.dit.compiler.ast;

import gr.hua.dit.compiler.visitors.Visitor;

/**
 * Represents the list head expression
 */
public class HeadExpr extends Expr {
    private Expr e;

    /**
     * Constructor
     * @param e the expression evaluating to a list
     */
    public HeadExpr(Expr e) { this.e = e; }

    public Expr getE() { return e; }

    @Override
    public <T> T accept(Visitor<T> v) throws Exception {
        return v.visit(this);
    }
}
