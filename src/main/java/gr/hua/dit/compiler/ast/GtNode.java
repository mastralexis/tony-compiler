package gr.hua.dit.compiler.ast;

public class GtNode extends Expr {
    private Expr e1, e2;
    public GtNode(Expr e1, Expr e2) {
        this.e1 = e1;
        this.e2 = e2;
    }
}
