package gr.hua.dit.compiler.ast;

public class NilqNode extends Expr {
    private Expr e;
    public NilqNode(Expr e) { this.e = e; }
}
