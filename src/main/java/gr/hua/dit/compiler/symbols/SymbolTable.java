package gr.hua.dit.compiler.symbols;

import gr.hua.dit.compiler.types.ArrayType;
import gr.hua.dit.compiler.types.BasicType;
import gr.hua.dit.compiler.types.FuncType;
import gr.hua.dit.compiler.types.Type;

import java.util.Arrays;
import java.util.Collections;
import java.util.Deque;
import java.util.LinkedList;

public class SymbolTable {

    private Deque<Scope> scopes;

    public SymbolTable() {
        scopes = new LinkedList<>();
        openScope();        // enter the initial scope
        initTonyFunctions();
    }

    /**
     * Looks up a symbol only in the current scope
     * @param sym The name of the symbol
     * @return The SymbolEntry (throws null if not found)
     */
    public SymbolEntry lookup(String sym) {
        Scope s = scopes.getFirst();
        return s.lookupEntry(sym);
    }

    /**
     * Recursively looks up a symbol starting from the most recent scope
     * and up to the global Scope
     * @param sym The name of the symbol
     * @return The SymbolEntry (can throw null)
     */
    public SymbolEntry lookupRec(String sym) {
        // first scope in the list in the most recent
        for (Scope s : scopes) {
            SymbolEntry e = s.lookupEntry(sym);
            if (e != null)
                return e;
        }
        return null;
    }

    public void addVariable(String sym, Type t) {
        Scope s = scopes.getFirst();
        s.addEntry(sym, new SymbolEntry(sym, t, EntryKind.VARIABLE));
    }

    public void addFunction(String sym, Type t) {
        Scope s = scopes.getFirst();
        s.addEntry(sym, new SymbolEntry(sym, t, EntryKind.FUNCTION));
    }

    public void addParameter(String sym, Type t, boolean isRef) {
        Scope s = scopes.getFirst();
        s.addEntry(sym, new SymbolEntry(sym, t, isRef));
    }

    public void openScope() {
        scopes.addFirst(new Scope());
    }

    public void closeScope() {
        scopes.removeFirst();
    }

    /**
     * Add Tony functions in the global state
     */
    private void initTonyFunctions() {
        Type intT = BasicType.Int;
        Type boolT = BasicType.Bool;
        Type charT = BasicType.Char;
        Type stringT = new ArrayType(BasicType.Char);

        addFunction("puti", new FuncType(Collections.singletonList(intT), null));
        addFunction("putb", new FuncType(Collections.singletonList(boolT), null));
        addFunction("putc", new FuncType(Collections.singletonList(charT), null));
        addFunction("puts", new FuncType(Collections.singletonList(stringT), null));

        addFunction("geti", new FuncType(Collections.emptyList(), intT));
        addFunction("getb", new FuncType(Collections.emptyList(), boolT));
        addFunction("getc", new FuncType(Collections.emptyList(), charT));
        addFunction("gets", new FuncType(Arrays.asList(intT, stringT), null));

        addFunction("abs", new FuncType(Collections.singletonList(intT), intT));
        addFunction("ord", new FuncType(Collections.singletonList(charT), intT));
        addFunction("chr", new FuncType(Collections.singletonList(intT), charT));

        addFunction("strlen", new FuncType(Collections.singletonList(stringT), intT));
        addFunction("strcmp", new FuncType(Arrays.asList(stringT, stringT), intT));
        addFunction("strcpy", new FuncType(Arrays.asList(stringT, stringT), null));
        addFunction("strcat", new FuncType(Arrays.asList(stringT, stringT), null));
    }

}
