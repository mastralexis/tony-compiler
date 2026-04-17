package gr.hua.dit.compiler.ast;

/**
 * The root node of the AST
 * a program consists of a main function
 */
public class Program extends ASTNode {
    private FuncDef mainFunction;

    public Program(FuncDef mainFunction) {
        this.mainFunction = mainFunction;
    }

    /**
     * Prints program and the main function
     * @param indent string used to format the AST visually
     */
    @Override
    public void print(String indent) {
        System.out.println(indent + "Program");
        if (mainFunction != null) {
            mainFunction.print(indent + "  ");
        }
    }
}