package gr.hua.dit.compiler.ast;

import gr.hua.dit.compiler.errors.SemanticException;
import gr.hua.dit.compiler.symbols.SymbolTable;
import gr.hua.dit.compiler.types.BasicType;

/**
 * Represents a division expression node in the AST
 */
public class DivNode extends Expr{
    private Expr e1, e2;

    /**
     * Constructor
     * @param e1 Left-hand expression
     * @param e2 Right-hand expression
     */
    public DivNode(Expr e1, Expr e2) {
        this.e1 = e1;
        this.e2 = e2;
    }

    /**
     * Prints the div operator and the expression below it
     * @param indent string used to format the AST visually
     */
    @Override
    public void print(String indent) {
        System.out.println(indent + "(/)");
        e1.print(indent + "  ");
        e2.print(indent + "  ");
    }

    @Override
    public void sem(SymbolTable tbl) throws SemanticException {
        e1.typeCheck(tbl, BasicType.Int);
        e2.typeCheck(tbl, BasicType.Int);
        this.type = BasicType.Int;
    }
}
