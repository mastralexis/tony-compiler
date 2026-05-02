package gr.hua.dit.compiler.types;

public class ListType extends Type {
    private Type baseType;

    public ListType(Type listType) {
        this.baseType = listType;
    }


    @Override
    public boolean equals(Type t) {
        if (t instanceof ListType) {
            ListType that = (ListType) t;
            return this.baseType.equals(that.baseType);
        }
        return false;
    }

    @Override
    public String toString() {
        return "list[" + baseType.toString() + "]";
    }
}
