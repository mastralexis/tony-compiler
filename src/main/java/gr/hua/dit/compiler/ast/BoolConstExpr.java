package gr.hua.dit.compiler.ast;

/**
 * Represents a boolean literal
 */
public class BoolConstExpr extends Expr {
    private boolean value;
    public BoolConstExpr(boolean value) {
        this.value = value;
    }

    @Override
    public void print(String indent) {
        System.out.println(indent + value);
    }
}
