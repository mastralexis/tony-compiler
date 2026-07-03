package gr.hua.dit.compiler.symbols;

import gr.hua.dit.compiler.errors.SemanticException;
import gr.hua.dit.compiler.types.ArrayType;
import gr.hua.dit.compiler.types.BasicType;
import gr.hua.dit.compiler.types.FuncType;
import gr.hua.dit.compiler.types.Type;

import java.util.Arrays;
import java.util.Collections;
import java.util.Deque;
import java.util.LinkedList;

/**
 * For tracking variables, parementers and functions as the compiler
 * moves up and down the nested lexical scopes of the program
 */
public class SymbolTable {

    private Deque<Scope> scopes;            // queue of lexical scopes
    private boolean printSymbols = false;   // toggle printing of scopes

    public SymbolTable() {
        scopes = new LinkedList<>();
        openScope();        // enter the initial scope
        initTonyFunctions();
    }

    public Deque<Scope> getScopes() { return scopes; } // SymbolTablePrinterSymbolTablePrinter

    /**
     * Gets scope being in the top of the stack without removing it
     */
    public Scope getScope() { return scopes.peek(); }

    /**
     * Pushes an already defined scope attached to the FuncDef to the stack
     */
    public void pushScope(Scope s)  { scopes.push(s); }

    public boolean isPrintSymbols() { return printSymbols; }
    public void setPrintSymbols(boolean printSymbols) { this.printSymbols = printSymbols; }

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
            if (e != null) return e;
        }
        return null;
    }

    /**
     * Insets a new SymbolEntry of kind VARIABLE directly into the current topmost scope
     */
    public void addVariable(String sym, Type t) throws SemanticException {
        Scope s = scopes.getFirst();
        if (s.lookupEntry(sym) != null) 
            throw new SemanticException("Variable (" + sym + ") already declared in this scope");
        s.addEntry(sym, new SymbolEntry(sym, t, EntryKind.VARIABLE));
    }

    /**
     * Registers a function's type signature in the current scope
     */
    public void addFunction(String sym, Type t, boolean isDefinition) throws SemanticException {
        Scope s = scopes.getFirst();
        SymbolEntry existing = s.lookupEntry(sym);
        if (existing != null) {
            if (existing.getKind() != EntryKind.FUNCTION) {
                throw new SemanticException("Symbol (" + sym + ") already declared as a non-function");
            }
            if (!existing.getType().equals(t)) {
                throw new SemanticException("Function (" + sym + ") signature does not match its previous declaration");
            }
            if (existing.isDefined() && isDefinition) {
                throw new SemanticException("Function (" + sym + ") is already defined");
            }
            if (isDefinition) {
                existing.setDefined(true);
            }
            return;
        }
        SymbolEntry newEntry = new SymbolEntry(sym, t, EntryKind.FUNCTION);
        newEntry.setDefined(isDefinition);
        s.addEntry(sym, newEntry);
    }

    /**
     * Inserts a new SymbolEntry of kind PARAMETER into the active scope,
     * explicitly tracking whether the parameter was declared with the ref keyword
     */
    public void addParameter(String sym, Type t, boolean isRef) throws SemanticException {
        Scope s = scopes.getFirst();
        if (s.lookupEntry(sym) != null) 
            throw new SemanticException("Parameter (" + sym + ") already declared in this function.");
        s.addEntry(sym, new SymbolEntry(sym, t, isRef));
    }

    /**
     * Instantiates a new Scope and pushes it into the scopes
     */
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

        try {
            addFunction("puti", new FuncType(Collections.singletonList(intT), null), true);
            addFunction("putb", new FuncType(Collections.singletonList(boolT), null), true);
            addFunction("putc", new FuncType(Collections.singletonList(charT), null), true);
            addFunction("puts", new FuncType(Collections.singletonList(stringT), null), true);
            addFunction("geti", new FuncType(Collections.emptyList(), intT), true);
            addFunction("getb", new FuncType(Collections.emptyList(), boolT), true);
            addFunction("getc", new FuncType(Collections.emptyList(), charT), true);
            addFunction("gets", new FuncType(Arrays.asList(intT, stringT), null), true);
            addFunction("abs", new FuncType(Collections.singletonList(intT), intT), true);
            addFunction("ord", new FuncType(Collections.singletonList(charT), intT), true);
            addFunction("chr", new FuncType(Collections.singletonList(intT), charT), true);
            addFunction("strlen", new FuncType(Collections.singletonList(stringT), intT), true);
            addFunction("strcmp", new FuncType(Arrays.asList(stringT, stringT), intT), true);
            addFunction("strcpy", new FuncType(Arrays.asList(stringT, stringT), null), true);
            addFunction("strcat", new FuncType(Arrays.asList(stringT, stringT), null), true);
        } catch (SemanticException e) {
            System.err.println("Fatal error initializing Tony standard library: " + e.getMessage());
            System.exit(1);
        }
    }

    /**
     * Check if functions were declared but not defined
     */
    public void checkUnresolvedFuntions() throws SemanticException {
        Scope currentScope = scopes.getFirst();
        for (SymbolEntry entry : currentScope.getLocals().values()) {
            if (entry.getKind() == EntryKind.FUNCTION && !entry.isDefined()) {
                throw new SemanticException("Function (" + entry.getName() + ") was declared but never defined.");
            }
        }
    }

}
