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
}
