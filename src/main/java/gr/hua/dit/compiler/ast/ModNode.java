package gr.hua.dit.compiler.ast;

import gr.hua.dit.compiler.visitors.Visitor;

/**
 * Represents a remainder expression node in the AST
 */
public class ModNode extends NumericOpNode {
    /**
     * Constructor
     * @param e1 the dividend
     * @param e2 the divisor
     */
    public ModNode(Expr e1, Expr e2) {
        super(e1, e2);
    }

    @Override
    public <T> T accept(Visitor<T> v) throws Exception {
        return v.visit(this);
    }
}
