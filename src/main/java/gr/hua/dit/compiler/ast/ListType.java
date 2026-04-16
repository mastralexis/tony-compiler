package gr.hua.dit.compiler.ast;

public class ListType extends Type {
    private Type innerType;

    public ListType(Type innerType) {
        this.innerType = innerType;
    }

    @Override
    public void print(String indent) {
        System.out.print(indent + "list[");
        if (innerType != null) innerType.print("");
        System.out.print("]");
    }
}
