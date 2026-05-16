package gr.hua.dit.compiler.ast;

import gr.hua.dit.compiler.visitors.Visitor;

/**
 * Represents a "nil" expression
 */
public class NilExpr extends Expr {
    @Override
    public <T> T accept(Visitor<T> v) throws Exception {
        return v.visit(this);
    }

}
