package gr.hua.dit.compiler.ast;

public class IntConstExpr extends Expr {
    private Integer value;

    public IntConstExpr(Integer value) {
        this.value = value;
    }

}
