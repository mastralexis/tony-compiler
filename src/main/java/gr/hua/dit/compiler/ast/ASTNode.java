package gr.hua.dit.compiler.ast;

/**
 * The base class for all nodes in the Abstract Syntax Tree
 */
public abstract class ASTNode {
    /**
     * Print the node to the standard output
     * @param indent string used to format the AST visually
     */
    public abstract void print(String indent);
}
