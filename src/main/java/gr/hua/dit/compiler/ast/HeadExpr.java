package gr.hua.dit.compiler.ast;

import gr.hua.dit.compiler.errors.SemanticException;
import gr.hua.dit.compiler.symbols.SymbolTable;
import gr.hua.dit.compiler.types.ListType;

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
     *
     */
    public void sem(SymbolTable tbl) throws SemanticException {
        e.sem(tbl);
        if (!(e.getType() instanceof ListType)) throw new SemanticException("head operator requires a list");
        if (((ListType)e.getType()).getBaseType() == null) throw new SemanticException("head operator must not be called on an empty list");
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
}
