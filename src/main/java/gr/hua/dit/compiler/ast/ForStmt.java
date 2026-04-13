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

    @Override
    public void print(String indent) {
        if (init != null &&  !init.isEmpty()) {
            System.out.println(indent + "init");
            for (Stmt stmt : init) stmt.print(indent + "  ");
        }
        if (cond != null) cond.print(indent + "  ");

        if (step != null && !step.isEmpty()) {
            for (Stmt stmt : step) stmt.print(indent + "  ");
        }

        if (body != null && !body.isEmpty()) {
            for (Stmt stmt : body) stmt.print(indent + "  ");
        }
    }
}