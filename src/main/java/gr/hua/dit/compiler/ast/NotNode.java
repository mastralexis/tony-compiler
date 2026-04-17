package gr.hua.dit.compiler.ast;

/**
 * Represents a logical NOT expression node in the AST
 */
public class NotNode extends Expr {
    private Expr e;

    /**
     * Constructor
     * @param e The boolean expression to be negated
     */
    public NotNode(Expr e) { this.e = e; }

    @Override
    public void print(String indent) {
        System.out.println(indent + "not");
        if (e != null) e.print(indent + "  ");
    }
}