package gr.hua.dit.compiler.ast;

public class IfStmt extends Stmt {

    private Expr c;
    private Stmt thenStmt;
    private Stmt elseStmt;

    public IfStmt(Expr c, Stmt thenStmt, Stmt elseStmt) {
        this.c = c;
        this.thenStmt = thenStmt;
        this.elseStmt = elseStmt;
    }

}