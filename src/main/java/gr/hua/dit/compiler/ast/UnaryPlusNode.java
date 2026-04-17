package gr.hua.dit.compiler.ast;

/**
 * Represents a unary plus expression node in the AST
 */
public class UnaryPlusNode extends Expr {
    private Expr e;

    /**
     * Constructor
     * @param e The expression being operated on
     */
    public UnaryPlusNode(Expr e) {
        this.e = e;
    }

    /**
     * Prints the "+" and the operand
     * @param indent string used to format the AST visually
     */
    @Override
    public void print(String indent) {
        System.out.println(indent + "(+)");
        if (e != null) e.print(indent + "  ");
    }
}
