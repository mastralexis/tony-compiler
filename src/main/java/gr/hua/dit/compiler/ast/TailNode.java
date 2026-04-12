package gr.hua.dit.compiler.ast;

public class TailNode extends Expr {
    private Expr e;
    public TailNode(Expr e) { this.e = e; }
}
