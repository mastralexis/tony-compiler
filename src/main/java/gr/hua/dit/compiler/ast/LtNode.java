package gr.hua.dit.compiler.ast;

public class LtNode extends Expr {
    private Expr e1, e2;
    public LtNode(Expr e1, Expr e2) {
        this.e1 = e1;
        this.e2 = e2;
    }
}
