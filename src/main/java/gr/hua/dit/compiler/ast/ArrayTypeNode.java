package gr.hua.dit.compiler.ast;

import gr.hua.dit.compiler.types.ArrayType;
import gr.hua.dit.compiler.visitors.Visitor;

/**
 * Represents an array data type
 */
public class ArrayTypeNode extends TypeNode {
    private TypeNode innerType;

    /**
     * Constructor
     * @param innerType The data type of the elements contained within the array
     */
    public ArrayTypeNode(TypeNode innerType) {
        this.innerType = innerType;
        this.type = new ArrayType(innerType.getType());
    }

    public TypeNode getInnerType() { return innerType; }

    @Override
    public <T> T accept(Visitor<T> v) throws Exception {
        return v.visit(this);
    }
}
