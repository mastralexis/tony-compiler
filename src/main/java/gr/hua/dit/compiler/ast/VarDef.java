package gr.hua.dit.compiler.ast;

import java.util.List;

import gr.hua.dit.compiler.errors.SemanticException;
import gr.hua.dit.compiler.symbols.SymbolTable;
import gr.hua.dit.compiler.types.Type;
import gr.hua.dit.compiler.visitors.Visitor;

/**
 * Represents a variable definition node in the AST
 * A definition can have one or more variables of the same type
 */
public class VarDef extends ASTNode {
    private TypeNode type;
    private List<String> varNames;

    public VarDef(TypeNode type, List<String> varNames) {
        this.type = type;
        this.varNames = varNames;
    }

    /**
     * Prints the variable name with their declared type
     * @param indent string used to format the AST visually
     */
    @Override
    public void print(String indent) {
        System.out.print(indent + "var: ");
        if (varNames != null) {
            System.out.print(String.join(", ", varNames));
        } 
        if (type != null) {
            System.out.print(" : ");
            type.print("");
        }
        System.out.println();   // just new line
    }

    /**
     * Semantic analysis
     * Adds the new variables into the current scope of the symbol table
     * @param tbl The symbol table of the current scope
     * @throws SemanticException If a variable name is already declared in the current scope
     */
    @Override
    public void sem(SymbolTable tbl) throws SemanticException {
        Type foundType = type.getType();
        if (varNames != null) {
            for (String name : varNames) {
                tbl.addVariable(name, foundType);
            }
        }
    }

    @Override
    public <T> T accept(Visitor<T> v) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'accept'");
    }
}
