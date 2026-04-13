package gr.hua.dit.compiler.ast;

public class SubNode extends Expr {
    private Expr e1;
    private Expr e2;
    public SubNode(Expr e1, Expr e2) {
        this.e1 = e1;
        this.e2 = e2;
    }

    @Override
    public void print(String indent) {
        System.out.println(indent + "(-)");
        if (e1 != null) e1.print(indent + "  ");
        if (e2 != null) e2.print(indent + "  ");
    }
}