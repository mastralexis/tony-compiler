package gr.hua.dit.compiler.ast;

import gr.hua.dit.compiler.errors.SemanticException;
import gr.hua.dit.compiler.symbols.SymbolTable;
import gr.hua.dit.compiler.types.BasicType;
import gr.hua.dit.compiler.types.ListType;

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
}
