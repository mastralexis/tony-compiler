package gr.hua.dit.compiler.ast;

public class VarDef extends ASTNode {

    private String varName;

    public VarDef(String varName) {
        this.varName = varName;
    }
}
