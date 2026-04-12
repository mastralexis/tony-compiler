package gr.hua.dit.compiler.ast;

public class UnaryMinusNode extends Expr {
    private Expr e;

    public UnaryMinusNode(Expr e) {
        this.e = e;
    }
}
