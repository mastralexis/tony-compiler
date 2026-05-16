package gr.hua.dit.compiler.ast;

import gr.hua.dit.compiler.types.Type;

/**
 * A base class representing an expression node in the AST
 */
public abstract class Expr extends ASTNode {
    protected Type type;    // The type of this expression

    public Type getType() {
        return type;
    }
    public void setType(Type type) { this.type = type; }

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
