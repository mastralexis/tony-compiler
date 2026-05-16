package gr.hua.dit.compiler.ast;

import gr.hua.dit.compiler.errors.SemanticException;
import gr.hua.dit.compiler.symbols.SymbolTable;
import gr.hua.dit.compiler.types.ListType;
import gr.hua.dit.compiler.visitors.Visitor;

/**
 * Represents a "nil" expression
 */
public class NilExpr extends Expr {

    @Override
    public void sem(SymbolTable tbl) throws SemanticException {
        this.type = new ListType(null);
    }

    @Override
    public <T> T accept(Visitor<T> v) throws Exception {
        return v.visit(this);
    }

}
