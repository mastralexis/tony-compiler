package gr.hua.dit.compiler.ast;

public class BoolConstExpr extends Expr {
    private boolean value;
    public BoolConstExpr(boolean value) {
        this.value = value;
    }
}
