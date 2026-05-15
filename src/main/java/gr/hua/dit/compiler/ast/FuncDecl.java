package gr.hua.dit.compiler.ast;

import gr.hua.dit.compiler.errors.SemanticException;
import gr.hua.dit.compiler.symbols.SymbolTable;
import gr.hua.dit.compiler.visitors.Visitor;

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
    public FuncDecl(Header header) { 
        this.header = header; 
        if (this.header != null) this.header.setDefinition(false);
    }

    /**
     * Prints the declaration structure and then the function header
     * @param indent string used to format the AST visually
     */
    @Override
    public void print(String indent) {
        System.out.println(indent);
        if (header != null) header.print(indent + "  ");
    }

    /**
     * Semantic analysis
     * It adds the function signature in the symbol table
     * as declared but not yet defined
     * @param tbl The symbol table of the current scope
     * @throws SemanticException If a conflicting declaration already exists
     */
    @Override
    public void sem(SymbolTable tbl) throws SemanticException {
        if (header != null) { header.sem(tbl); }
    }

    @Override
    public <T> T accept(Visitor<T> v) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'accept'");
    }
}
