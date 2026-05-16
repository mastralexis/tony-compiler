package gr.hua.dit.compiler.ast;

import gr.hua.dit.compiler.visitors.Visitor;

/**
 * Represents a list construction expression
 */
public class ConsExpr extends Expr {
    private Expr e1, e2;

    /**
     * Constructor
     * @param e1 The element to be prepended
     * @param e2 The list to add the element
     */
    public ConsExpr(Expr e1, Expr e2) {
        this.e1 = e1;
        this.e2 = e2;
    }

    public Expr getE1() { return e1; }
    public Expr getE2() { return e2; }

    @Override
    public <T> T accept(Visitor<T> v) throws Exception {
        return v.visit(this);
    }
}
