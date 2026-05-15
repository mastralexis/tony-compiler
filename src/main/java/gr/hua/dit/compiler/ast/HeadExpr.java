package gr.hua.dit.compiler.ast;

import gr.hua.dit.compiler.errors.SemanticException;
import gr.hua.dit.compiler.symbols.SymbolTable;
import gr.hua.dit.compiler.types.ListType;
import gr.hua.dit.compiler.visitors.Visitor;

/**
 * Represents the list head expression
 */
public class HeadExpr extends Expr {
    private Expr e;

    /**
     * Constructor
     * @param e the expression evaluating to a list
     */
    public HeadExpr(Expr e) { this.e = e; }

    /**
     * Semantic analysis
     * Verifies that the provided operand evaluates to a valid list type
     * and that it is not called into an empty list
     * The resulting type if this expr is set to the base type of the list
     * @param tbl The symbol table of the current scope
     * @throws SemanticException If the operand is not a list type
     */
    public void sem(SymbolTable tbl) throws SemanticException {
        e.sem(tbl);
        if (!(e.getType() instanceof ListType)) 
            throw new SemanticException("head operator requires a list", this);
        if (((ListType)e.getType()).getBaseType() == null) 
            throw new SemanticException("head operator must not be called on an empty list", this);
        this.type = ((ListType) e.getType()).getBaseType();
    }

    /**
     * Prints the "head: identifier and the list expression
     * @param indent string used to format the AST visually
     */
    @Override
    public void print(String indent) {
        System.out.println(indent + "head");
        if (e != null) e.print(indent + "  ");
    }

    @Override
    public <T> T accept(Visitor<T> v) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'accept'");
    }
}
