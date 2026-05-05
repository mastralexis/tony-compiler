package gr.hua.dit.compiler.ast;

import gr.hua.dit.compiler.errors.SemanticException;
import gr.hua.dit.compiler.symbols.SymbolTable;
import gr.hua.dit.compiler.types.BasicType;

/**
 * For logical operations
 * Enforces that both operands evaluate to a bool type and sets the
 * resulting expression type to bool
 */
public abstract class LogicalNode extends Expr {
    protected Expr e1, e2;

    public LogicalNode(Expr e1, Expr e2) {
        this.e1 = e1;
        this.e2 = e2;
    }

    @Override
    public void sem(SymbolTable tbl) throws SemanticException {
        e1.typeCheck(tbl, BasicType.Bool);
        e2.typeCheck(tbl, BasicType.Bool);
        this.type = BasicType.Bool;
    }
}
