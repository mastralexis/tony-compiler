package gr.hua.dit.compiler.ast;

import gr.hua.dit.compiler.types.Type;

/**
 * A base class representing a data type node in the AST.
 */
public abstract class TypeNode extends ASTNode {
    protected Type type;
    public Type getType() { return type; }
}
