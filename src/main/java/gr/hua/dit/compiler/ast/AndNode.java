package gr.hua.dit.compiler.ast;

import gr.hua.dit.compiler.errors.SemanticException;
import gr.hua.dit.compiler.symbols.SymbolTable;
import gr.hua.dit.compiler.types.BasicType;

/**
 * Represents a logical AND expression node in a AST
 */
public class AndNode extends Expr {
    private Expr e1, e2;

    /**
     * Constructor
     * @param e1 The left-hand boolean expression
     * @param e2 The right-hand boolean expression
     */
    public AndNode(Expr e1, Expr e2) {
        this.e1 = e1;
        this.e2 = e2;
    }

    /**
     * Prints the "and" operator and its left and right operands
     * @param indent string used to format the AST visually
     */
    @Override
    public void print(String indent) {
        System.out.println(indent + "(and)");
        if (e1 != null) e1.print(indent + "  ");
        if (e2 != null) e2.print(indent + "  ");
    }

    @Override
    public void sem(SymbolTable tbl) throws SemanticException {
        e1.typeCheck(tbl, BasicType.Bool);
        e2.typeCheck(tbl, BasicType.Bool);
        this.type = BasicType.Bool;
    }
}
