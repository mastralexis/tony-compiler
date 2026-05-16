package gr.hua.dit.compiler.ast;

import gr.hua.dit.compiler.visitors.Visitor;

/**
 * Represents a "less than" expression node in the AST
 */
public class LtNode extends RelationalNode {
    /**
     * Constructor
     * @param e1 The left-hand expression
     * @param e2 The right-hand expression
     */
    public LtNode(Expr e1, Expr e2) {
        super(e1, e2);
    }

    @Override
    public <T> T accept(Visitor<T> v) throws Exception {
        return v.visit(this);
    }
}
