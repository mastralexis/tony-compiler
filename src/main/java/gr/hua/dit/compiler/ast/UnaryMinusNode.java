package gr.hua.dit.compiler.ast;

public class UnaryMinusNode extends Expr {
    private Expr e;

    public UnaryMinusNode(Expr e) {
        this.e = e;
    }

    @Override
    public void print(String indent) {
        System.out.println(indent + "(-)");
        if (e != null) e.print(indent + "  ");
    }
}
