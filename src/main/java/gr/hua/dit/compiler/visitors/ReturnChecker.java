package gr.hua.dit.compiler.visitors;

import java.util.List;

import gr.hua.dit.compiler.ast.*;
import gr.hua.dit.compiler.errors.SemanticException;

public class ReturnChecker extends AbstractVisitor<Boolean> {
@Override
    public Boolean visit(Program node) throws Exception {
        if (node.getMainFunction() != null) {
            node.getMainFunction().accept(this);
        }
        return true;
    }

    @Override
    public Boolean visit(FuncDef node) throws Exception {
        for (ASTNode def : node.getLocalDefs()) {
            if (def != null) def.accept(this);
        }

        boolean requiresReturn = (node.getHeader() != null && node.getHeader().getReturnType() != null);
        boolean hasGuaranteedReturn = false;

        if (node.getStatements() != null) {
            for (Stmt stmt : node.getStatements()) {
                if (stmt != null && stmt.accept(this)) {
                    hasGuaranteedReturn = true;
                    break; 
                }
            }
        }

        if (requiresReturn && !hasGuaranteedReturn) {
            throw new SemanticException("Function (" + node.getHeader().getName() + 
                ") declares a return type but does not guarantee a return statement on all execution paths", node);
        }

        return true;
    }

    @Override
    public Boolean visit(ReturnStmt node) throws Exception {
        return true;
    }

    @Override
    public Boolean visit(ExitStmt node) throws Exception {
        return true;
    }

    @Override
    public Boolean visit(IfStmt node) throws Exception {
        if (node.getElseStmt() == null) return false;

        boolean thenReturns = false;
        if (node.getThenStmt() != null) {
            for (Stmt s : node.getThenStmt()) {
                if (s != null && s.accept(this)) {
                    thenReturns = true;
                    break;
                }
            }
        }

        if (!thenReturns) return false;

        boolean elseReturns = false;
        Object elseStmt = node.getElseStmt();
        if (elseStmt instanceof ASTNode) {
            elseReturns = ((ASTNode) elseStmt).accept(this);
        } else if (elseStmt instanceof List) {
            for (Object o : (List<?>) elseStmt) {
                if (o instanceof ASTNode && ((ASTNode) o).accept(this)) {
                    elseReturns = true;
                    break;
                }
            }
        }

        return thenReturns && elseReturns;
    }

    @Override public Boolean visit(AssignStmt node) throws Exception { return false; }
    @Override public Boolean visit(CallStmt node) throws Exception { return false; }
    @Override public Boolean visit(SkipStmt node) throws Exception { return false; }
    @Override public Boolean visit(ForStmt node) throws Exception { return false; }
    @Override public Boolean visit(FuncDecl node) throws Exception { return false; }
    @Override public Boolean visit(VarDef node) throws Exception { return false; }
}
