package gr.hua.dit.compiler.ast;

import java.util.List;

public class Formal extends ASTNode {
    private boolean isReference;
    private Type type;
    private List<String> variables;

    public Formal(boolean isReference, Type type, List<String> variables) {
        this.isReference = isReference;
        this.type = type;
        this.variables = variables;
    }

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
}
