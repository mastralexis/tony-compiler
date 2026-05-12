package gr.hua.dit.compiler.ast;

/**
 * A base class representing a statement node in the AST
 */
public abstract class Stmt extends ASTNode {
    /**
     * Checks if this statement guarentees that the fuction will return
     */
    public boolean guaranteesReturn() {
        return false;
    }
}
