package gr.hua.dit.compiler.ast;

public class CharConstExpr extends Expr {
    private String value;
    public CharConstExpr(String value) { this.value = value; }
}