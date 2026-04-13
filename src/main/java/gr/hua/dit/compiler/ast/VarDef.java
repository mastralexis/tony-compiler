package gr.hua.dit.compiler.ast;

import java.util.List;

public class VarDef extends ASTNode {
    private Type type;
    private List<String> varNames;

    public VarDef(Type type, List<String> varNames) {
        this.type = type;
        this.varNames = varNames;
    }

    @Override
    public void print(String indent) {
        System.out.print(indent + "var: ");
        if (varNames != null) {
            System.out.println(String.join(", ", varNames));
        } else {
            System.out.println();
        }
        if (type != null) type.print(indent + "  ");
    }
}
