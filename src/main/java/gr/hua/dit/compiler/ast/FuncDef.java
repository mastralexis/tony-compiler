package gr.hua.dit.compiler.ast;

import java.util.ArrayList;
import java.util.List;

import gr.hua.dit.compiler.symbols.Scope;
import gr.hua.dit.compiler.visitors.Visitor;

/**
 * Represents a function definition in the AST
 * It contains the function signature, local definitions inside the function
 * and a list of statements that represent the function body
 * and holds the local Scope of variables that exist inside the function
 */
public class FuncDef extends ASTNode {

    private Header header;
    private List<ASTNode> localDefs;
    private List<Stmt> statements;
    private Scope localScope;

    public FuncDef(Header header, List<ASTNode> localDefs, List<Stmt> statements) {
        this.header = header;
        this.localDefs = localDefs;
        this.statements = statements;
    }

    public List<ASTNode> getLocalDefs() {
        if (localDefs == null) {
            localDefs = new ArrayList<>();
        }
        return localDefs;
    }

    public List<Stmt> getStatements() {
        if (statements == null) {
            statements = new ArrayList<>();
        }
        return statements;
    }

    public Header getHeader() { return header; }
    public void setLocalScope(Scope s) { this.localScope = s; }
    public Scope getLocalScope() { return localScope; }

    @Override
    public <T> T accept(Visitor<T> v) throws Exception {
        return v.visit(this);
    }
}
