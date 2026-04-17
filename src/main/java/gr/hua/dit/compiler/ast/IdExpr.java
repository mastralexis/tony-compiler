package gr.hua.dit.compiler.ast;

/**
 * Represents an identifier expression node in the AST
 */
public class IdExpr extends Expr {
    private String name;

    /**
     * Constructor
     * @param name The String representation of the identifier
     */
    public IdExpr(String name) { this.name = name; }

    /**
     * Prints the identifier's name
     * @param indent string used to format the AST visually
     */
    @Override
    public void print(String indent) {
        System.out.println(indent + name);
    }
}