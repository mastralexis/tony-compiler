package gr.hua.dit.compiler.ast;

import java.util.List;

public class CallExpr extends Expr {
    private String id;
    private List<Expr> args;

    public CallExpr(String id, List<Expr> args) {
        this.id = id;
        this.args = args;
    }

    @Override
    public void print(String indent) {
        System.out.println(indent + "call: " + id );
        if (args != null) {
            for (Expr arg : args) {
                if (args != null) arg.print(indent + "  ");
            }
        }
    }
}