package gr.hua.dit.compiler.ast;

/**
 * Represents a "nil" expression
 */
public class NilExpr extends Expr {
    @Override
    public void print(String indent) {
        System.out.println(indent + "nil");
    }
}
