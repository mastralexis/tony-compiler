package gr.hua.dit.compiler.ast;

/**
 * Represents the list head expression
 */
public class HeadExpr extends Expr {
    private Expr e;

    /**
     * Constructor
     * @param e the expression evaluating to a list
     */
    public HeadExpr(Expr e) { this.e = e; }

    /**
     * Prints the "head: identifier and the list expression
     * @param indent string used to format the AST visually
     */
    @Override
    public void print(String indent) {
        System.out.println(indent + "head");
        if (e != null) e.print(indent + "  ");
    }
}
