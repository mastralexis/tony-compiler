package gr.hua.dit.compiler.errors;

public class LexicalException extends RuntimeException {
    public LexicalException(String message) {
        super("Lexical Error: " + message);
    }
    public LexicalException(String msg, int line, int column) {
        super("Lexical Error at line " + line + ", column " + column + ": " + msg);
    }
}
