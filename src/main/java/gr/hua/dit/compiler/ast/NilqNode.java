package gr.hua.dit.compiler.ast;

/**
 * Represents a 'nil?' (is empty) expression node in the AST
 */
public class NilqNode extends Expr {
    private Expr e;

    /**
     * Constructor
     * @param e The expression evaluating to a list to be checked
     */
    public NilqNode(Expr e) { this.e = e; }

    /**
     * Prints yje "nil?" identifier and the list expression
     * @param indent string used to format the AST visually
     */
    @Override
    public void print(String indent) {
        System.out.println(indent + "nil?");
        if (e != null) e.print(indent + "  ");

    }
}
