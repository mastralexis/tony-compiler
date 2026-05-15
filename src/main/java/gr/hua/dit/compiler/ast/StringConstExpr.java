package gr.hua.dit.compiler.ast;
import gr.hua.dit.compiler.errors.SemanticException;
import gr.hua.dit.compiler.symbols.SymbolTable;
import gr.hua.dit.compiler.types.ArrayType;
import gr.hua.dit.compiler.types.BasicType;
import gr.hua.dit.compiler.visitors.Visitor;

/**
 * Represents a string literal expression node in the AST
 */
public class StringConstExpr extends Expr {
    private String value;

    /**
     * Constructor
     * @param value The literal string value of the constant
     */
    public StringConstExpr(String value) { this.value = value; }

    /**
     * Prints the literal string value of this node
     * @param indent string used to format the AST visually
     */
    @Override
    public void print(String indent) {
        System.out.println(indent + value);
    }

    /**
     * Set the type field to an ArrayType with base type Char
     */
    @Override
    public void sem(SymbolTable tbl) throws SemanticException {
        this.type = new ArrayType(BasicType.Char);
    }

    @Override
    public boolean isStringConstant() {
        return true;
    }

    @Override
    public <T> T accept(Visitor<T> v) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'accept'");
    }
}
