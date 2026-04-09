package gr.hua.dit.compiler.ast;

public class PrintStmt extends Stmt {
    private Expr e;
    public PrintStmt(Expr e) {
        this.e = e;
    }
}
