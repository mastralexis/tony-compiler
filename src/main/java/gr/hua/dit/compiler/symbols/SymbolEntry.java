package gr.hua.dit.compiler.symbols;

import gr.hua.dit.compiler.types.Type;

public class SymbolEntry {
    private String name;
    private Type type;
    private EntryKind kind;
    private boolean isRef;
    private boolean isDefined;
    private int depth;
    private int frameIndex;

    public SymbolEntry(String name, Type type, EntryKind kind) {
        this.name = name;
        this.type = type;
        this.kind = kind;
        this.isRef = false;
        this.isDefined = false;
    }

    public SymbolEntry(String name, Type type, boolean isRef) {
        this.name = name;
        this.type = type;
        this.kind = EntryKind.PARAMETER;
        this.isRef = isRef;
        this.isDefined = false;
    }

    public boolean isRef() { return isRef; }
    public EntryKind getKind() { return kind; }
    public Type getType() { return type; }
    public String getName() { return name; }
    public boolean isDefined() { return isDefined; }
    public void setDefined(boolean defined) { this.isDefined = defined; }
    public int getDepth() { return depth; }
    public void setDepth(int depth) { this.depth = depth; }
    public int getFrameIndex() { return frameIndex; }
    public void setFrameIndex(int frameIndex) { this.frameIndex = frameIndex; }

    @Override
    public String toString() {
        String ref = isRef ? "[ref]" : "";
        return String.format("[%-9s] : %s%s", kind, type != null ? type : "void", ref);
    }
}
