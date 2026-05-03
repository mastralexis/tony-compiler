package gr.hua.dit.compiler.ast;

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
    }

    /**
     * Prints the list identifier "[]"
     * @param indent string used to format the AST visually
     */
    @Override
    public void print(String indent) {
        System.out.print(indent + "list[");
        if (innerType != null) innerType.print("");
        System.out.print("]");
    }
}
