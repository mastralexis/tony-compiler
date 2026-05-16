package gr.hua.dit.compiler.ast;

import gr.hua.dit.compiler.visitors.Visitor;

/**
 * Represents a unary plus expression node in the AST
 */
public class UnaryPlusNode extends Expr {
    private Expr e;

    /**
     * Constructor
     * @param e The expression being operated on
     */
    public UnaryPlusNode(Expr e) {
        this.e = e;
    }

    public Expr getE() { return e; }

    @Override
    public <T> T accept(Visitor<T> v) throws Exception {
        return v.visit(this);
    }
}
