package gr.hua.dit.compiler.ast;

import gr.hua.dit.compiler.visitors.Visitor;

/**
 * Represents a "greater equal" expression node in the AST
 */
public class GeNode extends RelationalNode {
    /**
     * Constructor
     * @param e1 the left-hand side expression
     * @param e2 the right-hand side expression
     */
    public GeNode(Expr e1, Expr e2) {
        super(e1, e2);
    }

    @Override
    public <T> T accept(Visitor<T> v) throws Exception {
        return v.visit(this); 
    }
}
