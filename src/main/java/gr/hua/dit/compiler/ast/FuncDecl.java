package gr.hua.dit.compiler.ast;

/**
 * Represents a function declaration node in the AST
 * it only specifies the function's header
 */
public class FuncDecl extends ASTNode {
    private Header header;

    /**
     * Constructor
     * @param header The signature of the function
     */
    public FuncDecl(Header header) { this.header = header; }

    /**
     * Prints the declaration structure and then the function header
     * @param indent string used to format the AST visually
     */
    @Override
    public void print(String indent) {
        System.out.println(indent);
        if (header != null) header.print(indent + "  ");
    }
}