package gr.hua.dit.compiler.ast;

public class IntType extends Type {
    @Override
    public void print(String indent) {
        System.out.println(indent+"int");
    }
}
