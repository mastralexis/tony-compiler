package gr.hua.dit.compiler.ast;

import gr.hua.dit.compiler.types.BasicType;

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
}
