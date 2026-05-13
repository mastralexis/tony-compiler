package gr.hua.dit.compiler.ast;

import gr.hua.dit.compiler.errors.SemanticException;
import gr.hua.dit.compiler.symbols.SymbolEntry;
import gr.hua.dit.compiler.symbols.SymbolTable;
import gr.hua.dit.compiler.types.Type;

/**
 * Represents a return statement node in the AST
 */
public class ReturnStmt extends Stmt {
    private Expr e;

    /**
     * Constructor
     * @param e The expression representing the value to be returned
     *          ( it may be null if used in a void function )
     */
    public ReturnStmt(Expr e) {
        this.e = e;
    }

    @Override
    public void sem(SymbolTable tbl) throws SemanticException {
        SymbolEntry expectedRet = tbl.lookupRec("@return_type");
        
        if (expectedRet == null) {
            throw new SemanticException("Return statement used outside of a function scope");
        }

        Type expectedType = expectedRet.getType();
        
        if (expectedType == null) {
            throw new SemanticException("Cannot use 'return' in a void procedure. Use 'exit' instead");
        }

        if (e != null) {
            e.sem(tbl);
            Type exprType = e.getType();
            
            if (exprType == null) {
                throw new SemanticException("Cannot return a void expression.");
            }
            if (!exprType.equals(expectedType)) {
                throw new SemanticException("Return type mismatch. Expected " + expectedType + " but got " + exprType);
            }
        }
    }

    /**
     * Prints the return keyword and the expression to be returned
     * @param indent string used to format the AST visually
     */
    @Override
    public void print(String indent) {
        System.out.println(indent + "return");
        if (e != null) e.print(indent + "  ");
    }

    @Override
    public boolean guaranteesReturn() {
        return true;
    }
}
