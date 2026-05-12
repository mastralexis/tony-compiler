package gr.hua.dit.compiler.ast;

import gr.hua.dit.compiler.errors.SemanticException;
import gr.hua.dit.compiler.symbols.SymbolTable;

/**
 * Represents a function declaration node in the AST
 * it only specifies the function's header
 */
public class FuncDecl extends ASTNode {
    private Header header;

    /**
     * Constructor
     * @param header The signature of the function
     */
    public FuncDecl(Header header) { this.header = header; }

    /**
     * Prints the declaration structure and then the function header
     * @param indent string used to format the AST visually
     */
    @Override
    public void print(String indent) {
        System.out.println(indent);
        if (header != null) header.print(indent + "  ");
    }

    @Override
    public void sem(SymbolTable tbl) throws SemanticException {
        if (header != null) {
            header.declareFunction(tbl, false);
        }
    }
}
