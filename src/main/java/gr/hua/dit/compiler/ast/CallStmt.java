package gr.hua.dit.compiler.ast;

import gr.hua.dit.compiler.errors.SemanticException;
import gr.hua.dit.compiler.symbols.SymbolTable;

/**
 * Represents a function call used as a standalone statement node in the AST
 * This is used when a function is called primarily for its side effects (like printing)
 * and its return value (if it has) is ignored
 */
public class CallStmt extends Stmt {
    private CallExpr call;

    /**
     * Constructs a new CallStmt node by wrapping a CallExpr
     * @param call The function call expression
     */
    public CallStmt(CallExpr call) {
        this.call = call;
    }

    @Override
    public void sem(SymbolTable tbl) throws SemanticException {
        if (call != null) {
            if (call != null) {
                call.sem(tbl);
                if (call.getType() != null) {
                    throw new SemanticException("Funtion calls used as standalone statements must not return a value.");
                }
            }
        }
    }

    /**
     * Calls the CallExpr print method
     * @param indent string used to format the AST visually
     */
    @Override
    public void print(String indent) {
        call.print(indent);
    }
}
