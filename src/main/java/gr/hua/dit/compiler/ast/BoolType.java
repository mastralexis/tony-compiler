package gr.hua.dit.compiler.ast;

/**
 * Represents the boolean data type
 */
public class BoolType extends Type {
    @Override
    public void print(String indent) {
        System.out.print(indent + "bool");
    }
}
