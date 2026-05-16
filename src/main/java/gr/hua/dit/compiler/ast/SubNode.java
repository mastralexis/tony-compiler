package gr.hua.dit.compiler.ast;

import gr.hua.dit.compiler.visitors.Visitor;

/**
 * Representing a subtraction expression node in the AST
 */
public class SubNode extends NumericOpNode {
    /**
     * Constructor
     * @param e1 The left-hand side of the expression
     * @param e2 The right-hand side of the expression
     */
    public SubNode(Expr e1, Expr e2) {
        super(e1, e2);
    }

    @Override
    public <T> T accept(Visitor<T> v) throws Exception {
        return v.visit(this);
    }
}
