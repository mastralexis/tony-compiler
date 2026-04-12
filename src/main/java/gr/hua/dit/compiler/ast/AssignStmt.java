package gr.hua.dit.compiler.ast;

public class AssignStmt extends Stmt {

    private Expr var;
    private Expr e;

    public AssignStmt(Expr var, Expr e) {
        this.var = var;
        this.e = e;
    }

}
