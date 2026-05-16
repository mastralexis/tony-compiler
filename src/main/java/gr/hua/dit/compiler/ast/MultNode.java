package gr.hua.dit.compiler.ast;

import gr.hua.dit.compiler.visitors.Visitor;

/**
 * Represents a multiplication node in the AST
 */
public class MultNode extends NumericOpNode {
    /**
     * Constructor
     * @param e1 The right-hand expression
     * @param e2 The left-hand expression
     */
    public MultNode(Expr e1, Expr e2) {
        super(e1, e2);
    }

    @Override
    public <T> T accept(Visitor<T> v) throws Exception {
        return v.visit(this);
    }
}

