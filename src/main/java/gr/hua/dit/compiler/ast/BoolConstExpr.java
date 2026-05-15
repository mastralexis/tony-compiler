package gr.hua.dit.compiler.ast;

import gr.hua.dit.compiler.errors.SemanticException;
import gr.hua.dit.compiler.symbols.SymbolTable;
import gr.hua.dit.compiler.types.*;
import gr.hua.dit.compiler.visitors.Visitor;

/**
 * Represents a boolean literal
 */
public class BoolConstExpr extends Expr {
    private boolean value;
    public BoolConstExpr(boolean value) {
        this.value = value;
    }

    @Override
    public void print(String indent) {
        System.out.println(indent + value);
    }

    /**
     * Set the type field to the enum BasicType.Bool
     * @param tbl The symbol table of the current scope
     * @throws SemanticException If an error occurs during literal resolution
     */
    @Override
    public void sem(SymbolTable tbl) throws SemanticException {
        this.type = BasicType.Bool;
    }

    @Override
    public <T> T accept(Visitor<T> v) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'accept'");
    }
}
