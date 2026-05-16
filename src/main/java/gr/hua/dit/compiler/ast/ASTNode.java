package gr.hua.dit.compiler.ast;

import gr.hua.dit.compiler.errors.SemanticException;
import gr.hua.dit.compiler.symbols.*;
import gr.hua.dit.compiler.visitors.Visitor;

/**
 * The base class for all nodes in the Abstract Syntax Tree
 * It also stores the line and column of the node
 */
public abstract class ASTNode {
    private int line = -1;
    private int column = -1;

    public int getLine() { return line; }
    public int getColumn() { return column; }
    public void setPos(int line, int column) { this.line = line; this.column = column; }

    /**
     * Accepts a visitor for tree traversal
     * @param v The visitor
     * @return The visitor result
     */
    public abstract <T> T accept(Visitor<T> v) throws Exception;
}
