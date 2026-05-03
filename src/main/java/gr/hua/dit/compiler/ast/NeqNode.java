package gr.hua.dit.compiler.ast;

import gr.hua.dit.compiler.errors.SemanticException;
import gr.hua.dit.compiler.errors.TypeException;
import gr.hua.dit.compiler.symbols.SymbolTable;
import gr.hua.dit.compiler.types.BasicType;
import gr.hua.dit.compiler.types.Type;

/**
 * Represents an inequality expression node in the AST
 */
public class NeqNode extends Expr {
    private Expr e1, e2;

    /**
     * Constructor
     * @param e1 The left-hand side expression
     * @param e2 The right-hand side expression
     */
    public NeqNode(Expr e1, Expr e2) {
        this.e1 = e1;
        this.e2 = e2;
    }

    /**
     * Prints the inequality operator "<>" and recursively prints its operands
     * @param indent string used to format the AST visually
     */
    @Override
    public void print(String indent) {
        System.out.println(indent + "<>");
        if (e1 != null) e1.print(indent + "  ");
        if (e2 != null) e2.print(indent + "  ");
    }

    @Override
    public void sem(SymbolTable tbl) throws SemanticException {
        e1.sem(tbl);
        e2.sem(tbl);

        Type t1 = e1.getType();
        Type t2 = e2.getType();

        if (!t1.equals(t2)) {
            throw new TypeException("Type mismatch in comparison: " + t1 + " != " + t2);
        }

        if (!(t1 instanceof BasicType)) {
            throw new TypeException("Comparisons are only allowed on basic types, got: " + t1);
        }

        this.type = BasicType.Bool;
    }
}
