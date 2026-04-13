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

    @Override
    public void print(String indent) {
        System.out.println(indent + "func");

        if (header != null) {
            header.print(indent + "  ");
        }

        if (localDefs != null && !localDefs.isEmpty()) {
            for (ASTNode node : localDefs) {
                if (node != null) node.print(indent + "  ");
            }
        }
        if (statements != null && !statements.isEmpty()) {
            for (Stmt stmt : statements) {
                if (stmt != null) {
                    stmt.print(indent + "  ");
                }
            }
        }
    }
}