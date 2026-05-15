package gr.hua.dit.compiler.ast;

import gr.hua.dit.compiler.errors.SemanticException;
import gr.hua.dit.compiler.symbols.SymbolEntry;
import gr.hua.dit.compiler.symbols.SymbolTable;
import gr.hua.dit.compiler.visitors.Visitor;

/**
 * Represents an exit statement node
 */
public class ExitStmt extends Stmt {

    /**
     * Semantic analysis
     * It ensures that 'exit' is only used within the scope of a 
     * function that is a void procedure
     * @param tbl The symbol table of the current scope
     * @throws SemanticException If used outside a function or inside a function that expects a return value.
     */
    @Override
    public void sem(SymbolTable tbl) throws SemanticException {
        SymbolEntry expectedRet = tbl.lookupRec("@return_type");
        
        if (expectedRet == null) {
            throw new SemanticException("Exit statement used outside of a function scope");
        }

        if (expectedRet.getType() != null) {
            throw new SemanticException("Cannot use 'exit' in a function that returns a value. Use 'return <expr>' instead");
        }
    }

    /**
     * Prints the exit keyword
     * @param indent string used to format the AST visually
     */
    @Override
    public void print(String indent) {
        System.out.println(indent + "exit");
    }

    @Override
    public boolean guaranteesReturn() {
        return true;
    }

    @Override
    public <T> T accept(Visitor<T> v) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'accept'");
    }
}
