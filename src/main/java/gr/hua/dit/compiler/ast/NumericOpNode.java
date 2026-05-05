package gr.hua.dit.compiler.ast;

import gr.hua.dit.compiler.errors.SemanticException;
import gr.hua.dit.compiler.symbols.SymbolTable;
import gr.hua.dit.compiler.types.BasicType;

/**
 * For arithmetic operations.
 * Enforces that both operands are integers and sets
 * the resulting expression type to Int
 */
public abstract class NumericOpNode extends Expr {
    protected Expr e1;
    protected Expr e2;

    public NumericOpNode(Expr e1, Expr e2) {
        this.e1 = e1;
        this.e2 = e2;
    }

    @Override
    public void sem(SymbolTable tbl) throws SemanticException {
        e1.typeCheck(tbl, BasicType.Int);
        e2.typeCheck(tbl, BasicType.Int);
        this.type = BasicType.Int;
    }
}
