package gr.hua.dit.compiler.ast;

public class AssignStmt extends Stmt {

    private Expr var;
    private Expr e;

    public AssignStmt(Expr var, Expr e) {
        this.var = var;
        this.e = e;
    }

    @Override
    public void print(String indent) {
        System.out.println(indent + ":=");
        if (var != null) var.print(indent + "  ");
        if (e != null) e.print(indent + "  ");
    }
}
