package gr.hua.dit.compiler.ast;

import gr.hua.dit.compiler.errors.SemanticException;
import gr.hua.dit.compiler.symbols.SymbolTable;
import gr.hua.dit.compiler.types.ListType;
import gr.hua.dit.compiler.visitors.Visitor;

/**
 * Represents a list 'tail' expression node in the AST
 * Evaluates to a new list containing all elements of the given list except the first one
 */
public class TailNode extends Expr {
    private Expr e;

    /**
     * Constructor
     * @param e The expression evaluating the list
     */
    public TailNode(Expr e) { this.e = e; }

    /**
     * Semantic analysis
     * Verifies that the provided operand evaluates to a valid list type
     * and that it is not called into an empty list
     * The resulting type of this expression is set to the same list type as the operand
     * @param tbl The symbol table of the current scope
     * @throws SemanticException If the operand is not a list type
     */
    @Override
    public void sem(SymbolTable tbl) throws SemanticException {
        e.sem(tbl);

        if (!(e.getType() instanceof ListType)) 
            throw new SemanticException("tail operator requires a list", this);

        if (((ListType) e.getType()).getBaseType() == null) 
            throw new SemanticException("tail operator must not be called on an empty list", this);

        this.type = e.getType();
    }

    @Override
    public void print(String indent) {
        System.out.println(indent + "tail");
        if (e != null) e.print(indent + "  ");
    }

    @Override
    public <T> T accept(Visitor<T> v) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'accept'");
    }
}
