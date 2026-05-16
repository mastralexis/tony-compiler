package gr.hua.dit.compiler.ast;

import gr.hua.dit.compiler.errors.SemanticException;
import gr.hua.dit.compiler.errors.TypeException;
import gr.hua.dit.compiler.symbols.SymbolTable;
import gr.hua.dit.compiler.types.BasicType;
import gr.hua.dit.compiler.types.Type;

/**
 * For relational comparison operations
 * Enforces that both operands share the same basic type and sets
 * the resulting experssion type to bool
 */
public abstract class RelationalNode extends Expr {
    protected final Expr e1, e2;

    public RelationalNode(Expr e1, Expr e2) {
        this.e1 = e1;
        this.e2 = e2;
    }

    public Expr getE1() { return e1; }
    public Expr getE2() { return e2; }

    /**
     * Semantic analysis
     * Ensures that both operands evaluate to the exact same basic type
     * The resulting type of this expression is set to boolean
     * @param tbl The symbol table of the current scope
     * @throws SemanticException If the operands are of different types or are not valid
     */
    @Override
    public void sem(SymbolTable tbl) throws SemanticException {
        e1.sem(tbl);
        e2.sem(tbl);

        Type t1 = e1.getType();
        Type t2 = e2.getType();

        if (t1 == null || t2 == null) {
            throw new SemanticException("Cannot compare void expressions.");
        }

        if (!t1.equals(t2)) {
            throw new TypeException("Type mismatch in comparison: " + t1 + " != " + t2, this);
        }

        if (!(t1 instanceof BasicType)) {
            throw new TypeException("Comparisons are only allowed on basic types, got: " + t1, this);
        }

        this.type = BasicType.Bool;
    }
}
