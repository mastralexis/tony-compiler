package gr.hua.dit.compiler.ast;

/**
 * Represents an equality expression node in the AST
 */
public class EqNode extends Expr {
    private Expr e1, e2;

    /**
     * Constructor
     * @param e1 The left-hand side expression
     * @param e2 The right-hand side expression
     */
    public EqNode(Expr e1, Expr e2) {
        this.e1 = e1;
        this.e2 = e2;
    }

    /**
     * Prints the "=" and then its operands
     * @param indent string used to format the AST visually
     */
    @Override
    public void print(String indent) {
        System.out.println(indent + "(=)");
        e1.print(indent + "  ");
        e2.print(indent + "  ");
    }
}
