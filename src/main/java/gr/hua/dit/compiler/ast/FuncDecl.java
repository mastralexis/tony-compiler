package gr.hua.dit.compiler.ast;

public class FuncDecl extends ASTNode {
    private Header header;
    public FuncDecl(Header header) { this.header = header; }

    @Override
    public void print(String indent) {
        System.out.println(indent);
        if (header != null) header.print(indent + "  ");
    }
}