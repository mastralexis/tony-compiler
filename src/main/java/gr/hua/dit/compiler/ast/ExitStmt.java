package gr.hua.dit.compiler.ast;

public class ExitStmt extends Stmt {
    @Override
    public void print(String indent) {
        System.out.println(indent + "exit");
    }
}
