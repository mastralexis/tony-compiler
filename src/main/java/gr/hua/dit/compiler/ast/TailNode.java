package gr.hua.dit.compiler.ast;

import gr.hua.dit.compiler.errors.SemanticException;
import gr.hua.dit.compiler.symbols.SymbolTable;
import gr.hua.dit.compiler.types.ListType;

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

    @Override
    public void sem(SymbolTable tbl) throws SemanticException {
        e.sem(tbl);
        if (!(e.getType() instanceof ListType)) throw new SemanticException("tail operator requires a list");
        if (((ListType) e.getType()).getBaseType() == null) throw new SemanticException("tail operator must not be called on an empty list");
        this.type = e.getType();
    }

    @Override
    public void print(String indent) {
        System.out.println(indent + "tail");
        if (e != null) e.print(indent + "  ");
    }
}
