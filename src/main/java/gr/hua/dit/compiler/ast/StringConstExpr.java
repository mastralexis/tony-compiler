package gr.hua.dit.compiler.ast;

public class StringConstExpr extends Expr {
    private String value;
    public StringConstExpr(String value) { this.value = value; }
}