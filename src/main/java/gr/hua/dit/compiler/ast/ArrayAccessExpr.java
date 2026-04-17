package gr.hua.dit.compiler.ast;

/**
 * Represents an array access expression node
 */
public class ArrayAccessExpr extends Expr {
    private Expr array;
    private Expr index;

    /**
     * Constructor
     * @param array The expression evaluating to the target array
     * @param index The expression evaluating to the index position
     */
    public ArrayAccessExpr(Expr array, Expr index) {
        this.array = array;
        this.index = index;
    }

    /**
     * Prints the array access operator "[]" and recursively prints the array and index expressions
     * @param indent string used to format the AST visually
     */
    @Override
    public void print(String indent) {
        System.out.println(indent + "[]");
        if (array != null) array.print(indent + "  ");
        if (index != null) index.print(indent + "  ");
    }
}