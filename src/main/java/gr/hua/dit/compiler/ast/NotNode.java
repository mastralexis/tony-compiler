package gr.hua.dit.compiler.ast;

public class NotNode extends Expr {
    private Expr e;
    public NotNode(Expr e) { this.e = e; }
}