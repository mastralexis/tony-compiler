package gr.hua.dit.compiler.ast;

import gr.hua.dit.compiler.errors.SemanticException;
import gr.hua.dit.compiler.symbols.SymbolTable;
import gr.hua.dit.compiler.types.ListType;
import gr.hua.dit.compiler.types.Type;
import gr.hua.dit.compiler.visitors.Visitor;

/**
 * Represents a list construction expression
 */
public class ConsExpr extends Expr {
    private Expr e1, e2;

    /**
     * Constructor
     * @param e1 The element to be prepended
     * @param e2 The list to add the element
     */
    public ConsExpr(Expr e1, Expr e2) {
        this.e1 = e1;
        this.e2 = e2;
    }

    /**
     * Semantic analysis
     * Verifies that the right operand is a list of a specific type (or nil),
     * and that the left operand (head) matches the base type of the right operand (tail)
     * @param tbl The symbol table of the current scope
     * @throws SemanticException If the right operand is not a list, or if the head and tail types do not match
     */
    @Override
    public void sem(SymbolTable tbl) throws SemanticException {
        e1.sem(tbl);
        e2.sem(tbl);

        if (!(e2.getType() instanceof ListType)) {
            throw new SemanticException("Right of # must be a list", this);
        }

        Type baseTypeOfList = ((ListType) e2.getType()).getBaseType();
        Type e1Type = e1.getType();

        if (e1Type == null) {
            throw new SemanticException("Cannot add a void expression to a list.", this);
        }

        if (baseTypeOfList != null && !e1.getType().equals(baseTypeOfList)) 
            throw new SemanticException("item to be added to the list must be of the same type", this);

        this.type = new ListType(e1Type);
    }

    /**
     * Prints the cons operator "#", the element and the list
     * @param indent string used to format the AST visually
     */
    @Override
    public void print(String indent) {
        System.out.println(indent + "(#)");
        e1.print(indent + "  ");
        e2.print(indent + "  ");
    }

    @Override
    public <T> T accept(Visitor<T> v) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'accept'");
    }
}
