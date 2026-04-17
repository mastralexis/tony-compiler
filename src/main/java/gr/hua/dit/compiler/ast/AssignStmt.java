package gr.hua.dit.compiler.ast;

/**
 * Represents an assignment statement node in the AST
 * Used for assigning the result of an expression to a specific variable or array index
 */
public class AssignStmt extends Stmt {

    private Expr var;
    private Expr e;

    /**
     * Constructor
     * @param var The left-hand side expression
     * @param e The right-hand side expression
     */
    public AssignStmt(Expr var, Expr e) {
        this.var = var;
        this.e = e;
    }

    /**
     * Prints the assignment operator
     * and its left and right-hand side expressions
     * @param indent string used to format the AST visually
     */
    @Override
    public void print(String indent) {
        System.out.println(indent + ":=");
        if (var != null) var.print(indent + "  ");
        if (e != null) e.print(indent + "  ");
    }
}
