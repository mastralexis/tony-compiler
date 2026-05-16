package gr.hua.dit.compiler.ast;

import gr.hua.dit.compiler.visitors.Visitor;

/**
 * Represents a list 'tail' expression node in the AST
 * Evaluates to a new list containing all elements of the given list except the first one
 */
public class TailNode extends Expr {
    private Expr e;

    /**
     * Constructor
     * @param e The expression evaluating the list
     */
    public TailNode(Expr e) { this.e = e; }

    public Expr getE() { return e; }

    @Override
    public <T> T accept(Visitor<T> v) throws Exception {
        return v.visit(this);
    }

}
