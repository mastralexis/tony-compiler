package gr.hua.dit.compiler.ast;

public class AssignStmt extends Stmt {

    private String var;
    private Expr e;

    public AssignStmt(String var, Expr e) {
        this.var = var;
        this.e = e;
    }

}
