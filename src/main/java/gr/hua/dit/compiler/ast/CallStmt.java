package gr.hua.dit.compiler.ast;

public class CallStmt extends Stmt {
    private CallExpr call;
    public CallStmt(CallExpr call) {
        this.call = call;
    }

    @Override
    public void print(String indent) {
        System.out.println(indent + "CallStmt");
        call.print(indent);
    }
}