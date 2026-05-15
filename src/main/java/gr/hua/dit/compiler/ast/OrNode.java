package gr.hua.dit.compiler.ast;

import gr.hua.dit.compiler.visitors.Visitor;

/**
 * Represents a logical OR expression node in the AST
 */
public class OrNode extends LogicalNode {
    /**
     * Constructor
     * @param e1 The left-hand boolean expression
     * @param e2 The right-hand boolean expression
     */
    public OrNode(Expr e1, Expr e2) {
        super(e1, e2);
    }

    /**
     * Prints the "or" operator and then the left and right operands
     * @param indent string used to format the AST visually
     */
    @Override
    public void print(String indent) {
        System.out.println(indent + "or");
        if (e1 != null) e1.print(indent + "  ");
        if (e2 != null) e2.print(indent + "  ");
    }

    @Override
    public <T> T accept(Visitor<T> v) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'accept'");
    }
}
