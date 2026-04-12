package gr.hua.dit.compiler.ast;

import java.util.List;

public class IfStmt extends Stmt {

    private Expr c;
    private List<Stmt> thenStmt;
    private Object elseStmt;

    public IfStmt(Expr c, List<Stmt> thenStmt, Object elseStmt) {
        this.c = c;
        this.thenStmt = thenStmt;
        this.elseStmt = elseStmt;
    }

}