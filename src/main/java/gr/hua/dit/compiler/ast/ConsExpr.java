package gr.hua.dit.compiler.ast;

/**
 * Represents a list construction expression
 */
public class ConsExpr extends Expr {
    private Expr e1, e2;

    /**
     * Constructor
     * @param e1 The element to be prepended
     * @param e2 The list to add the element
     */
    public ConsExpr(Expr e1, Expr e2) {
        this.e1 = e1;
        this.e2 = e2;
    }

    /**
     * Prints the cons operator "#", the element and the list
     * @param indent string used to format the AST visually
     */
    @Override
    public void print(String indent) {
        System.out.println(indent + "(#)");
        e1.print(indent + "  ");
        e2.print(indent + "  ");
    }
}
