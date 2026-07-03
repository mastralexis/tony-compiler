package gr.hua.dit.compiler.ast;

import java.util.ArrayList;
import java.util.List;

import gr.hua.dit.compiler.visitors.Visitor;

/**
 * Represents a function call used as an expression node in the AST
 * This evaluates to a value that can be assigned or used in further operations
 */
public class CallExpr extends Expr {
    private String id;       // name of function
    private List<Expr> args; // list of expressions being passed to it

    /**
     * Constructor
     * @param id The name of the function
     * @param args A list of arguments passed to the function
     */
    public CallExpr(String id, List<Expr> args) {
        this.id = id;
        this.args = args;
    }

    public String getId() { return id; }
    public List<Expr> getArgs() {
        if (args == null) {
            return new ArrayList<>();
        }
        return args;
    }

    @Override
    public <T> T accept(Visitor<T> v) throws Exception {
        return v.visit(this);
    }
}
