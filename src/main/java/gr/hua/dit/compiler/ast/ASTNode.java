package gr.hua.dit.compiler.ast;

import gr.hua.dit.compiler.errors.SemanticException;
import gr.hua.dit.compiler.symbols.*;
import gr.hua.dit.compiler.visitors.Visitor;

/**
 * The base class for all nodes in the Abstract Syntax Tree
 * It also stores the line and column of the node
 */
public abstract class ASTNode {
    protected int line = -1;
    protected int column = -1;

    public int getLine() { return line; }
    public int getColumn() { return column; }
    public void setPos(int line, int column) { this.line = line; this.column = column; }

    /**
     * Accepts a visitor for tree traversal
     * @param v The visitor
     * @return The visitor result
     */
    public abstract <T> T accept(Visitor<T> v);
    
    /**
     * Print the node to the standard output
     * @param indent string used to format the AST visually
     */
    public abstract void print(String indent);

    /**
     * Do semantic analysis on this node
     * @param tbl The symbol table of the nodes scope
     * @throws SemanticException if a semantic rule is violated
     */
    public void sem(SymbolTable tbl) throws SemanticException {}
}
