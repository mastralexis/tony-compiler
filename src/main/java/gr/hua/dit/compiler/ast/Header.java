package gr.hua.dit.compiler.ast;

import java.util.List;

public class Header extends ASTNode {
    private Type returnType;
    private String name;
    private List<Formal> formals;

    public Header(Type returnType, String name, List<Formal> formals) {
        this.returnType = returnType;
        this.name = name;
        this.formals = formals;
    }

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
}
