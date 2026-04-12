package gr.hua.dit.compiler.ast;

import java.util.List;

public class CallExpr extends Expr {
    private String id;
    private List<Expr> args;
    public CallExpr(String id, List<Expr> args) {
        this.id = id;
        this.args = args;
    }
}