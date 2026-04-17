package gr.hua.dit.compiler.ast;

/**
 * Represents an inequality expression node in the AST
 */
public class NeqNode extends Expr {
    private Expr e1,  e2;

    /**
     * Constructor
     * @param e1 The left-hand side expression
     * @param e2 The right-hand side expression
     */
    public NeqNode(Expr e1, Expr e2) {
        this.e1 = e1;
        this.e2 = e2;
    }

    /**
     * Prints the inequality operator "<>" and recursively prints its operands
     * @param indent string used to format the AST visually
     */
    @Override
    public void print(String indent) {
        System.out.println(indent + "<>");
        if (e1 != null) e1.print(indent + "  ");
        if (e2 != null) e2.print(indent + "  ");
    }
}
