package gr.hua.dit.compiler.ast;

/**
 * Represents a 'skip' statement node
 */
public class SkipStmt extends Stmt {

    /**
     * Prints the skip keyword
     * @param indent string used to format the AST visually
     */
    @Override
    public void print(String indent) {
        System.out.println(indent + "skip");
    }
}
