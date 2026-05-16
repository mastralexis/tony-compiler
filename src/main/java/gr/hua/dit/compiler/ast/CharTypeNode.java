package gr.hua.dit.compiler.ast;

import gr.hua.dit.compiler.types.BasicType;
import gr.hua.dit.compiler.visitors.Visitor;

/**
 * Represents the character data type
 */
public class CharTypeNode extends TypeNode {

    public CharTypeNode() {
        this.type = BasicType.Char;
    }

    @Override
    public <T> T accept(Visitor<T> v) throws Exception {
        return v.visit(this);
    }
}
