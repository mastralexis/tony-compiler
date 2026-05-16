package gr.hua.dit.compiler.ast;

import gr.hua.dit.compiler.visitors.Visitor;

/**
 * Represents an integer literal in the AST
 */
public class IntConstExpr extends Expr {
    private Integer value;

    /**
     * Constructor
     * @param value The integer value of the constant
     */
    public IntConstExpr(Integer value) {
        this.value = value;
    }

    public Integer getValue() {
        return value;
    }

    @Override
    public <T> T accept(Visitor<T> v) throws Exception {
        return v.visit(this);
    }
}
