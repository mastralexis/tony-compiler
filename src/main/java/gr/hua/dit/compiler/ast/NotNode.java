package gr.hua.dit.compiler.ast;

import gr.hua.dit.compiler.errors.SemanticException;
import gr.hua.dit.compiler.symbols.SymbolTable;
import gr.hua.dit.compiler.types.BasicType;
import gr.hua.dit.compiler.visitors.Visitor;

/**
 * Represents a logical NOT expression node in the AST
 */
public class NotNode extends Expr {
    private Expr e;

    /**
     * Constructor
     * @param e The boolean expression to be negated
     */
    public NotNode(Expr e) { this.e = e; }

    public Expr getE() { return e; }

    @Override
    public void sem(SymbolTable tbl) throws SemanticException {
        e.typeCheck(tbl, BasicType.Bool);
        this.type = BasicType.Bool;
    }

    @Override
    public <T> T accept(Visitor<T> v) throws Exception {
        return v.visit(this);
    }
}
