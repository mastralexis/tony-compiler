package gr.hua.dit.compiler.ast;

import gr.hua.dit.compiler.visitors.Visitor;

/**
 * Represents a function declaration node in the AST
 * it only specifies the function's header
 */
public class FuncDecl extends ASTNode {
    private Header header;

    /**
     * Constructor
     * @param header The signature of the function
     */
    public FuncDecl(Header header) { 
        this.header = header; 
        if (this.header != null) this.header.setDefinition(false);
    }

    public Header getHeader() { return header; }

    @Override
    public <T> T accept(Visitor<T> v) throws Exception {
        return v.visit(this);
    }
}
