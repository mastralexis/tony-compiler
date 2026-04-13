package gr.hua.dit.compiler.ast;

public class IdExpr extends Expr {
    private String name;
    public IdExpr(String name) { this.name = name; }

    @Override
    public void print(String indent) {
        System.out.println(indent + "id(" + name + ")");
    }
}