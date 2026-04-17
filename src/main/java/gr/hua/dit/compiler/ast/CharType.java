package gr.hua.dit.compiler.ast;

/**
 * Represents the character data type
 */
public class CharType extends Type {
    @Override
    public void print(String indent) {
        System.out.print(indent + "char");
    }
}
