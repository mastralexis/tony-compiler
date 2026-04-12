package gr.hua.dit.compiler.ast;

import java.util.List;

public class FuncDef extends ASTNode {
    private Header header;
    private List<ASTNode> localDefs;
    private List<Stmt> statements;

    public FuncDef(Header header, List<ASTNode> localDefs, List<Stmt> statements) {
        this.header = header;
        this.localDefs = localDefs;
        this.statements = statements;
    }
}