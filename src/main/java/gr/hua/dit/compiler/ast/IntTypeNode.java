package gr.hua.dit.compiler.ast;

import gr.hua.dit.compiler.types.BasicType;
import gr.hua.dit.compiler.visitors.Visitor;

/**
 * Represents the integer data type
 */
public class IntTypeNode extends TypeNode {

    public IntTypeNode() {
        this.type = BasicType.Int;
    }

    @Override
    public void print(String indent) {
        System.out.print(indent + "int");
    }

    @Override
    public <T> T accept(Visitor<T> v) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'accept'");
    }
}
