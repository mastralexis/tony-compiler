package gr.hua.dit.compiler.ast;

/**
 * Represents a unary minus expression
 */
public class UnaryMinusNode extends Expr {
    private Expr e;

    /**
     * Constructor
     * @param e The expression
     */
    public UnaryMinusNode(Expr e) {
        this.e = e;
    }

    /**
     * Prints "-" and and the operand
     * @param indent string used to format the AST visually
     */
    @Override
    public void print(String indent) {
        System.out.println(indent + "(-)");
        if (e != null) e.print(indent + "  ");
    }
}
