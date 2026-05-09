package gr.hua.dit.compiler.ast;

import java.util.List;

import gr.hua.dit.compiler.errors.SemanticException;
import gr.hua.dit.compiler.symbols.SymbolTable;

/**
 * Represents a function definition in the AST
 * It consists of a header, optional local definitions
 * and a list of statements that represent the function body
 */
public class FuncDef extends ASTNode {
    private Header header;
    private List<ASTNode> localDefs;
    private List<Stmt> statements;

    public FuncDef(Header header, List<ASTNode> localDefs, List<Stmt> statements) {
        this.header = header;
        this.localDefs = localDefs;
        this.statements = statements;
    }

    /**
     * Prints "func" and its headers, local definitions
     * and statements to visualize the tree structure
     * @param indent string used to format the AST visually
     */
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

    @Override
    public void sem(SymbolTable tbl) throws SemanticException {

    }
}
