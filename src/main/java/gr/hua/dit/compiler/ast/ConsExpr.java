package gr.hua.dit.compiler.ast;

public class ConsExpr extends Expr {
    private Expr e1, e2;
    public ConsExpr(Expr e1, Expr e2) {
        this.e1 = e1;
        this.e2 = e2;
    }

    @Override
    public void print(String indent) {
        System.out.println(indent + "(#)");
        e1.print(indent + "  ");
        e2.print(indent + "  ");
    }
}
