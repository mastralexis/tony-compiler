package gr.hua.dit.compiler.ast;

import gr.hua.dit.compiler.visitors.Visitor;

/**
 * Represents a 'nil?' (is empty) expression node in the AST
 */
public class NilqNode extends Expr {
    private Expr e;

    /**
     * Constructor
     * @param e The expression evaluating to a list to be checked
     */
    public NilqNode(Expr e) { this.e = e; }

    public Expr getE() { return e; }

    @Override
    public <T> T accept(Visitor<T> v) throws Exception {
        return v.visit(this);
    }
}
