package gr.hua.dit.compiler.ast;

import gr.hua.dit.compiler.errors.SemanticException;
import gr.hua.dit.compiler.symbols.SymbolTable;
import gr.hua.dit.compiler.types.BasicType;

/**
 * Representing a subtraction expression node in the AST
 */
public class SubNode extends Expr {
    private Expr e1;
    private Expr e2;

    /**
     * Constructor
     * @param e1 The left-hand side of the expression
     * @param e2 The right-hand side of the expression
     */
    public SubNode(Expr e1, Expr e2) {
        this.e1 = e1;
        this.e2 = e2;
    }

    /**
     * Prints the "-" operator and then the left and right-hand operands
     * @param indent string used to format the AST visually
     */
    @Override
    public void print(String indent) {
        System.out.println(indent + "(-)");
        if (e1 != null) e1.print(indent + "  ");
        if (e2 != null) e2.print(indent + "  ");
    }

    @Override
    public void sem(SymbolTable tbl) throws SemanticException {
        e1.typeCheck(tbl, BasicType.Int);
        e2.typeCheck(tbl, BasicType.Int);
        this.type = BasicType.Int;
    }
}