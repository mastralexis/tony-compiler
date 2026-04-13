package gr.hua.dit.compiler.ast;

public class TailNode extends Expr {
    private Expr e;
    public TailNode(Expr e) { this.e = e; }

    @Override
    public void print(String indent) {
        System.out.println(indent + "tail");
        if (e != null) e.print(indent + "  ");
    }
}
