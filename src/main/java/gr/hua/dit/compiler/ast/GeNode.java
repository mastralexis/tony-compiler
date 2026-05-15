package gr.hua.dit.compiler.ast;

import gr.hua.dit.compiler.visitors.Visitor;

/**
 * Represents a "greater equal" expression node in the AST
 */
public class GeNode extends RelationalNode {
    /**
     * Constructor
     * @param e1 the left-hand side expression
     * @param e2 the right-hand side expression
     */
    public GeNode(Expr e1, Expr e2) {
        super(e1, e2);
    }

    /**
     * Prints the ">=" operator and the operands
     * @param indent string used to format the AST visually
     */
    @Override
    public void print(String indent) {
        System.out.println(indent + ">=");
        if (e1 != null) e1.print(indent + "  ");
        if (e2 != null) e2.print(indent + "  ");
    }

    @Override
    public <T> T accept(Visitor<T> v) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'accept'");
    }

}
