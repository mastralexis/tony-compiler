package gr.hua.dit.compiler.ast;

import gr.hua.dit.compiler.errors.SemanticException;
import gr.hua.dit.compiler.symbols.SymbolTable;
import gr.hua.dit.compiler.types.BasicType;
import gr.hua.dit.compiler.visitors.Visitor;

/**
 * Represents a character literal expression
 */
public class CharConstExpr extends Expr {
    private String value;

    /**
     * Constructor
     * @param value The character stored as a String
     */
    public CharConstExpr(String value) { this.value = value; }

    /**
     * Prints the literal character inside of single quotes
     * @param indent string used to format the AST visually
     */
    @Override
    public void print(String indent) {
        System.out.println(indent + "'" + value + "'");
    }

    /**
     * Set the type field to the enum BasicType.Char
     * @param tbl The symbol table of the current scope
     * @throws SemanticException If an error occurs during literal resolution
     */
    @Override
    public void sem(SymbolTable tbl) throws SemanticException {
        this.type = BasicType.Char;
    }

    @Override
    public <T> T accept(Visitor<T> v) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'accept'");
    }
}
