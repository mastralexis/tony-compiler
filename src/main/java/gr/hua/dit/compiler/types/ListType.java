package gr.hua.dit.compiler.types;

public class ListType extends Type {
    private Type baseType;

    public ListType(Type listType) {
        this.baseType = listType;
    }

    public Type getBaseType() {
        return baseType;
    }

    @Override
    public boolean equals(Type t) {
        if (t instanceof ListType) {
            ListType that = (ListType) t;
            if (this.baseType == null || that.baseType == null) return true;
            return this.baseType.equals(that.baseType);
        }
        return false;
    }

    @Override
    public String toString() {
        return "list[" + (baseType != null ? baseType.toString() : "null") + "]";
    }
}
