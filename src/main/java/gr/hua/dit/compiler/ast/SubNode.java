package gr.hua.dit.compiler.ast;

public class SubNode extends Expr {
    private Expr e1;
    private Expr e2;
    public SubNode(Expr e1, Expr e2) {
        this.e1 = e1;
        this.e2 = e2;
    }
}