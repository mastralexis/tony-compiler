package gr.hua.dit.compiler.ast;

public class PrintStmt extends Stmt {
    private Expr e;
    public PrintStmt(Expr e) {
        this.e = e;
    }

    @Override
    public void print(String indent) {
        System.out.println(indent + "print");
        if (e != null) e.print(indent + "  ");
    }
}
