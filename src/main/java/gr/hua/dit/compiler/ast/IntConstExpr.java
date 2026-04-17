package gr.hua.dit.compiler.ast;

/**
 * Represents an integer literal in the AST
 */
public class IntConstExpr extends Expr {
    private Integer value;

    /**
     * Constructor
     * @param value The integer value of the constant
     */
    public IntConstExpr(Integer value) {
        this.value = value;
    }

    /**
     * Prints the integer value of this node
     * @param indent string used to format the AST visually
     */
    @Override
    public void print(String indent) {
        System.out.println(indent + value);
    }
}
