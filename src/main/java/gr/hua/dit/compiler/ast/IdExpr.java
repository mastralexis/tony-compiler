package gr.hua.dit.compiler.ast;

import gr.hua.dit.compiler.errors.SemanticException;
import gr.hua.dit.compiler.symbols.EntryKind;
import gr.hua.dit.compiler.symbols.SymbolEntry;
import gr.hua.dit.compiler.symbols.SymbolTable;
import gr.hua.dit.compiler.visitors.Visitor;

/**
 * Represents an identifier expression node in the AST
 */
public class IdExpr extends Expr {
    private String name;

    /**
     * Constructor
     * @param name The String representation of the identifier
     */
    public IdExpr(String name) { this.name = name; }

    /**
     * Prints the identifier's name
     * @param indent string used to format the AST visually
     */
    @Override
    public void print(String indent) {
        System.out.println(indent + name);
    }

    /**
     * Semantic analysis on an identifier expression
     * Looks up the identifier in the symbol table across scopes 
     * and ensures it resolves to a valid variable or parameter
     * Assigns the resolved type to this expression
     * @param tbl The symbol table of the current scope
     * @throws SemanticException If the identifier is undeclared or refers to a function
     */
    @Override
    public void sem(SymbolTable tbl) throws SemanticException {
        SymbolEntry entry = tbl.lookupRec(name);

        if (entry != null) {
            if (entry.getKind() == EntryKind.FUNCTION) {
                throw new SemanticException("Identifier '" + name + "' refers to a function and cannot be used as a variable or expression.", this);
            }
            this.type = entry.getType();
        } else {
            throw new SemanticException("Undeclared id: " + name, this);
        }
    }

    @Override
    public boolean isLValue() {
        return true;
    }

    @Override
    public <T> T accept(Visitor<T> v) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'accept'");
    }
}
