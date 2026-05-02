package gr.hua.dit.compiler.types;

public class ArrayType extends Type {

    private Type baseType;

    public ArrayType(Type baseType) {
        this.baseType = baseType;
    }

    public Type getBaseType() {
        return baseType;
    }

    @Override
    public boolean equals(Type t) {
        if (t instanceof ArrayType) {
            ArrayType that = (ArrayType) t;
            return this.baseType.equals(that.baseType);
        }
        return false;
    }

    @Override
    public String toString() {
        return baseType.toString() + "[]";
    }
}
