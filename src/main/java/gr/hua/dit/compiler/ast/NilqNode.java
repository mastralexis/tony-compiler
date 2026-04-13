package gr.hua.dit.compiler.ast;

public class NilqNode extends Expr {
    private Expr e;
    public NilqNode(Expr e) { this.e = e; }

    @Override
    public void print(String indent) {
        System.out.println(indent + "nil?");
        if (e != null) e.print(indent + "  ");

    }
}
