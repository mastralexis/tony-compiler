package gr.hua.dit.compiler.ast;

import gr.hua.dit.compiler.errors.SemanticException;
import gr.hua.dit.compiler.symbols.SymbolTable;
import gr.hua.dit.compiler.types.BasicType;
import gr.hua.dit.compiler.visitors.Visitor;

import java.util.List;

/**
 * Represents a for loop statement in the AST
 * It contains initialization statements, the loop condition, iteration step statements
 * and a loop body that consist of a list of basic statements
 */
public class ForStmt extends Stmt {
    private List<Stmt> init;
    private Expr cond;
    private List<Stmt> step;
    private List<Stmt> body;

    /**
     * Constructor
     * @param init A list of statements executed once before the loop begins
     * @param cond The condition expression evaluated before each iteration
     * @param step A list of statements executed at the end of each iteration (like variable incrementing)
     * @param body A list of statements comprising the main body of the loop
     */
    public ForStmt(List<Stmt> init, Expr cond, List<Stmt> step, List<Stmt> body) {
        this.init = init;
        this.cond = cond;
        this.step = step;
        this.body = body;
    }

    /**
     * Prints the initialization, condition, step, and body of the for-loop
     * @param indent string used to format the AST visually
     */
    @Override
    public void print(String indent) {
        System.out.println(indent + "for");

        if (init != null &&  !init.isEmpty()) {
            System.out.println(indent + "init:");
            for (Stmt stmt : init) stmt.print(indent + "    ");
        }

        if (cond != null) {
            System.out.println(indent + "cond:");
            cond.print(indent + "    ");
        }

        if (step != null && !step.isEmpty()) {
            System.out.println(indent + "step:");
            for (Stmt stmt : step) stmt.print(indent + "    ");
        }

        if (body != null && !body.isEmpty()) {
            System.out.println(indent + "body:");
            for (Stmt stmt : body) stmt.print(indent + "    ");
        }
    }

    /**
     * Semantic analysis
     * It analyzes the initialization list, ensures the loop condition evaluates to a boolean type,
     * analyzes the step list, and finally performs semantic analysis on the loop's body
     * @param tbl The symbol table of the current scope
     * @throws SemanticException If the condition is not a boolean, or if semantic errors occur in the loop's statements
     */
    @Override
    public void sem(SymbolTable tbl) throws SemanticException {
        if (init != null && !init.isEmpty()) for (Stmt stmt : init) stmt.sem(tbl);
        if (cond != null)                    cond.typeCheck(tbl, BasicType.Bool);
        if (step != null && !step.isEmpty()) for (Stmt stmt : step) stmt.sem(tbl);
        if (body != null && !body.isEmpty()) for (Stmt stmt : body) stmt.sem(tbl);
    }

    @Override
    public <T> T accept(Visitor<T> v) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'accept'");
    }
}
