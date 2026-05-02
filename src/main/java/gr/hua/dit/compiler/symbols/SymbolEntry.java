package gr.hua.dit.compiler.symbols;

import gr.hua.dit.compiler.types.Type;

public class SymbolEntry {
    private String name;
    private Type type;
    private EntryKind kind;
    private boolean isRef;

    public SymbolEntry(String name, Type type, EntryKind kind) {
        this.name = name;
        this.type = type;
        this.kind = kind;
        this.isRef = false;
    }

    public SymbolEntry(String name, Type type, boolean isRef) {
        this.name = name;
        this.type = type;
        this.kind = EntryKind.PARAMETER;
        this.isRef = isRef;
    }

    public boolean isRef() {
        return isRef;
    }

    public EntryKind getKind() {
        return kind;
    }

    public Type getType() {
        return type;
    }

    public String getName() {
        return name;
    }
}
