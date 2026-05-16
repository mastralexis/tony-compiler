package gr.hua.dit.compiler.visitors;

import java.util.List;

import gr.hua.dit.compiler.ast.*;
import gr.hua.dit.compiler.symbols.SymbolEntry;
import gr.hua.dit.compiler.symbols.SymbolTable;
import gr.hua.dit.compiler.types.*;
import gr.hua.dit.compiler.errors.*;

public class TypeChecker extends AbstractVisitor<Type> {

    private SymbolTable t;

    public TypeChecker(SymbolTable t) {
        this.t = t;
    }

    @Override
    public Type visit(Program node) throws Exception {
        if (node.getMainFunction() != null) node.getMainFunction().accept(this);
        return null;
    }

    @Override
    public Type visit(FuncDef node) throws Exception {
        if (node.getHeader() != null) {
            registerFunction(node.getHeader(), true);
        }

        t.pushScope(node.getLocalScope());

        for (ASTNode def : node.getLocalDefs()) {
            if (def != null) def.accept(this);
        }

        for (Stmt stmt : node.getStatements()) {
            if (stmt != null) stmt.accept(this);
        }

        t.closeScope();
        return null;
    }

    @Override
    public Type visit(VarDef node) throws Exception {
        Type foundType = node.getType().getType();
        if (node.getVarNames() != null) {
            for (String name : node.getVarNames()) {
                t.addVariable(name, foundType);
            }
        }
        return null;
    }

    @Override public Type visit(AddNode node) throws Exception { return checkNumericOp(node.getE1(), node.getE2(), node); }
    @Override public Type visit(SubNode node) throws Exception { return checkNumericOp(node.getE1(), node.getE2(), node); }
    @Override public Type visit(MultNode node) throws Exception { return checkNumericOp(node.getE1(), node.getE2(), node); }
    @Override public Type visit(DivNode node) throws Exception { return checkNumericOp(node.getE1(), node.getE2(), node); }
    @Override public Type visit(ModNode node) throws Exception { return checkNumericOp(node.getE1(), node.getE2(), node); }
    @Override public Type visit(IntConstExpr node) throws Exception { node.setType(BasicType.Int); ;return BasicType.Int; }
    @Override public Type visit(BoolConstExpr node) throws Exception { node.setType(BasicType.Bool); return BasicType.Bool; }
    @Override public Type visit(CharConstExpr node) throws Exception { node.setType(BasicType.Char); return BasicType.Char; }
    @Override public Type visit(EqNode node) throws Exception { return checkRelationalOp(node.getE1(), node.getE2(), node); }
    @Override public Type visit(NeqNode node) throws Exception { return checkRelationalOp(node.getE1(), node.getE2(), node); }
    @Override public Type visit(LtNode node) throws Exception { return checkRelationalOp(node.getE1(), node.getE2(), node); }
    @Override public Type visit(GtNode node) throws Exception { return checkRelationalOp(node.getE1(), node.getE2(), node); }
    @Override public Type visit(LeNode node) throws Exception { return checkRelationalOp(node.getE1(), node.getE2(), node); }
    @Override public Type visit(GeNode node) throws Exception { return checkRelationalOp(node.getE1(), node.getE2(), node); }
    @Override public Type visit(AndNode node) throws Exception { return checkLogicalOp(node.getE1(), node.getE2(), node); }
    @Override public Type visit(OrNode node) throws Exception { return checkLogicalOp(node.getE1(), node.getE2(), node); }

    @Override public Type visit(StringConstExpr node) throws Exception {
        Type t = new ArrayType(BasicType.Char);
        node.setType(t);
        return t;
    }

    @Override public Type visit(NilExpr node) throws Exception {
        Type t = new ListType(null);
        node.setType(t);
        return t;
    }

    @Override
    public Type visit(UnaryPlusNode node) throws Exception {
        Type t = node.getE().accept(this);
        if (!t.equals(BasicType.Int)) throw new TypeException("Unary '+' requires an integer", node);
        node.setType(BasicType.Int);
        return BasicType.Int;
    }

    @Override
    public Type visit(UnaryMinusNode node) throws Exception {
        Type t = node.getE().accept(this);
        if (!t.equals(BasicType.Int)) throw new TypeException("Unary '-' requires an integer", node);
        node.setType(BasicType.Int);
        return BasicType.Int;
    }

    @Override
    public Type visit(IdExpr node) throws Exception {
        SymbolEntry entry = t.lookupRec(node.getName());
        node.setType(entry.getType());
        return entry.getType();
    }

    @Override
    public Type visit(CallExpr node) throws Exception {
        SymbolEntry entry = t.lookupRec(node.getId());
        FuncType fType = (FuncType) entry.getType();
        
        List<Type> expectedTypes = fType.getArgs();
        List<Boolean> expectedRefs = fType.getRefs();
        List<Expr> providedArgs = node.getArgs();

        if (providedArgs.size() != expectedTypes.size()) {
            throw new SemanticException("Function " + node.getId() + " expects " + expectedTypes.size() + " arguments, got " + providedArgs.size(), node);
        }

        for (int i = 0; i < providedArgs.size(); i++) {
            Expr arg = providedArgs.get(i);
            Type argType = arg.accept(this);

            if (argType == null || !argType.equals(expectedTypes.get(i))) {
                throw new TypeException("Type mismatch in argument " + (i + 1) + " of function " + node.getId() + ". Expected " + expectedTypes.get(i) + " but got " + argType, node);
            }

            if (expectedRefs.get(i)) {
                if (!arg.isLValue()) {
                    throw new SemanticException("Argument " + (i + 1) + " of function " + node.getId() + " is passed by reference and must be an L-Value.", node);
                }
                if (arg.isStringConstant()) {
                    throw new SemanticException("Argument " + (i + 1) + " of function " + node.getId() + " is passed by ref but refers to a constant string.", node);
                }
            }
        }
        
        if (fType.getResult() == null) {
            throw new TypeException("Procedure (" + node.getId() + ") does not return a value and cannot be used as an expression.", node);
        }
        node.setType(fType.getResult());
        return fType.getResult();
    }

    @Override
    public Type visit(CallStmt node) throws Exception {
        if (node.getCall() != null) {
            SymbolEntry entry = t.lookupRec(node.getCall().getId());
            FuncType fType = (FuncType) entry.getType();
            node.getCall().accept(this);
            if (fType.getResult() != null) {
                throw new SemanticException("Function calls used as standalone statements must not return a value", node);
            }
        }
        return null;
    }

    @Override
    public Type visit(AssignStmt node) throws Exception {
        if (!node.getVar().isLValue()) throw new SemanticException("The expression before ':=' must be a valid L-Value", node);
        if (node.getVar().isStringConstant()) throw new SemanticException("Cannot assign a value to an element of a constant string", node);

        Type varType = node.getVar().accept(this);
        Type eType = node.getE().accept(this);

        if (varType == null || eType == null || !varType.equals(eType)) {
             throw new TypeException("Variable and expression must be of the same type. Got " + varType + " and " + eType, node);
        }
        return null;
    }

    @Override
    public Type visit(ArrayAccessExpr node) throws Exception {
        Type arrayType = node.getArray().accept(this);
        Type indexType = node.getIndex().accept(this);

        if (!indexType.equals(BasicType.Int)) {
            throw new TypeException("Array index must be an integer", node);
        }
        if (!(arrayType instanceof ArrayType)) {
            throw new TypeException("Expected an array type before []", node);
        }
        Type resultType = ((ArrayType) arrayType).getBaseType();
        node.setType(resultType);
        return resultType;
    }

    @Override
    public Type visit(NewExpr node) throws Exception {
        Type sizeType = node.getE().accept(this);
        if (!sizeType.equals(BasicType.Int)) {
            throw new TypeException("Array size must be an integer", node);
        }
        Type resultType = new ArrayType(node.getT().getType());
        node.setType(resultType);
        return resultType;
    }

    @Override
    public Type visit(ConsExpr node) throws Exception {
        Type headType = node.getE1().accept(this);
        Type tailType = node.getE2().accept(this);

        if (!(tailType instanceof ListType)) {
            throw new TypeException("Right operand of '#' must be a list", node);
        }
        if (headType == null) {
            throw new SemanticException("Cannot add a void expression to a list.", node);
        }
        
        Type baseTypeOfList = ((ListType) tailType).getBaseType();
        if (baseTypeOfList != null && !headType.equals(baseTypeOfList)) {
            throw new TypeException("Item added to the list must be of the same type as the list's base type", node);
        }
        Type resultType = new ListType(headType);
        node.setType(resultType);
        return resultType;
    }

    @Override
    public Type visit(NilqNode node) throws Exception {
        Type listType = node.getE().accept(this);
        if (!(listType instanceof ListType)) throw new TypeException("nil? operator requires a list", node);
        node.setType(BasicType.Bool);
        return BasicType.Bool;
    }

    @Override
    public Type visit(HeadExpr node) throws Exception {
        Type listType = node.getE().accept(this);
        if (!(listType instanceof ListType)) throw new TypeException("head operator requires a list", node);
        
        Type base = ((ListType) listType).getBaseType();
        if (base == null) throw new SemanticException("head operator must not be called on an empty list", node);
        node.setType(base);
        return base;
    }

    @Override
    public Type visit(TailNode node) throws Exception {
        Type listType = node.getE().accept(this);
        if (!(listType instanceof ListType)) throw new TypeException("tail operator requires a list", node);
        
        Type base = ((ListType) listType).getBaseType();
        if (base == null) throw new SemanticException("tail operator must not be called on an empty list", node);
        node.setType(listType);
        return listType;
    }

    @Override
    public Type visit(IfStmt node) throws Exception {
        if (node.getC() != null) {
            Type condType = node.getC().accept(this);
            if (condType == null || !condType.equals(BasicType.Bool)) {
                throw new TypeException("Condition of 'if' statement must evaluate to a boolean", node);
            }
        }
        
        if (node.getThenStmt() != null) {
            for (Stmt s : node.getThenStmt()) if (s != null) s.accept(this);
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
    public Type visit(ForStmt node) throws Exception {
        if (node.getInit() != null) {
            for (Stmt s : node.getInit()) if (s != null) s.accept(this);
        }
        
        if (node.getCond() != null) {
            Type condType = node.getCond().accept(this);
            if (condType == null || !condType.equals(BasicType.Bool)) {
                throw new TypeException("Condition of 'for' statement must evaluate to a boolean", node);
            }
        }
        
        if (node.getStep() != null) {
            for (Stmt s : node.getStep()) if (s != null) s.accept(this);
        }
        if (node.getBody() != null) {
            for (Stmt s : node.getBody()) if (s != null) s.accept(this);
        }
        return null;
    }

    @Override
    public Type visit(ReturnStmt node) throws Exception {
        SymbolEntry expectedRet = t.lookupRec("@return_type");
        
        if (expectedRet == null) {
            throw new SemanticException("Return statement used outside of a function scope", node);
        }

        Type expectedType = expectedRet.getType();
        
        if (expectedType == null) {
            throw new TypeException("Cannot use 'return' with a value in a void procedure. Use 'exit' instead", node);
        }

        if (node.getE() != null) {
            Type actualType = node.getE().accept(this);
            
            if (actualType == null || !actualType.equals(expectedType)) {
                throw new TypeException("Return type mismatch. Expected " + expectedType + " but got " + actualType, node);
            }
        } else {
            throw new TypeException("Missing return value. The function expects to return " + expectedType, node);
        }
        return null;
    }

    private Type checkNumericOp(Expr e1, Expr e2, Expr node) throws Exception {
        Type t1 = e1.accept(this);
        Type t2 = e2.accept(this);

        if (t1 == null || t2 == null) {
            throw new SemanticException("Cannot perform arithmetic on void expressions", node);
        }
        if (!t1.equals(BasicType.Int) || !t2.equals(BasicType.Int)) {
            throw new TypeException("Arithmetic operations require integer operands. Got " + t1 + " and " + t2, node);
        }
        node.setType(BasicType.Int);
        return BasicType.Int;
    }

    private Type checkRelationalOp(Expr e1, Expr e2, Expr node) throws Exception {
        Type t1 = e1.accept(this);
        Type t2 = e2.accept(this);

        if (t1 == null || t2 == null) {
            throw new SemanticException("Cannot compare void expressions", node);
        }
        if (!t1.equals(t2)) {
            throw new TypeException("Type mismatch in comparison: " + t1 + " and " + t2 + " are not the same type", node);
        }
        if (!(t1 instanceof BasicType)) {
            throw new TypeException("Comparisons are only allowed on basic types (int, bool, char). Got: " + t1, node);
        }
        node.setType(BasicType.Bool);
        return BasicType.Bool;
    }

    private Type checkLogicalOp(Expr e1, Expr e2, Expr node) throws Exception {
        Type t1 = e1.accept(this);
        Type t2 = e2.accept(this);

        if (t1 == null || t2 == null) {
            throw new SemanticException("Cannot perform logical operations on void expressions", node);
        }
        if (!t1.equals(BasicType.Bool) || !t2.equals(BasicType.Bool)) {
            throw new TypeException("Logical operations require boolean operands. Got " + t1 + " and " + t2, node);
        }
        node.setType(BasicType.Bool);
        return BasicType.Bool;
    }

    private void registerFunction(Header node, boolean isDef) throws SemanticException {
        Type retType = (node.getReturnType() != null) ? node.getReturnType().getType() : null;
        java.util.List<Type> paramTypes = new java.util.ArrayList<>();
        java.util.List<Boolean> paramRefs = new java.util.ArrayList<>();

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
    public Type visit(FuncDecl node) throws Exception {
        if (node.getHeader() != null) {
            registerFunction(node.getHeader(), false);
        }
        return null;
    }
}
