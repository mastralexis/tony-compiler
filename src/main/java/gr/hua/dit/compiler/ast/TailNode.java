package gr.hua.dit.compiler.ast;

/**
 * Represents a list 'tail' expression node in the AST
 * Evaluates to a new list containing all elements of the given list except the first one
 */
public class TailNode extends Expr {
    private Expr e;

    /**
     * Constructor
     * @param e The expression evaluating the list
     */
    public TailNode(Expr e) { this.e = e; }

    @Override
    public void print(String indent) {
        System.out.println(indent + "tail");
        if (e != null) e.print(indent + "  ");
    }
}
