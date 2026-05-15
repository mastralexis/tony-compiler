package gr.hua.dit.compiler.ast;

import java.util.ArrayList;
import java.util.List;

import gr.hua.dit.compiler.errors.SemanticException;
import gr.hua.dit.compiler.symbols.EntryKind;
import gr.hua.dit.compiler.symbols.SymbolEntry;
import gr.hua.dit.compiler.symbols.SymbolTable;
import gr.hua.dit.compiler.types.FuncType;
import gr.hua.dit.compiler.types.Type;
import gr.hua.dit.compiler.visitors.Visitor;

/**
 * Represents a function call used as an expression node in the AST
 * This evaluates to a value that can be assigned or used in further operations
 */
public class CallExpr extends Expr {
    private String id;
    private List<Expr> args;

    /**
     * Constructor
     * @param id The name of the function
     * @param args A list of arguments passed to the function
     */
    public CallExpr(String id, List<Expr> args) {
        this.id = id;
        this.args = args;
    }

    
    /**
     * Validates the function call by checking if the function is declared
     * and ensures that the parameters
     * provided arguments match the function's signature
     * @param tbl The symbol table to look up the function and argument types
     * @throws SemanticException If the function is undeclared or if there is a mismatch in arguments.
     */
    public void validateCall(SymbolTable tbl) throws SemanticException {
        SymbolEntry entry = tbl.lookupRec(id);
        
        if (entry == null || entry.getKind() != EntryKind.FUNCTION) {
            throw new SemanticException("Undeclared function: " + id, this);
        }

        FuncType fType = (FuncType) entry.getType();
        List<Type> expectedTypes = fType.getArgs();
        List<Boolean> expectedRefs = fType.getRefs();

        if (args == null) args = new ArrayList<>();

        if (args.size() != expectedTypes.size()) {
            throw new SemanticException("Function " + id + " expects " + expectedTypes.size() + " arguments, but got " + args.size());
        }

        for (int i = 0; i < args.size(); i++) {
            Expr arg = args.get(i);
            arg.sem(tbl);
            Type argType = arg.getType();

            if (argType == null) {
                throw new SemanticException("Argument " + (i + 1) + " of function " + id + " evaluates to void, expected " + expectedTypes.get(i));
            }

            if (!argType.equals(expectedTypes.get(i))) {
                throw new SemanticException("Type mismatch in argument " + (i + 1) + " of function " + id);
            }

            if (expectedRefs.get(i)) {
                if (!arg.isLValue()) {
                    throw new SemanticException("Argument " + (i + 1) + " of function " + id + " is passed by reference and must be an L-Value.");
                }
                if (arg.isStringConstant()) {
                    throw new SemanticException("Argument " + (i + 1) + " of function " + id + " is passed by reference but refers to a constant string, which is immutable.");
                }
            }
        }

        // Just assign the type, do not enforce void/non-void here
        this.type = fType.getResult(); 
    }


    /**
     * Semantic analysis on this function call expression
     * Validates the call and ensures the function returns a value
     * @param tbl The symbol table of the current scope
     * @throws SemanticException If the call is invalid or the function is void
     */
    @Override
    public void sem(SymbolTable tbl) throws SemanticException {
        validateCall(tbl);
        if (this.type == null) {
            throw new SemanticException("Procedure (" + id + ") does not return a value and cannot be used as an expression.");
        }
    }

    /**
     * Prints the function call id and the arguments
     * @param indent string used to format the AST visually
     */
    @Override
    public void print(String indent) {
        System.out.println(indent + "call: " + id );
        if (args != null) {
            for (Expr arg : args) {
                if (arg != null) arg.print(indent + "  ");
            }
        }
    }


    @Override
    public <T> T accept(Visitor<T> v) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'accept'");
    }
}
