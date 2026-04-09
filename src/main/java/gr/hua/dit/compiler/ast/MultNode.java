package gr.hua.dit.compiler.ast;

public class MultNode extends Expr {

    private Expr e1;
    private Expr e2;

    public MultNode(Expr e1, Expr e2) {
        this.e1 = e1;
        this.e2 = e2;
    }

}

