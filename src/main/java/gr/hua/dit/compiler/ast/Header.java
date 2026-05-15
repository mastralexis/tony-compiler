package gr.hua.dit.compiler.ast;

import java.util.ArrayList;
import java.util.List;

import gr.hua.dit.compiler.errors.SemanticException;
import gr.hua.dit.compiler.symbols.SymbolTable;
import gr.hua.dit.compiler.types.FuncType;
import gr.hua.dit.compiler.types.Type;
import gr.hua.dit.compiler.visitors.Visitor;

/**
 * Represents yje signature of a function in the AST
 * It contains the functions return type, name and formal parameters
 */
public class Header extends ASTNode {
    private TypeNode returnType;
    private String name;
    private List<Formal> formals;
    private boolean isDef;

    public Header(TypeNode returnType, String name, List<Formal> formals) {
        this.returnType = returnType;
        this.name = name;
        this.formals = formals;
    }

    public TypeNode getReturnType() { return returnType; }
    public String getName() { return name; }
    public List<Formal> getFormals() { return formals; }
    public void setDefinition(boolean isDef) { this.isDef = isDef; }

    /**
     * Semantic analysis
     * Extracts the return type, function name and parameters and is responsible for 
     * injecting this signature into the symbol table
     * @param tbl The symbol table of the current scope
     * @throws SemanticException If there are conflicting signatures or invalid types
     */
    @Override
    public void sem(SymbolTable tbl) throws SemanticException {
        Type retType = (returnType != null) ? returnType.getType() : null;

        List<Type> paramTypes = new ArrayList<>();
        List<Boolean> paramRefs = new ArrayList<>();
        if (formals != null) {
            for (Formal formal : formals) {
                if (formal.getNames() != null) {
                    for (int i = 0; i < formal.getNames().size(); i++) {
                        paramTypes.add(formal.getType());
                        boolean isRef = formal.isReference();
                        paramRefs.add(isRef);
                    }
                }
            }
        }

        FuncType funcType = new FuncType(paramTypes, retType, paramRefs);
        tbl.addFunction(name, funcType, isDef);
    }

    /**
     * Prints the function's name, return type, formals
     * @param indent string used to format the AST visually
     */
    @Override
    public void print(String indent) {
        System.out.println(indent + "Header: " + name);
        if (returnType != null) {
            returnType.print(indent + "  ");
            System.out.println();
        }
        if (formals != null && !formals.isEmpty()) {
            for (Formal formal : formals) {
                if (formal != null) formal.print(indent + "  ");
            }
        }
    }

    @Override
    public <T> T accept(Visitor<T> v) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'accept'");
    }
}
