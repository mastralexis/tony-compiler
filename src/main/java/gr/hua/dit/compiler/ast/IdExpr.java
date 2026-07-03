package gr.hua.dit.compiler.ast;

import gr.hua.dit.compiler.visitors.Visitor;

/**
 * Represents an identifier expression node in the AST
 */
public class IdExpr extends Expr {
    private String name;

    /**
     * Constructor
     * @param name The String representation of the identifier
     */
    public IdExpr(String name) { this.name = name; }

    public String getName() { return name; }

    /**
     * Id expressions are LValues
     */
    @Override public boolean isLValue() { return true; }

    @Override
    public <T> T accept(Visitor<T> v) throws Exception {
        return v.visit(this);
    }
}
