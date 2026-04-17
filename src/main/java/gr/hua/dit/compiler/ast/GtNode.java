package gr.hua.dit.compiler.ast;

/**
 * Represents the "greater than" expression node in the AST
 */
public class GtNode extends Expr {
    private Expr e1, e2;

    /**
     * Constructor
     * @param e1 the left-hand side expression
     * @param e2 the right-hand side expression
     */
    public GtNode(Expr e1, Expr e2) {
        this.e1 = e1;
        this.e2 = e2;
    }

    /**
     * Prints the ">" and its operands
     * @param indent string used to format the AST visually
     */
    @Override
    public void print(String indent) {
        System.out.println(indent + "(>)");
        if (e1 != null) e1.print(indent + "  ");
        if (e2 != null) e2.print(indent + "  ");
    }
}
