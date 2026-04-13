package gr.hua.dit.compiler.ast;

public class ArrayAccessExpr extends Expr {
    private Expr array;
    private Expr index;
    public ArrayAccessExpr(Expr array, Expr index) {
        this.array = array;
        this.index = index;
    }

    @Override
    public void print(String indent) {
        System.out.println(indent + "[]");
        if (array != null) array.print(indent + "  ");
        if (index != null) index.print(indent + "  ");
    }
}