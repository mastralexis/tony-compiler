package gr.hua.dit.compiler.errors;

import gr.hua.dit.compiler.ast.ASTNode;

public class TypeException extends SemanticException {

    public TypeException(String msg) {
        super(msg);
    }

    public TypeException(String msg, int line, int column) {
        super("Type Error at line " + line + ", column " + column + ": " + msg);
    }
    
    public TypeException(String msg, ASTNode node) {
        super("Type Error at line " + node.getLine() + ", column " + node.getColumn() + ": " + msg);
    }
}
