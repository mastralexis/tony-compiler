package gr.hua.dit.compiler.ast;

public class ReturnStmt extends Stmt {
    private Expr e;
    public ReturnStmt(Expr e) {
        this.e = e;
    }

    @Override
    public void print(String indent) {
        System.out.println(indent + "return");
        if (e != null) e.print(indent + "  ");
    }
}