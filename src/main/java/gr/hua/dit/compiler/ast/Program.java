package gr.hua.dit.compiler.ast;

import gr.hua.dit.compiler.visitors.Visitor;

/**
 * The root node of the AST
 * a program consists of a main function
 */
public class Program extends ASTNode {
    private FuncDef mainFunction;

    public Program(FuncDef mainFunction) {
        this.mainFunction = mainFunction;
    }

    public FuncDef getMainFunction() { return mainFunction; }

    @Override
    public <T> T accept(Visitor<T> v) throws Exception {
        return v.visit(this);
    }
}
