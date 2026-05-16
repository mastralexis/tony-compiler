package gr.hua.dit.compiler.ast;

import java.util.ArrayList;
import java.util.List;

import gr.hua.dit.compiler.types.Type;
import gr.hua.dit.compiler.visitors.Visitor;

/**
 * Represents a formal parameter definition in a function header
 * A formal parameter can have one or more variables of the same type
 * and it can be passed by reference
 */
public class Formal extends ASTNode {

    private boolean isReference;
    private TypeNode type;
    private List<String> variableNames;

    public Formal(boolean isReference, TypeNode type, List<String> variables) {
        this.isReference = isReference;
        this.type = type;
        this.variableNames = variables;
    }

    public Type getType() {
        return type != null ? type.getType() : null;
    }

    public TypeNode getTypeNode() {
        return type;
    }
    public List<String> getVariableNames() {
        if (variableNames== null) {
            variableNames = new ArrayList<>();
        }
        return variableNames;
    }

    public boolean isReference() {
        return isReference;
    }

    @Override
    public <T> T accept(Visitor<T> v) throws Exception {
        return v.visit(this);
    }
}
