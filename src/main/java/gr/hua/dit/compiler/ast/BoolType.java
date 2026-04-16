package gr.hua.dit.compiler.ast;

public class BoolType extends Type {
    @Override
    public void print(String indent) {
        System.out.print(indent + "bool");
    }
}
