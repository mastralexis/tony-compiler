package gr.hua.dit.compiler.ast;

public class Program extends ASTNode {
    private FuncDef mainFunction;
    public Program(FuncDef mainFunction) {
        this.mainFunction = mainFunction;
    }

    @Override
    public void print(String indent) {
        System.out.println(indent + "Program");
        if (mainFunction != null) {
            mainFunction.print(indent + indent);
        }
    }
}