package gr.hua.dit.compiler.ast;

public class NewExpr extends Expr {
    private Type t;
    private Expr e;
    public NewExpr(Type t, Expr e) {
        this.t = t;
        this.e = e;
    }

    @Override
    public void print(String indent) {
        System.out.println(indent + "new");
        if (t != null) t.print(indent + "  ");
        if (e != null) e.print(indent + "  ");
    }
}