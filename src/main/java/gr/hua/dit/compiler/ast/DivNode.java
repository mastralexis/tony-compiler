package gr.hua.dit.compiler.ast;

import gr.hua.dit.compiler.visitors.Visitor;

/**
 * Represents a division expression node in the AST
 */
public class DivNode extends NumericOpNode {
    /**
     * Constructor
     * @param e1 Left-hand expression
     * @param e2 Right-hand expression
     */
    public DivNode(Expr e1, Expr e2) {
        super(e1, e2);
    }

    /**
     * Prints the div operator and the expression below it
     * @param indent string used to format the AST visually
     */
    @Override
    public void print(String indent) {
        System.out.println(indent + "(/)");
        e1.print(indent + "  ");
        e2.print(indent + "  ");
    }

    @Override
    public <T> T accept(Visitor<T> v) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'accept'");
    }
}
