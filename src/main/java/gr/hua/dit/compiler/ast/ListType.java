package gr.hua.dit.compiler.ast;

public class ListType extends Type {
    private Type innerType;

    public ListType(Type innerType) {
        this.innerType = innerType;
    }

    @Override
    public void print(String indent) {
        System.out.println(indent + "list of");
        if (innerType != null) innerType.print(indent + "  ");
    }
}
