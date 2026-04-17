package gr.hua.dit.compiler.ast;

import java.util.List;

/**
 * Represents a function call used as an expression node in the AST
 * This evaluates to a value that can be assigned or used in further operations
 */
public class CallExpr extends Expr {
    private String id;
    private List<Expr> args;

    /**
     * Constructor
     * @param id The name of the function
     * @param args A list of arguments passed to the function
     */
    public CallExpr(String id, List<Expr> args) {
        this.id = id;
        this.args = args;
    }

    /**
     * Prints the function call id and the arguments
     * @param indent string used to format the AST visually
     */
    @Override
    public void print(String indent) {
        System.out.println(indent + "call: " + id );
        if (args != null) {
            for (Expr arg : args) {
                if (arg != null) arg.print(indent + "  ");
            }
        }
    }
}