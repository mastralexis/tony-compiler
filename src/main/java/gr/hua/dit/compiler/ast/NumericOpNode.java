package gr.hua.dit.compiler.ast;

/**
 * For arithmetic operations
 * Enforces that both operands are integers and sets
 * the resulting expression type to Int
 */
public abstract class NumericOpNode extends Expr {
    protected final Expr e1, e2;

    public NumericOpNode(Expr e1, Expr e2) {
        this.e1 = e1;
        this.e2 = e2;
    }

    public Expr getE2() { return e2; }
    public Expr getE1() { return e1; }
}
