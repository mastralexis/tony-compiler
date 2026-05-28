package gr.hua.dit.compiler.ast;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import gr.hua.dit.compiler.visitors.Visitor;

/**
 * Represents the signature of a function in the AST
 * It contains the functions return type, name and formal parameters
 */
public class Header extends ASTNode {
    private Optional<TypeNode> returnType;
    private String name;
    private List<Formal> formals;

    public Header(TypeNode returnType, String name, List<Formal> formals) {
        this.returnType = Optional.ofNullable(returnType);
        this.name = name;
        this.formals = (formals != null) ? formals : Collections.emptyList();
    }

    public Optional<TypeNode> getReturnType() { return returnType; }
    public String getName() { return name; }
    public List<Formal> getFormals() { return formals; }

    @Override
    public <T> T accept(Visitor<T> v) throws Exception {
        return v.visit(this);
    }
}
