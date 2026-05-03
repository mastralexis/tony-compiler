package gr.hua.dit.compiler.ast;

import java.util.List;

/**
 * Represents yje signature of a function in the AST
 * It contains the functions return type, name and formal parameters
 */
public class Header extends ASTNode {
    private TypeNode returnType;
    private String name;
    private List<Formal> formals;

    public Header(TypeNode returnType, String name, List<Formal> formals) {
        this.returnType = returnType;
        this.name = name;
        this.formals = formals;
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
}
