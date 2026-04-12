package gr.hua.dit.compiler.ast;

import java.util.List;

public class ForStmt extends Stmt {
    private List<Stmt> init;
    private Expr cond;
    private List<Stmt> step;
    private List<Stmt> body;

    public ForStmt(List<Stmt> init, Expr cond, List<Stmt> step, List<Stmt> body) {
        this.init = init;
        this.cond = cond;
        this.step = step;
        this.body = body;
    }
}