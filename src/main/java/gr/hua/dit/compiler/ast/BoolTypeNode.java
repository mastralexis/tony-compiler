package gr.hua.dit.compiler.ast;

/**
 * Represents the boolean data type
 */
public class BoolTypeNode extends TypeNode {
    @Override
    public void print(String indent) {
        System.out.print(indent + "bool");
    }
}
