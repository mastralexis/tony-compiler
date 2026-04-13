package gr.hua.dit.compiler.ast;

public class SkipStmt extends Stmt {
    @Override
    public void print(String indent) {
        System.out.println(indent + "skip");
    }
}
