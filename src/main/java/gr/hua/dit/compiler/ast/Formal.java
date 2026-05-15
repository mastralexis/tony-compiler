package gr.hua.dit.compiler.ast;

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
    private List<String> variables;

    public Formal(boolean isReference, TypeNode type, List<String> variables) {
        this.isReference = isReference;
        this.type = type;
        this.variables = variables;
    }

    public Type getType() {
        return type != null ? type.getType() : null;
    }

    public List<String> getNames() {
        return variables;
    }
    
    public boolean isReference() {
        return isReference;
    }

    /**
     * Prints the parameter names and their type
     * It adds "ref(" at the beginning if they are passed by reference
     * @param indent string used to format the AST visually
     */
    @Override
    public void print(String indent) {
        String refString = isReference ? "ref(" : "";   // add ref in the string if isReference is true
        String closing = isReference ? ")" : "";
        String vars = (variables != null) ? String.join(", ", variables) : "";
        System.out.print(indent + refString + vars + closing);
        if (type != null) {
            System.out.print(" : ");
            type.print("");
        }
        System.out.println();
    }

    @Override
    public <T> T accept(Visitor<T> v) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'accept'");
    }
}
