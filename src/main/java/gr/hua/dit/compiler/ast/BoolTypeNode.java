package gr.hua.dit.compiler.ast;

import gr.hua.dit.compiler.types.BasicType;
import gr.hua.dit.compiler.visitors.Visitor;

/**
 * Represents the boolean data type
 */
public class BoolTypeNode extends TypeNode {

    public BoolTypeNode() {
        this.type = BasicType.Bool;
    }

    @Override
    public void print(String indent) {
        System.out.print(indent + "bool");
    }

    @Override
    public <T> T accept(Visitor<T> v) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'accept'");
    }
}
