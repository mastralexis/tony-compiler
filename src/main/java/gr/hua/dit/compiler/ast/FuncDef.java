package gr.hua.dit.compiler.ast;

import java.util.List;

import gr.hua.dit.compiler.errors.SemanticException;
import gr.hua.dit.compiler.symbols.SymbolTable;
import gr.hua.dit.compiler.types.Type;
import gr.hua.dit.compiler.utils.SymbolTablePrinter;
import gr.hua.dit.compiler.visitors.Visitor;

/**
 * Represents a function definition in the AST
 * It consists of a header, optional local definitions
 * and a list of statements that represent the function body
 */
public class FuncDef extends ASTNode {

    private Header header;
    private List<ASTNode> localDefs;
    private List<Stmt> statements;

    public FuncDef(Header header, List<ASTNode> localDefs, List<Stmt> statements) {
        this.header = header;
        this.localDefs = localDefs;
        this.statements = statements;
        if (this.header != null) this.header.setDefinition(true);
    }

    public Header getHeader() {
        return header;
    }

    /**
     * Semantic analysis
     * It opens a new scope, registering parameters and local definitions
     * Analysis the functions's statements and ensures that functions with a declared type
     * have a return statement
     * @param tbl The Symbol table to manage the function's local scope
     * @throws SemanticException If there are conflicting definitions or if a return is not guaranteed
     */
    @Override
    public void sem(SymbolTable tbl) throws SemanticException {
        if (header != null) header.sem(tbl);

        tbl.openScope();

        Type retType = (header != null && header.getReturnType() != null) ? header.getReturnType().getType() : null;
        tbl.addVariable("@return_type", retType);

        if (header != null && header.getFormals() != null) {
            for (Formal formal : header.getFormals()) {
                if (formal.getNames() != null) {
                    for (String paramName : formal.getNames()) {
                        tbl.addParameter(paramName, formal.getType(), formal.isReference());
                    }
                }
            }
        }
        if (localDefs != null) {
            for (ASTNode def : localDefs) {
                if (def != null) def.sem(tbl);
            }
        }

        if (statements != null) {
            for (Stmt stmt : statements) {
                if (stmt != null) stmt.sem(tbl);
            }
        }

        if (header != null && header.getReturnType() != null) {
            boolean hasReturn = false;
            if (statements != null) {
                for (Stmt stmt : statements) {
                    if (stmt != null && stmt.guaranteesReturn()) {
                        hasReturn = true;
                        break;
                    }
                }
            }
            if (!hasReturn) {
                throw new SemanticException("Function (" + header.getName() + 
                    ") declares a return type but does not guarantee a return statement on all execution paths");
            }
        }

        if (tbl.isPrintSymbols()) {
            String funcName = (header != null) ? header.getName() : "main";
            System.out.println("Symbol table of function: " + funcName);
            SymbolTablePrinter.print(tbl);
        }

        tbl.checkUnresolvedFuntions();

        tbl.closeScope();
    }

    /**
     * Prints "func" and its headers, local definitions
     * and statements to visualize the tree structure
     * @param indent string used to format the AST visually
     */
    @Override
    public void print(String indent) {
        System.out.println(indent + "func");

        if (header != null) {
            header.print(indent + "  ");
        }

        if (localDefs != null && !localDefs.isEmpty()) {
            for (ASTNode node : localDefs) {
                if (node != null) node.print(indent + "  ");
            }
        }
        if (statements != null && !statements.isEmpty()) {
            for (Stmt stmt : statements) {
                if (stmt != null) {
                    stmt.print(indent + "  ");
                }
            }
        }
    }

    @Override
    public <T> T accept(Visitor<T> v) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'accept'");
    }

}
