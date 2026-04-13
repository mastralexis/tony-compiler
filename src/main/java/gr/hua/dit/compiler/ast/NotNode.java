package gr.hua.dit.compiler.ast;

public class NotNode extends Expr {
    private Expr e;
    public NotNode(Expr e) { this.e = e; }

    @Override
    public void print(String indent) {
        System.out.println(indent + "not");
        if (e != null) e.print(indent + "  ");
    }
}