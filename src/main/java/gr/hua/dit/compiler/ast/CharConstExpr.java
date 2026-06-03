package gr.hua.dit.compiler.ast;

import gr.hua.dit.compiler.visitors.Visitor;

/**
 * Represents a character literal expression
 */
public class CharConstExpr extends Expr {
    private char value;

    /**
     * Constructor
     * @param value The character stored as a String
     */
    public CharConstExpr(char value) { this.value = value; }
    public char getValue() { return value; }

    @Override
    public <T> T accept(Visitor<T> v) throws Exception {
        return v.visit(this);
    }
}
