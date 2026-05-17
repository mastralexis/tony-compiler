package gr.hua.dit.compiler.visitors;

import java.util.List;

import gr.hua.dit.compiler.ast.*;
import gr.hua.dit.compiler.symbols.EntryKind;
import gr.hua.dit.compiler.symbols.SymbolEntry;
import gr.hua.dit.compiler.symbols.SymbolTable;
import gr.hua.dit.compiler.types.FuncType;
import gr.hua.dit.compiler.types.Type;
import gr.hua.dit.compiler.utils.SymbolTablePrinter;
import gr.hua.dit.compiler.errors.*;

/**
 * It traverses the AST to build scopes, registers function signatures
 * and checks that all identifiers and function calls are declrered before use
 */
public class ScopeChecker extends AbstractVisitor<Void> {
    private SymbolTable t;

    public ScopeChecker(SymbolTable t) {
        this.t = t;
    }

    /**
     * Validates that the program has a main function
     * that accepts no parameters and returns nothing
     * @param node The root node
     * @return null
     * @throws Exception If the main function is wrongly written
     */
    @Override
    public Void visit(Program node) throws Exception {
        FuncDef mainFunc = node.getMainFunction();
        if (mainFunc == null) {
            throw new SemanticException("Program must have a main function");
        }

        Header h = mainFunc.getHeader();
        if (h != null) {
            if (h.getReturnType() != null) {
                throw new SemanticException("The main program must not return a result");
            }
            if (h.getFormals() != null && !h.getFormals().isEmpty()) {
                throw new SemanticException("The main program must not accept parameters");
            }
        }

        mainFunc.accept(this);
        t.checkUnresolvedFuntions();
        return null;
    }

    /**
     * Pushes a new local scope into the symbol table, registers params,
     * analyzes the function body and pops the scope on exit
     */
    @Override
    public Void visit(FuncDef node) throws Exception {
        if (node.getHeader() != null) {
            registerFunction(node.getHeader(), true);
        }

        t.openScope();

        Type retType = (node.getHeader() != null && node.getHeader().getReturnType() != null) 
                ? node.getHeader().getReturnType().getType() : null;
        t.addVariable("@return_type", retType);

        if (node.getHeader() != null && node.getHeader().getFormals() != null) {
            for (Formal formal : node.getHeader().getFormals()) {
                if (formal.getVariableNames() != null) {
                    for (String paramName : formal.getVariableNames()) {
                        t.addParameter(paramName, formal.getType(), formal.isReference());
                    }
                }
            }
        }

        for (ASTNode def : node.getLocalDefs()) {
            if (def != null) def.accept(this);
        }

        for (Stmt stmt : node.getStatements()) {
            if (stmt != null) stmt.accept(this);
        }

        t.checkUnresolvedFuntions();
        node.setLocalScope(t.getScope());

        // check if printSymbols flag was passed so it can print the scope before it pushes out
        if (t.isPrintSymbols()) {
            System.out.println("\n === Symbol Table inside function: " + node.getHeader().getName() + " ===");
            SymbolTablePrinter.print(t);
        }

        t.closeScope();

        return null;
    }

    @Override
    public Void visit(FuncDecl node) throws Exception {
        if (node.getHeader() != null) {
            registerFunction(node.getHeader(), false);
        }
        return null;
    }

    /**
     * Helper method to extract a function's param types and return types
     * and register it into the current scope
     * @param ifDef True if this is a definition, false if its a declaretion
     * @throws SemanticException If a function with the same signature already exists in the current scope
     */
    private void registerFunction(Header node, boolean isDef) throws SemanticException {
        Type retType = (node.getReturnType() != null) ? node.getReturnType().getType() : null;
        List<Type> paramTypes = new java.util.ArrayList<>();
        List<Boolean> paramRefs = new java.util.ArrayList<>();

        if (node.getFormals() != null) {
            for (Formal formal : node.getFormals()) {
                if (formal.getVariableNames() != null) {
                    for (int i = 0; i < formal.getVariableNames().size(); i++) {
                        paramTypes.add(formal.getType());
                        paramRefs.add(formal.isReference());
                    }
                }
            }
        }
        
        FuncType funcType = new FuncType(paramTypes, retType, paramRefs);
        t.addFunction(node.getName(), funcType, isDef);
    }

    @Override
    public Void visit(VarDef node) throws Exception {
        Type foundType = node.getType().getType();
        if (node.getVarNames() != null) {
            for (String name : node.getVarNames()) {
                t.addVariable(name, foundType);
            }
        }
        return null;
    }

    @Override
    public Void visit(AddNode node) throws Exception {
        if (node.getE1() != null) node.getE1().accept(this);
        if (node.getE2() != null) node.getE2().accept(this);
        return null;
    }

    @Override
    public Void visit(SubNode node) throws Exception {
        if (node.getE1() != null) node.getE1().accept(this);
        if (node.getE2() != null) node.getE2().accept(this);
        return null;
    }

    @Override
    public Void visit(MultNode node) throws Exception {
        if (node.getE1() != null) node.getE1().accept(this);
        if (node.getE2() != null) node.getE2().accept(this);
        return null;
    }

    @Override
    public Void visit(DivNode node) throws Exception {
        if (node.getE1() != null) node.getE1().accept(this);
        if (node.getE2() != null) node.getE2().accept(this);
        return null;
    }

    @Override
    public Void visit(ModNode node) throws Exception {
        if (node.getE1() != null) node.getE1().accept(this);
        if (node.getE2() != null) node.getE2().accept(this);
        return null;
    }


    @Override
    public Void visit(EqNode node) throws Exception {
        if (node.getE1() != null) node.getE1().accept(this);
        if (node.getE2() != null) node.getE2().accept(this);
        return null;
    }

    @Override
    public Void visit(NeqNode node) throws Exception {
        if (node.getE1() != null) node.getE1().accept(this);
        if (node.getE2() != null) node.getE2().accept(this);
        return null;
    }

    @Override
    public Void visit(LtNode node) throws Exception {
        if (node.getE1() != null) node.getE1().accept(this);
        if (node.getE2() != null) node.getE2().accept(this);
        return null;
    }

    @Override
    public Void visit(GtNode node) throws Exception {
        if (node.getE1() != null) node.getE1().accept(this);
        if (node.getE2() != null) node.getE2().accept(this);
        return null;
    }

    @Override
    public Void visit(LeNode node) throws Exception {
        if (node.getE1() != null) node.getE1().accept(this);
        if (node.getE2() != null) node.getE2().accept(this);
        return null;
    }

    @Override
    public Void visit(GeNode node) throws Exception {
        if (node.getE1() != null) node.getE1().accept(this);
        if (node.getE2() != null) node.getE2().accept(this);
        return null;
    }

    @Override
    public Void visit(AndNode node) throws Exception {
        if (node.getE1() != null) node.getE1().accept(this);
        if (node.getE2() != null) node.getE2().accept(this);
        return null;
    }

    @Override
    public Void visit(OrNode node) throws Exception {
        if (node.getE1() != null) node.getE1().accept(this);
        if (node.getE2() != null) node.getE2().accept(this);
        return null;
    }

    @Override
    public Void visit(ConsExpr node) throws Exception {
        if (node.getE1() != null) node.getE1().accept(this);
        if (node.getE2() != null) node.getE2().accept(this);
        return null;
    }

    @Override
    public Void visit(AssignStmt node) throws Exception {
        if (node.getVar() != null) node.getVar().accept(this);
        if (node.getE() != null) node.getE().accept(this);
        return null;
    }

    @Override
    public Void visit(IfStmt node) throws Exception {
        if (node.getC() != null) node.getC().accept(this);
        if (node.getThenStmt() != null) {
            for (Stmt s : node.getThenStmt()) {
                if (s != null) s.accept(this);
            }
        }
        if (node.getElseStmt() != null) {
            Object elseStmt = node.getElseStmt();
            if (elseStmt instanceof ASTNode) {
                ((ASTNode) elseStmt).accept(this);
            } else if (elseStmt instanceof java.util.List) {
                for (Object o : (java.util.List<?>) elseStmt) {
                    if (o instanceof ASTNode) ((ASTNode) o).accept(this);
                }
            }
        }
        return null;
    }

    @Override
    public Void visit(ForStmt node) throws Exception {
        if (node.getInit() != null) {
            for (Stmt s : node.getInit()) {
                if (s != null) s.accept(this);
            }
        }
        if (node.getCond() != null) node.getCond().accept(this);
        if (node.getStep() != null) {
            for (Stmt s : node.getStep()) {
                if (s != null) s.accept(this);
            }
        }
        if (node.getBody() != null) {
            for (Stmt s : node.getBody()) {
                if (s != null) s.accept(this);
            }
        }
        return null;
    }

    @Override
    public Void visit(ReturnStmt node) throws Exception {
        if (node.getE() != null) node.getE().accept(this);
        return null;
    }

    @Override
    public Void visit(CallStmt node) throws Exception {
        if (node.getCall() != null) node.getCall().accept(this);
        return null;
    }

    /**
     * Looks up a variable id in a symbol table
     * @throws SemanticException If the id is undeclared or refers to a function instead of a variable
     */
    @Override
    public Void visit(IdExpr node) throws Exception {
        SymbolEntry entry = t.lookupRec(node.getName());
        if (entry == null) {
            throw new SemanticException("Undeclared identifier: " + node.getName(), node);
        }
        if (entry.getKind() == EntryKind.FUNCTION) {
            throw new SemanticException("Identifier '" + node.getName() + "' refers to a function and cannot be used as a variable.", node);
        }
        return null;
    }

    /**
     * Looks up a function call on the symbol table
     * @throws SemanticException If the function is undeclared or the id refers to a variable instead of a function
     */
    @Override
    public Void visit(CallExpr node) throws Exception {
        SymbolEntry entry = t.lookupRec(node.getId());
        if (entry == null || entry.getKind() != EntryKind.FUNCTION) {
            throw new SemanticException("Undeclared function: " + node.getId(), node);
        }
        if (node.getArgs() != null) {
            for (Expr arg : node.getArgs()) {
                if (arg != null) arg.accept(this);
            }
        }
        return null;
    }

    @Override
    public Void visit(ArrayAccessExpr node) throws Exception {
        if (node.getArray() != null) node.getArray().accept(this);
        if (node.getIndex() != null) node.getIndex().accept(this);
        return null;
    }

    @Override
    public Void visit(NewExpr node) throws Exception {
        if (node.getE() != null) node.getE().accept(this);
        return null;
    }

    @Override
    public Void visit(UnaryPlusNode node) throws Exception {
        if (node.getE() != null) node.getE().accept(this);
        return null;
    }

    @Override
    public Void visit(UnaryMinusNode node) throws Exception {
        if (node.getE() != null) node.getE().accept(this);
        return null;
    }

    @Override
    public Void visit(NotNode node) throws Exception {
        if (node.getE() != null) node.getE().accept(this);
        return null;
    }

    @Override
    public Void visit(NilqNode node) throws Exception {
        if (node.getE() != null) node.getE().accept(this);
        return null;
    }

    @Override
    public Void visit(HeadExpr node) throws Exception {
        if (node.getE() != null) node.getE().accept(this);
        return null;
    }

    @Override
    public Void visit(TailNode node) throws Exception {
        if (node.getE() != null) node.getE().accept(this);
        return null;
    }



}
