package gr.hua.dit.compiler.ast;

public class ListType extends Type {
    private Type innerType;

    public ListType(Type innerType) {
        this.innerType = innerType;
    }
}
