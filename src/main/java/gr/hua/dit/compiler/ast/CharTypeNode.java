package gr.hua.dit.compiler.ast;

import gr.hua.dit.compiler.types.BasicType;

/**
 * Represents the character data type
 */
public class CharTypeNode extends TypeNode {

    public CharTypeNode() {
        this.type = BasicType.Char;
    }

    @Override
    public void print(String indent) {
        System.out.print(indent + "char");
    }
}
