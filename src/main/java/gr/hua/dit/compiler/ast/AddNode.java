package gr.hua.dit.compiler.ast;

import gr.hua.dit.compiler.visitors.Visitor;

public class AddNode extends NumericOpNode {
    public AddNode(Expr e1, Expr e2) {
        super(e1, e2);
    }

    @Override
    public <T> T accept(Visitor<T> v) throws Exception {
        return v.visit(this);
    }
}
