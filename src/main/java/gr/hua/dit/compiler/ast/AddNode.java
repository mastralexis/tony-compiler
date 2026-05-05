package gr.hua.dit.compiler.ast;

public class AddNode extends NumericOpNode {
    public AddNode(Expr e1, Expr e2) {
        super(e1, e2);
    }

    @Override
    public void print(String indent) {
        System.out.println(indent + "(+)");
        if (e1 != null) e1.print(indent + "  ");
        if (e2 != null) e2.print(indent + "  ");
    }
}
