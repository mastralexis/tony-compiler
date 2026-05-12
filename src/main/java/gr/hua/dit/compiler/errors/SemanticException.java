package gr.hua.dit.compiler.errors;

import gr.hua.dit.compiler.ast.ASTNode;

public class SemanticException extends Exception {

    public SemanticException(String msg) {
        super(msg);
    }

    public SemanticException(String msg, int line, int column) {
        super("Semantic Error at line " + line + ", column " + column + ": " + msg);
    }
    
    public SemanticException(String msg, ASTNode node) {
        super("Semantic Error at line " + node.getLine() + ", column " + node.getColumn() + ": " + msg);
    }

}
