package gr.hua.dit.compiler.ast;

/**
 * Represents a return statement node in the AST
 */
public class ReturnStmt extends Stmt {
    private Expr e;

    /**
     * Constructor
     * @param e The expression representing the value to be returned
     *          ( it may be null if used in a void function )
     */
    public ReturnStmt(Expr e) {
        this.e = e;
    }

    /**
     * Prints the return keyword and the expression to be returned
     * @param indent string used to format the AST visually
     */
    @Override
    public void print(String indent) {
        System.out.println(indent + "return");
        if (e != null) e.print(indent + "  ");
    }
}