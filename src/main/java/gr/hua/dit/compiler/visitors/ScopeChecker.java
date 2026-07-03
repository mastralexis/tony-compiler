package gr.hua.dit.compiler.visitors;

import java.util.ArrayList;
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
            if (h.getReturnType().isPresent()) {
                throw new SemanticException("The main program must not return a result");
            }
            if (!h.getFormals().isEmpty()) {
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
        // register the funciton into the current scope
        if (node.getHeader() != null) {
            registerFunction(node.getHeader(), true);
        }

        t.openScope(); // make a new scope
            // save the return type in the new scope
            Type retType = null;
            if (node.getHeader() != null) {
                retType = node.getHeader().getReturnType()
                        .map(TypeNode::getType)
                        .orElse(null);
            }
            t.addVariable("@return_type", retType);

            // register function parameters in the new scope
            if (node.getHeader() != null) {
                for (Formal formal : node.getHeader().getFormals()) {
                    if (formal.getVariableNames() != null) {
                        for (String paramName : formal.getVariableNames()) {
                            t.addParameter(paramName, formal.getType(), formal.isReference());
                        }
                    }
                }
            }

            // processes all nested definitions and execution getStatements
            for (ASTNode def : node.getLocalDefs()) {
                if (def != null) def.accept(this);
            }

            for (Stmt stmt : node.getStatements()) {
                if (stmt != null) stmt.accept(this);
            }

            t.checkUnresolvedFuntions();
            node.setLocalScope(t.getScope()); // attach this scope to FuncDef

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
     * @param isDef True if this is a definition, false if its a declaretion
     * @throws SemanticException If a function with the same signature already exists in the current scope
     */
    private void registerFunction(Header node, boolean isDef) throws SemanticException {
        Type retType = node.getReturnType()
                .map(TypeNode::getType)
                .orElse(null);
        List<Type> paramTypes = new ArrayList<>();
        List<Boolean> paramRefs = new ArrayList<>();

        for (Formal formal : node.getFormals()) {
            if (formal.getVariableNames() != null) {
                for (int i = 0; i < formal.getVariableNames().size(); i++) {
                    paramTypes.add(formal.getType());
                    paramRefs.add(formal.isReference());
                }
            }
        }

        FuncType funcType = new FuncType(paramTypes, retType, paramRefs);
        t.addFunction(node.getName(), funcType, isDef);
    }

    @Override
    public Void visit(VarDef node) throws Exception {
        Type foundType = node.getType().getType(); // extract semantic Type from syntactic TypeNode
        if (node.getVarNames() != null) {
            for (String name : node.getVarNames()) {
                t.addVariable(name, foundType); // add a SymbolEntry for each variable
            }
        }
        return null;
    }

    @Override
    public Void visit(IfStmt node) throws Exception {
        if (node.getC() != null) node.getC().accept(this); // visit the expr that evaluates to a boolean 

        // iterate through the list of statements and visit each one
        if (node.getThenStmt() != null) {
            for (Stmt s : node.getThenStmt()) {
                if (s != null) s.accept(this);
            }
        }
        if (node.getElseStmt() != null) {
            Object elseStmt = node.getElseStmt();
            // if it's an elsif (another IfStmt inside that if statements) just visit it
            if (elseStmt instanceof ASTNode) {
                ((ASTNode) elseStmt).accept(this);
            }
            // if it's an else block (list of statements) iterate through each statement
            else if (elseStmt instanceof List) {
                for (Object o : (List<?>) elseStmt) {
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

    /**
     * Looks up a variable id in a symbol table
     * @throws SemanticException If the id is undeclared or refers to a function instead of a variable
     */
    @Override
    public Void visit(IdExpr node) throws Exception {
        SymbolEntry entry = t.lookupRec(node.getName()); // search the stack of scopes from the current to the above scopes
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
        // if the function exists or it was declrered as a variable in the scopes
        if (entry == null || entry.getKind() != EntryKind.FUNCTION) {
            throw new SemanticException("Undeclared function: " + node.getId(), node);
        }
        if (node.getArgs() != null) {
            // iterate through all the function parameters
            for (Expr arg : node.getArgs()) {
                if (arg != null) arg.accept(this);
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
        if (node.getE() != null)   node.getE().accept(this);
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
