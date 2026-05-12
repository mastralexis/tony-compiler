package gr.hua.dit.compiler.ast;

import gr.hua.dit.compiler.errors.SemanticException;
import gr.hua.dit.compiler.symbols.*;
import gr.hua.dit.compiler.types.Type;

/**
 * A base class representing an expression node in the AST
 */
public abstract class Expr extends ASTNode {
    protected Type type;    // The type if this expression

    public Type getType() {
        return type;
    }

    /**
     * Checks if this expr evaluates to the expected type
     * @param tbl The symbol table of the current scope 
     * @param expectedType The type this expression must evaulate to
     * @throws SemanticException if the evaluated type doesnt much the expected type
     */
    public void typeCheck(SymbolTable tbl, Type expectedType) throws SemanticException {
        this.sem(tbl);  
        if (!this.getType().equals(expectedType)) {
            throw new SemanticException("Different types: Expected " + expectedType + " and got " + this.getType());
        }
    }

    /**
     * To check if this expr is LValue
     * @return false because expressions are RValues
     */
    public boolean isLValue() {
        return false;
    }

    /**
     * To check if this expr evaluates to a string constant
     * @return false
     */
    public boolean isStringConstant() {
        return false;
    }
}
