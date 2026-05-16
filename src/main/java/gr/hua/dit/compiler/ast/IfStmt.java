package gr.hua.dit.compiler.ast;

import gr.hua.dit.compiler.errors.SemanticException;
import gr.hua.dit.compiler.symbols.SymbolTable;
import gr.hua.dit.compiler.types.BasicType;
import gr.hua.dit.compiler.visitors.Visitor;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents an if statement node in the AST
 * It has the condition, "then" block and an optional "else" or "elsif
 */
public class IfStmt extends Stmt {

    private Expr c;
    private List<Stmt> thenStmt;
    private Object elseStmt;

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

    /**
     * Does semantic analysis on an if-statement
     * Evaluates the condition to ensure it is of boolean type and recursively
     * performs semantic analysis on the "then" block and any "else/elsif" blocks
     * @param tbl The symbol table of the current scope
     * @throws SemanticException If the condition is not a boolean or if any child statement has semantic errors
     */
    @Override
    public void sem(SymbolTable tbl) throws SemanticException {
        if (c != null) c.typeCheck(tbl, BasicType.Bool);
        if (thenStmt != null && !thenStmt.isEmpty()) {
            for (Stmt stmt : thenStmt) {
                stmt.sem(tbl);
            }
        }
        if (elseStmt != null) {
            if (elseStmt instanceof ASTNode) {
                ((ASTNode) elseStmt).sem(tbl);
            } else if (elseStmt instanceof List) {
                for (Object o : (List<?>) elseStmt) {
                    ((ASTNode) o).sem(tbl);
                }
            }
        }
    }

    @Override
    public boolean guaranteesReturn() {
        if (elseStmt == null) return false;

        boolean thenReturns = false;
        if (thenStmt != null) {
            for (Stmt s : thenStmt) {
                if (s != null && s.guaranteesReturn()) {
                    thenReturns = true;
                    break;
                }
            }
        }
        
        if (!thenReturns) return false;

        boolean elseReturns = false;
        if (elseStmt instanceof IfStmt) {
            elseReturns = ((IfStmt) elseStmt).guaranteesReturn();
        } else if (elseStmt instanceof List) {
            for (Object o : (List<?>) elseStmt) {
                if (o instanceof Stmt && ((Stmt) o).guaranteesReturn()) {
                    elseReturns = true;
                    break;
                }
            }
        }
        return thenReturns && elseReturns;
    }

    @Override
    public <T> T accept(Visitor<T> v) throws Exception {
        return v.visit(this);
    }
}
