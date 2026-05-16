package gr.hua.dit.compiler.ast;

import gr.hua.dit.compiler.errors.SemanticException;
import gr.hua.dit.compiler.symbols.SymbolTable;
import gr.hua.dit.compiler.types.ArrayType;
import gr.hua.dit.compiler.types.BasicType;
import gr.hua.dit.compiler.visitors.Visitor;

/**
 * Represents a memory allocation (new) expression
 */
public class NewExpr extends Expr {
    private TypeNode t;
    private Expr e;

    /**
     * Constructor
     * @param t The data type of the elements being allocated
     * @param e The expression evaluating the size of the allocation
     */
    public NewExpr(TypeNode t, Expr e) {
        this.t = t;
        this.e = e;
    }

    public TypeNode getT() { return t; }
    public Expr getE() { return e; }

    /**
     * Semantic analysis
     * Ensures that the specified base type is valid and that the size expression 
     * evaluates strictly to an int. Sets the resulting type to an array of the specified type
     * @param tbl The symbol table of the current scope
     * @throws SemanticException If the size expression does not evaluate to an int
     */
    @Override
    public void sem(SymbolTable tbl) throws SemanticException {
        e.typeCheck(tbl, BasicType.Int);
        if (e instanceof IntConstExpr) {
            int size = ((IntConstExpr) e).getValue();
            if (size <= 0) {
                throw new SemanticException("Array size must be a strictly positive integer, got: " + size);
            }
        }
        this.type = new ArrayType(t.getType());
    }

    @Override
    public <T> T accept(Visitor<T> v) throws Exception {
        return v.visit(this);
    }
}
