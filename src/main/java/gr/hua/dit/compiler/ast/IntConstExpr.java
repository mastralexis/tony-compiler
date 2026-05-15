package gr.hua.dit.compiler.ast;

import gr.hua.dit.compiler.errors.SemanticException;
import gr.hua.dit.compiler.types.BasicType;
import gr.hua.dit.compiler.visitors.Visitor;
import gr.hua.dit.compiler.symbols.SymbolTable;

/**
 * Represents an integer literal in the AST
 */
public class IntConstExpr extends Expr {
    private Integer value;

    /**
     * Constructor
     * @param value The integer value of the constant
     */
    public IntConstExpr(Integer value) {
        this.value = value;
    }

    public Integer getValue() {
        return value;
    }

    /**
     * Prints the integer value of this node
     * @param indent string used to format the AST visually
     */
    @Override
    public void print(String indent) {
        System.out.println(indent + value);
    }

    /**
     * Set the type field to the enum BasicType.Int
     * @param tbl The symbol table of the current scope
     * @throws SemanticException If an error occurs during literal resolution
     */
    @Override
    public void sem(SymbolTable tbl) throws SemanticException {
        this.type = BasicType.Int;
    }

    @Override
    public <T> T accept(Visitor<T> v) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'accept'");
    }
}
