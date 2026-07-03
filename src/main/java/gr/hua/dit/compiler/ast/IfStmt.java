package gr.hua.dit.compiler.ast;

import gr.hua.dit.compiler.visitors.Visitor;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents an if statement node in the AST
 * It has the condition, "then" block and an optional "else" or "elsif
 */
public class IfStmt extends Stmt {

    private Expr c;             // the boolean being evaluated as the condition
    private List<Stmt> thenStmt;// the sequence of statements executed if c is true
    // if IfStmt is if-then.      the elseStmt is null
    // if IfStmt is if-then-else  the elseStmt is List<Stmt>
    // if IfStmt is if-then-elsif the elseStmt is IfStmt
    private Object elseStmt;    // what happens in the false path.

    public IfStmt(Expr c, List<Stmt> thenStmt, Object elseStmt) {
        this.c = c;
        this.thenStmt = thenStmt;
        this.elseStmt = elseStmt;
    }

    public Expr getC() { return c; }
    public List<Stmt> getThenStmt() {
        if (thenStmt == null)
            thenStmt = new ArrayList<>();
        return thenStmt;
    }
    public Object getElseStmt() { return elseStmt; }

    @Override
    public <T> T accept(Visitor<T> v) throws Exception {
        return v.visit(this);
    }
}
