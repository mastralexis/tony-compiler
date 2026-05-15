package gr.hua.dit.compiler.ast;

import gr.hua.dit.compiler.visitors.Visitor;

/**
 * Represents a remainder expression node in the AST
 */
public class ModNode extends NumericOpNode {
    /**
     * Constructor
     * @param e1 the dividend
     * @param e2 the divisor
     */
    public ModNode(Expr e1, Expr e2) {
        super(e1, e2);
    }

    /**
     * Prints "mod" and then the operands
     * @param indent string used to format the AST visually
     */
    @Override
    public void print(String indent) {
        System.out.println(indent + "mod");
        if (e1 != null) e1.print(indent + "  ");
        if (e2 != null) e2.print(indent + "  ");
    }

    @Override
    public <T> T accept(Visitor<T> v) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'accept'");
    }
}
