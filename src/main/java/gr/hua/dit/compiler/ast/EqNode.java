package gr.hua.dit.compiler.ast;

import gr.hua.dit.compiler.visitors.Visitor;

/**
 * Represents an equality expression node in the AST
 */
public class EqNode extends RelationalNode {
    /**
     * Constructor
     * @param e1 The left-hand side expression
     * @param e2 The right-hand side expression
     */
    public EqNode(Expr e1, Expr e2) {
        super(e1, e2);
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
    public <T> T accept(Visitor<T> v) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'accept'");
    }
}
