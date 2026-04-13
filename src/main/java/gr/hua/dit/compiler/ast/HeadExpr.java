package gr.hua.dit.compiler.ast;

public class HeadExpr extends Expr {
    private Expr e;
    public HeadExpr(Expr e) { this.e = e; }

    @Override
    public void print(String indent) {
        System.out.println(indent + "head");
        if (e != null) e.print(indent + "  ");
    }
}
