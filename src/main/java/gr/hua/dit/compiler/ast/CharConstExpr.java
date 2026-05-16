package gr.hua.dit.compiler.ast;

import gr.hua.dit.compiler.visitors.Visitor;

/**
 * Represents a character literal expression
 */
public class CharConstExpr extends Expr {
    private String value;

    /**
     * Constructor
     * @param value The character stored as a String
     */
    public CharConstExpr(String value) { this.value = value; }
    public String getValue() { return value; }

    @Override
    public <T> T accept(Visitor<T> v) throws Exception {
        return v.visit(this);
    }
}
