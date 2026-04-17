package gr.hua.dit.compiler.ast;

/**
 * Represents a string literal expression node in the AST
 */
public class StringConstExpr extends Expr {
    private String value;

    /**
     * Constructor
     * @param value The literal string value of the constant
     */
    public StringConstExpr(String value) { this.value = value; }

    /**
     * Prints the literal string value of this node
     * @param indent string used to format the AST visually
     */
    @Override
    public void print(String indent) {
        System.out.println(indent + value);
    }
}