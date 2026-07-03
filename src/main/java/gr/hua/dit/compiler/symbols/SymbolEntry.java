package gr.hua.dit.compiler.symbols;

import gr.hua.dit.compiler.types.Type;

/**
 * Concrete record that holds all compile time metadata for a single declared identifier
 */
public class SymbolEntry {
    private String name;        // the name of the id
    private Type type;          // the semantic type of the id
    private EntryKind kind;     // the entry kind classification
    private boolean isRef;      // flag to specify if the id is passed by reference
    private boolean isDefined;  // flag to check if a function is defined or declared
    private int depth;          // to chck at which depth the id was declared
    private int frameIndex;     // the stack frame array offset index where this variable's runtime value will be stored inside the JVM activation record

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
