package gr.hua.dit.compiler.ast;

import gr.hua.dit.compiler.errors.SemanticException;
import gr.hua.dit.compiler.symbols.SymbolTable;
import gr.hua.dit.compiler.types.ArrayType;
import gr.hua.dit.compiler.types.BasicType;
import gr.hua.dit.compiler.visitors.Visitor;

/**
 * Represents an array access expression node
 */
public class ArrayAccessExpr extends Expr {
    private Expr array;
    private Expr index;

    /**
     * Constructor
     * @param array The expression evaluating to the target array
     * @param index The expression evaluating to the index position
     */
    public ArrayAccessExpr(Expr array, Expr index) {
        this.array = array;
        this.index = index;
    }

    public Expr getArray() { return array; }
    public Expr getIndex() { return index; }
    @Override public boolean isLValue() { return true; }

    @Override
    public boolean isStringConstant() {
        return array != null && array.isStringConstant();
    }

    @Override
    public <T> T accept(Visitor<T> v) throws Exception {
        return v.visit(this);
    }
}
