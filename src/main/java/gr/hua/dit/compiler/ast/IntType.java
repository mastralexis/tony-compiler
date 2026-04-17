package gr.hua.dit.compiler.ast;

/**
 * Represents the integer data type
 */
public class IntType extends Type {
    @Override
    public void print(String indent) {
        System.out.print(indent+"int");
    }
}
