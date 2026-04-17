package gr.hua.dit.compiler.ast;

/**
 * Represents a print statement node
 */
public class PrintStmt extends Stmt {
    private Expr e;

    /**
     * Constructor
     * @param e The expression that is being printed to the standard output
     */
    public PrintStmt(Expr e) {
        this.e = e;
    }

    /**
     * Prints the print keyword and the expression
     * @param indent string used to format the AST visually
     */
    @Override
    public void print(String indent) {
        System.out.println(indent + "print");
        if (e != null) e.print(indent + "  ");
    }
}
