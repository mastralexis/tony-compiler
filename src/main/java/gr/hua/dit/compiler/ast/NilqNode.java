package gr.hua.dit.compiler.ast;

import gr.hua.dit.compiler.errors.SemanticException;
import gr.hua.dit.compiler.symbols.SymbolTable;
import gr.hua.dit.compiler.types.BasicType;
import gr.hua.dit.compiler.types.ListType;
import gr.hua.dit.compiler.visitors.Visitor;

/**
 * Represents a 'nil?' (is empty) expression node in the AST
 */
public class NilqNode extends Expr {
    private Expr e;

    /**
     * Constructor
     * @param e The expression evaluating to a list to be checked
     */
    public NilqNode(Expr e) { this.e = e; }

    /**
     * Semantic analysis
     * Verifies that the provided operand evaluates to a valid list type
     * The resulting type of this expression is always set to boolean
     * @param tbl The symbol table of the current scope
     * @throws SemanticException If the operand is not a list type
     */
    @Override
    public void sem(SymbolTable tbl) throws SemanticException {
        e.sem(tbl);
        if (!(e.getType() instanceof ListType)) throw new SemanticException("nil? requires a list");
        this.type = BasicType.Bool;
    }

    /**
     * Prints yje "nil?" identifier and the list expression
     * @param indent string used to format the AST visually
     */
    @Override
    public void print(String indent) {
        System.out.println(indent + "nil?");
        if (e != null) e.print(indent + "  ");

    }

    @Override
    public <T> T accept(Visitor<T> v) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'accept'");
    }
}
