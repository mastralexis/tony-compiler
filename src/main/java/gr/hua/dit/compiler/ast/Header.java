package gr.hua.dit.compiler.ast;

import java.util.ArrayList;
import java.util.List;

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
    public List<Formal> getFormals() {
        if (formals == null) {
            formals = new ArrayList<>();
        }
        return formals;
    }
    public void setDefinition(boolean isDef) { this.isDef = isDef; }

    @Override
    public <T> T accept(Visitor<T> v) throws Exception {
        return v.visit(this);
    }
}
