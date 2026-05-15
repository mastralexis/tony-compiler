package gr.hua.dit.compiler.ast;

import gr.hua.dit.compiler.errors.SemanticException;
import gr.hua.dit.compiler.symbols.SymbolTable;
import gr.hua.dit.compiler.visitors.Visitor;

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

    /**
     * Semantic analysis on this standalone function call statement
     * Validates the call and ensures the function does NOT return a value
     * @param tbl The symbol table of the current scope.
     * @throws SemanticException If the call is invalid or the function returns a value
     */
    @Override
    public void sem(SymbolTable tbl) throws SemanticException {
        if (call != null) {
            call.validateCall(tbl);
            if (call.getType() != null) {
                throw new SemanticException("Function calls used as standalone statements must not return a value", this);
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

    @Override
    public <T> T accept(Visitor<T> v) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'accept'");
    }
}
