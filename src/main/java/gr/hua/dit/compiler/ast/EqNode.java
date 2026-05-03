package gr.hua.dit.compiler.ast;

import gr.hua.dit.compiler.errors.SemanticException;
import gr.hua.dit.compiler.errors.TypeException;
import gr.hua.dit.compiler.symbols.SymbolTable;
import gr.hua.dit.compiler.types.BasicType;
import gr.hua.dit.compiler.types.Type;

/**
 * Represents an equality expression node in the AST
 */
public class EqNode extends Expr {
    private Expr e1, e2;

    /**
     * Constructor
     * @param e1 The left-hand side expression
     * @param e2 The right-hand side expression
     */
    public EqNode(Expr e1, Expr e2) {
        this.e1 = e1;
        this.e2 = e2;
    }

    /**
     * Prints the "=" and then its operands
     * @param indent string used to format the AST visually
     */
    @Override
    public void print(String indent) {
        System.out.println(indent + "(=)");
        e1.print(indent + "  ");
        e2.print(indent + "  ");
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
