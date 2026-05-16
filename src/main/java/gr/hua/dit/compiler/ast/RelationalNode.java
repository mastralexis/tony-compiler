package gr.hua.dit.compiler.ast;

/**
 * For relational comparison operations
 * Enforces that both operands share the same basic type and sets
 * the resulting experssion type to bool
 */
public abstract class RelationalNode extends Expr {
    protected final Expr e1, e2;

    public RelationalNode(Expr e1, Expr e2) {
        this.e1 = e1;
        this.e2 = e2;
    }

    public Expr getE1() { return e1; }
    public Expr getE2() { return e2; }
}
