package gr.hua.dit.compiler.ast;

import gr.hua.dit.compiler.errors.SemanticException;
import gr.hua.dit.compiler.symbols.SymbolTable;
import gr.hua.dit.compiler.types.ArrayType;
import gr.hua.dit.compiler.types.BasicType;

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

    /**
     * Prints the "new" keyword and the type and size expressions
     * @param indent string used to format the AST visually
     */
    @Override
    public void print(String indent) {
        System.out.println(indent + "new");
        if (t != null) {
            t.print(indent + "  ");
            System.out.println();
        }
        if (e != null) e.print(indent + "  ");
    }
}
