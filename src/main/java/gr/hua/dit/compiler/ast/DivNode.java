package gr.hua.dit.compiler.ast;

import gr.hua.dit.compiler.visitors.Visitor;

/**
 * Represents a division expression node in the AST
 */
public class DivNode extends NumericOpNode {
    /**
     * Constructor
     * @param e1 Left-hand expression
     * @param e2 Right-hand expression
     */
    public DivNode(Expr e1, Expr e2) {
        super(e1, e2);
    }

    @Override
    public <T> T accept(Visitor<T> v) throws Exception {
        return v.visit(this);
    }
}
