package gr.hua.dit.compiler.ast;

/**
 * For logical operations
 * Enforces that both operands evaluate to a bool type and sets the
 * resulting expression type to bool
 */
public abstract class LogicalNode extends Expr {
    protected Expr e1, e2;

    public LogicalNode(Expr e1, Expr e2) {
        this.e1 = e1;
        this.e2 = e2;
    }

    public Expr getE1() { return e1; }
    public Expr getE2() { return e2; }
}
