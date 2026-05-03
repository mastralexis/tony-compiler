package gr.hua.dit.compiler.ast;

/**
 * Represents a memory allocation (new) expression
 */
public class NewExpr extends Expr {
    private TypeNode t;
    private Expr e;

    /**
     * Constructor
     * @param t The data type of the elements being allocated
     * @param e The expression evaluating the size of the allocation
     */
    public NewExpr(TypeNode t, Expr e) {
        this.t = t;
        this.e = e;
    }

    /**
     * Prints the "new" keyword and the type and size expressions
     * @param indent string used to format the AST visually
     */
    @Override
    public void print(String indent) {
        System.out.println(indent + "new");
        if (t != null) {
            t.print(indent + "  ");
            System.out.println();
        }
        if (e != null) e.print(indent + "  ");
    }
}