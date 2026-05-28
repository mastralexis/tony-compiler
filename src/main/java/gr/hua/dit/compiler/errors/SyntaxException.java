package gr.hua.dit.compiler.errors;

public class SyntaxException extends Exception {
    public SyntaxException(String msg) {
        super("Syntax Error: " + msg);
    }

    public SyntaxException(String msg, int line, int column) {
        super("Syntax Error at line " + line + ", column " + column + ": " + msg);
    }
}
