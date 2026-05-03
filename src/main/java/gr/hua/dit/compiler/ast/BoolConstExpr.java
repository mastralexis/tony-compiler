package gr.hua.dit.compiler.ast;

import gr.hua.dit.compiler.errors.SemanticException;
import gr.hua.dit.compiler.symbols.SymbolTable;
import gr.hua.dit.compiler.types.*;

/**
 * Represents a boolean literal
 */
public class BoolConstExpr extends Expr {
    private boolean value;
    public BoolConstExpr(boolean value) {
        this.value = value;
    }

    @Override
    public void print(String indent) {
        System.out.println(indent + value);
    }

    @Override
    public void sem(SymbolTable tbl) throws SemanticException {
        this.type = BasicType.Bool;
    }
}
