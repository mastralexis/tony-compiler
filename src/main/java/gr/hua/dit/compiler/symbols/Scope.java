package gr.hua.dit.compiler.symbols;

import java.util.HashMap;
import java.util.Map;

/**
 * Represents a level of the lexical scope
 */
public class Scope {
    private Map<String, SymbolEntry> locals;

    public Scope() {
        locals = new HashMap<String,SymbolEntry>();
    }

    public SymbolEntry lookupEntry(String sym) {
        return locals.get(sym);
    }

    public void addEntry(String sym, SymbolEntry entry) {
        locals.put(sym, entry);
    }

    public Map<String, SymbolEntry> getLocals() {
        return locals;
    }
}
