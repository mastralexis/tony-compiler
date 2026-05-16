package gr.hua.dit.compiler.ast;

import gr.hua.dit.compiler.visitors.Visitor;

/**
 * Represents a string literal expression node in the AST
 */
public class StringConstExpr extends Expr {
    private String value;

    /**
     * Constructor
     * @param value The literal string value of the constant
     */
    public StringConstExpr(String value) { this.value = value; }

    public String getValue() { return value; }

    @Override
    public boolean isStringConstant() {
        return true;
    }

    @Override
    public <T> T accept(Visitor<T> v) throws Exception {
        return v.visit(this);
    }
}
