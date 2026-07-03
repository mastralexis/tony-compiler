package gr.hua.dit.compiler.ast;

import gr.hua.dit.compiler.visitors.Visitor;

import java.util.List;

/**
 * Represents a for loop statement in the AST
 * It contains initialization statements, the loop condition, iteration step statements
 * and a loop body that consist of a list of basic statements
 */
public class ForStmt extends Stmt {
    private List<Stmt> init;
    private Expr       cond;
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

    public List<Stmt> getInit() { return init; }
    public Expr getCond()       { return cond; }
    public List<Stmt> getStep() { return step; }
    public List<Stmt> getBody() { return body; }

    @Override
    public <T> T accept(Visitor<T> v) throws Exception {
        return v.visit(this);
    }
}
