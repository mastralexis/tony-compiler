package gr.hua.dit.compiler.ast;

import java.util.List;

public class IfStmt extends Stmt {

    private Expr c;
    private List<Stmt> thenStmt;
    private Object elseStmt;

    public IfStmt(Expr c, List<Stmt> thenStmt, Object elseStmt) {
        this.c = c;
        this.thenStmt = thenStmt;
        this.elseStmt = elseStmt;
    }

    @Override
    public void print(String indent) {
        System.out.println(indent + "if");
        if (c != null) c.print(indent + "  ");
        if (thenStmt != null && !thenStmt.isEmpty())
            for (Stmt stmt : thenStmt) stmt.print(indent + "  ");
        if (elseStmt != null) {
            System.out.println(indent + "else");
            if (elseStmt instanceof ASTNode) {
                ((ASTNode) elseStmt).print(indent + "  ");
            }
            else if (elseStmt instanceof List) {
                for (Object o: (List<?>) elseStmt) {
                    ((ASTNode) o).print(indent + "  ");
                }
            }
        }
    }
}