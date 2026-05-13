package gr.hua.dit.compiler.ast;

import gr.hua.dit.compiler.errors.SemanticException;
import gr.hua.dit.compiler.symbols.SymbolTable;
import gr.hua.dit.compiler.types.ListType;
import gr.hua.dit.compiler.types.Type;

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

    @Override
    public void sem(SymbolTable tbl) throws SemanticException {
        e1.sem(tbl);
        e2.sem(tbl);

        if (!(e2.getType() instanceof ListType)) {
            throw new SemanticException("Right of # must be a list");
        }

        Type baseTypeOfList = ((ListType) e2.getType()).getBaseType();
        Type e1Type = e1.getType();

        if (e1Type == null) {
            throw new SemanticException("Cannot add a void expression to a list.", this);
        }

        if (baseTypeOfList != null && !e1.getType().equals(baseTypeOfList)) 
            throw new SemanticException("item to be added to the list must be of the same type");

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
}
