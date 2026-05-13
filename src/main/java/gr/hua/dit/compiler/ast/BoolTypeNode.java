package gr.hua.dit.compiler.ast;

import gr.hua.dit.compiler.types.BasicType;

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
}
