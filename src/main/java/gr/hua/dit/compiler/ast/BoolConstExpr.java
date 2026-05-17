package gr.hua.dit.compiler.ast;

import gr.hua.dit.compiler.visitors.Visitor;

/**
 * Represents a boolean literal
 */
public class BoolConstExpr extends Expr {
    private boolean value;

    public BoolConstExpr(boolean value) { this.value = value; }
    public boolean getValue() { return value; }

    @Override
    public <T> T accept(Visitor<T> v) throws Exception {
        return v.visit(this);
    }
}
