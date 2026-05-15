package gr.hua.dit.compiler.ast;

import gr.hua.dit.compiler.errors.SemanticException;
import gr.hua.dit.compiler.symbols.SymbolTable;
import gr.hua.dit.compiler.types.BasicType;
import gr.hua.dit.compiler.visitors.Visitor;

/**
 * Represents a unary minus expression
 */
public class UnaryMinusNode extends Expr {
    private Expr e;

    /**
     * Constructor
     * @param e The expression
     */
    public UnaryMinusNode(Expr e) {
        this.e = e;
    }

    /**
     * Prints "-" and and the operand
     * @param indent string used to format the AST visually
     */
    @Override
    public void print(String indent) {
        System.out.println(indent + "(-)");
        if (e != null) e.print(indent + "  ");
    }

    @Override
    public void sem(SymbolTable tbl) throws SemanticException {
        e.typeCheck(tbl, BasicType.Int);
        this.type = BasicType.Int;
    }

    @Override
    public <T> T accept(Visitor<T> v) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'accept'");
    }
}
