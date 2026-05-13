package gr.hua.dit.compiler.utils;

import java.util.Map;

import gr.hua.dit.compiler.symbols.Scope;
import gr.hua.dit.compiler.symbols.SymbolEntry;
import gr.hua.dit.compiler.symbols.SymbolTable;

public class SymbolTablePrinter {

    public static void print(SymbolTable tbl) {
        int depth = tbl.getScopes().size() - 1;

        for (Scope s : tbl.getScopes()) {
            System.out.println("Scope level: " + depth);
            printScope(s, " ");
            depth--;
        }
    }

    private static void printScope(Scope scope, String indent) {
        Map<String, SymbolEntry> locals = scope.getLocals();
        
        if (locals == null || locals.isEmpty()) {
            System.out.println(indent + "(empty)");
            return;
        }

        for (Map.Entry<String, SymbolEntry> mapEntry : locals.entrySet()) {
            String name = mapEntry.getKey();
            SymbolEntry entry = mapEntry.getValue();
            System.out.printf("%s  %-15s -> %s\n", indent, name, entry.toString());
        }
    }
}
