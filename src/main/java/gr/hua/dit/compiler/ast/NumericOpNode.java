package gr.hua.dit.compiler.ast;

import gr.hua.dit.compiler.errors.SemanticException;
import gr.hua.dit.compiler.symbols.SymbolTable;
import gr.hua.dit.compiler.types.BasicType;

/**
 * For arithmetic operations
 * Enforces that both operands are integers and sets
 * the resulting expression type to Int
 */
public abstract class NumericOpNode extends Expr {
    protected final Expr e1, e2;

    public NumericOpNode(Expr e1, Expr e2) {
        this.e1 = e1;
        this.e2 = e2;
    }

    /**
     * Semantic analysis
     * Evaluates both the left and right operands to ensure they are of integer type
     * The resulting type of this expression is set to integer
     * @param tbl The symbol table of the current scope
     * @throws SemanticException If either operand does not evaluate to an integer
     */
    @Override
    public void sem(SymbolTable tbl) throws SemanticException {
        e1.typeCheck(tbl, BasicType.Int);
        e2.typeCheck(tbl, BasicType.Int);
        this.type = BasicType.Int;
    }

    public Expr getE2() { return e2; }
    public Expr getE1() { return e1; }
}
