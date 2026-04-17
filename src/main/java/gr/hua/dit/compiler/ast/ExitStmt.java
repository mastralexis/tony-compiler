package gr.hua.dit.compiler.ast;

/**
 * Represents an exit statement node
 */
public class ExitStmt extends Stmt {

    /**
     * Prints the exit keyword
     * @param indent string used to format the AST visually
     */
    @Override
    public void print(String indent) {
        System.out.println(indent + "exit");
    }
}
