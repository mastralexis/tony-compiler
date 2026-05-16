package gr.hua.dit.compiler.ast;

import gr.hua.dit.compiler.visitors.Visitor;

/**
 * Represents a memory allocation (new) expression
 */
public class NewExpr extends Expr {
    private TypeNode t;
    private Expr e;

    /**
     * Constructor
     * @param t The data type of the elements being allocated
     * @param e The expression evaluating the size of the allocation
     */
    public NewExpr(TypeNode t, Expr e) {
        this.t = t;
        this.e = e;
    }

    public TypeNode getT() { return t; }
    public Expr getE() { return e; }

    @Override
    public <T> T accept(Visitor<T> v) throws Exception {
        return v.visit(this);
    }
}
