package gr.hua.dit.compiler.ast;

public class Program extends ASTNode {
    private FuncDef mainFunction;
    public Program(FuncDef mainFunction) { this.mainFunction = mainFunction; }
}