package gr.hua.dit.compiler.ast;

public class ArrayType extends Type {
    private Type innerType;

    public ArrayType(Type innerType) {
        this.innerType = innerType;
    }

    @Override
    public void print(String indent) {
        System.out.println(indent + "array of");
        if (innerType != null) innerType.print(indent + "  ");
    }
}
