package gr.hua.dit.compiler.ast;

public class HeadExpr extends Expr {
    private Expr e;
    public HeadExpr(Expr e) { this.e = e; }
}
