package gr.hua.dit.compiler.ast;

public class FuncDecl extends ASTNode {
    private Header header;
    public FuncDecl(Header header) { this.header = header; }
}