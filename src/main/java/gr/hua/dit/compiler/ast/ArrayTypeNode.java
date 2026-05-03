package gr.hua.dit.compiler.ast;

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
    }

    /**
     * Prints the inner type followed by "[]" to denote it is an array type
     * @param indent string used to format the AST visually
     */
    @Override
    public void print(String indent) {
        if (innerType != null) innerType.print(indent);
        System.out.print("[]");
    }
}
