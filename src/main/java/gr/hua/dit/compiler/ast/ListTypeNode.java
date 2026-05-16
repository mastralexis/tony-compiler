package gr.hua.dit.compiler.ast;

import gr.hua.dit.compiler.types.ListType;
import gr.hua.dit.compiler.visitors.Visitor;

/**
 * Represents a list data type
 */
public class ListTypeNode extends TypeNode {
    private TypeNode innerType;

    /**
     * Constructor
     * @param innerType The data type of the elements in the lists
     */
    public ListTypeNode(TypeNode innerType) {
        this.innerType = innerType;
        this.type = new ListType(innerType.getType());
    }

    public TypeNode getInnerType() { return innerType; }

    @Override
    public <T> T accept(Visitor<T> v) throws Exception {
        return v.visit(this);
    }
}
