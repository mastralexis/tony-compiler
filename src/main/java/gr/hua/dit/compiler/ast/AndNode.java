package gr.hua.dit.compiler.ast;

import gr.hua.dit.compiler.visitors.Visitor;

/**
 * Represents a logical AND expression node in a AST
 */
public class AndNode extends LogicalNode {
    /**
     * Constructor
     * @param e1 The left-hand boolean expression
     * @param e2 The right-hand boolean expression
     */
    public AndNode(Expr e1, Expr e2) {
        super(e1, e2);
    }

    @Override
    public <T> T accept(Visitor<T> v) throws Exception {
        return v.visit(this);
    }

}
