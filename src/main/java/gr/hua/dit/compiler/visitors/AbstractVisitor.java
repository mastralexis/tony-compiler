package gr.hua.dit.compiler.visitors;

import gr.hua.dit.compiler.ast.*;

/**
 * An abstract base class
 * It is used to avoid rewriting emnpty {@code visit()} methods for all visitors that dont need to implement all all of them.
 * For branch nodes it recursively calls {@code accept()} on its childern 
 * For leaf nodes it return null
 * @param <T> The return type of the visitor operations
 */
public class AbstractVisitor<T> implements Visitor<T> {
    @Override
    public T visit(Program node) throws Exception {
        throw new UnsupportedOperationException("Unimplemented method 'visit'");
    }
    @Override
    public T visit(FuncDef node) throws Exception {
        throw new UnsupportedOperationException("Unimplemented method 'visit'");
    }
    @Override
    public T visit(FuncDecl node) throws Exception {
        throw new UnsupportedOperationException("Unimplemented method 'visit'");
    }
    @Override
    public T visit(Header node) throws Exception {
        throw new UnsupportedOperationException("Unimplemented method 'visit'");
    }
    @Override
    public T visit(Formal node) throws Exception {
        throw new UnsupportedOperationException("Unimplemented method 'visit'");
    }
    @Override
    public T visit(VarDef node) throws Exception {
        throw new UnsupportedOperationException("Unimplemented method 'visit'");
    }
    @Override
    public T visit(AssignStmt node) throws Exception {
        throw new UnsupportedOperationException("Unimplemented method 'visit'");
    }
    @Override
    public T visit(CallStmt node) throws Exception {
        throw new UnsupportedOperationException("Unimplemented method 'visit'");
    }
    @Override
    public T visit(ReturnStmt node) throws Exception {
        throw new UnsupportedOperationException("Unimplemented method 'visit'");
    }
    @Override
    public T visit(IfStmt node) throws Exception {
        throw new UnsupportedOperationException("Unimplemented method 'visit'");
    }
    @Override
    public T visit(ForStmt node) throws Exception {
        throw new UnsupportedOperationException("Unimplemented method 'visit'");
    }
    @Override
    public T visit(CallExpr node) throws Exception {
        throw new UnsupportedOperationException("Unimplemented method 'visit'");
    }
    @Override
    public T visit(ArrayAccessExpr node) throws Exception {
        throw new UnsupportedOperationException("Unimplemented method 'visit'");
    }
    @Override
    public T visit(UnaryPlusNode node) throws Exception {
        throw new UnsupportedOperationException("Unimplemented method 'visit'");
    }
    @Override
    public T visit(UnaryMinusNode node) throws Exception {
        throw new UnsupportedOperationException("Unimplemented method 'visit'");
    }
    @Override
    public T visit(NotNode node) throws Exception {
        throw new UnsupportedOperationException("Unimplemented method 'visit'");
    }
    @Override
    public T visit(AddNode node) throws Exception {
        throw new UnsupportedOperationException("Unimplemented method 'visit'");
    }
    @Override
    public T visit(SubNode node) throws Exception {
        throw new UnsupportedOperationException("Unimplemented method 'visit'");
    }
    @Override
    public T visit(MultNode node) throws Exception {
        throw new UnsupportedOperationException("Unimplemented method 'visit'");
    }
    @Override
    public T visit(DivNode node) throws Exception {
        throw new UnsupportedOperationException("Unimplemented method 'visit'");
    }
    @Override
    public T visit(ModNode node) throws Exception {
        throw new UnsupportedOperationException("Unimplemented method 'visit'");
    }
    @Override
    public T visit(EqNode node) throws Exception {
        throw new UnsupportedOperationException("Unimplemented method 'visit'");
    }
    @Override
    public T visit(NeqNode node) throws Exception {
        throw new UnsupportedOperationException("Unimplemented method 'visit'");
    }
    @Override
    public T visit(LtNode node) throws Exception {
        throw new UnsupportedOperationException("Unimplemented method 'visit'");
    }
    @Override
    public T visit(GtNode node) throws Exception {
        throw new UnsupportedOperationException("Unimplemented method 'visit'");
    }
    @Override
    public T visit(LeNode node) throws Exception {
        throw new UnsupportedOperationException("Unimplemented method 'visit'");
    }
    @Override
    public T visit(GeNode node) throws Exception {
        throw new UnsupportedOperationException("Unimplemented method 'visit'");
    }
    @Override
    public T visit(AndNode node) throws Exception {
        throw new UnsupportedOperationException("Unimplemented method 'visit'");
    }
    @Override
    public T visit(OrNode node) throws Exception {
        throw new UnsupportedOperationException("Unimplemented method 'visit'");
    }
    @Override
    public T visit(ConsExpr node) throws Exception {
        throw new UnsupportedOperationException("Unimplemented method 'visit'");
    }
    @Override
    public T visit(NilqNode node) throws Exception {
        throw new UnsupportedOperationException("Unimplemented method 'visit'");
    }
    @Override
    public T visit(HeadExpr node) throws Exception {
        throw new UnsupportedOperationException("Unimplemented method 'visit'");
    }
    @Override
    public T visit(TailNode node) throws Exception {
        throw new UnsupportedOperationException("Unimplemented method 'visit'");
    }
    @Override
    public T visit(NewExpr node) throws Exception {
        throw new UnsupportedOperationException("Unimplemented method 'visit'");
    }

    @Override public T visit(ExitStmt node) throws Exception       { return null; }
    @Override public T visit(SkipStmt node) throws Exception       { return null; }
    @Override public T visit(IntConstExpr node) throws Exception   { return null; }
    @Override public T visit(CharConstExpr node) throws Exception  { return null; }
    @Override public T visit(StringConstExpr node) throws Exception{ return null; }
    @Override public T visit(BoolConstExpr node) throws Exception  { return null; }
    @Override public T visit(IdExpr node) throws Exception         { return null; }
    @Override public T visit(NilExpr node) throws Exception        { return null; }
    @Override public T visit(IntTypeNode node) throws Exception    { return null; }
    @Override public T visit(BoolTypeNode node) throws Exception   { return null; }
    @Override public T visit(CharTypeNode node) throws Exception   { return null; }
    @Override public T visit(ArrayTypeNode node) throws Exception  { return null; }
    @Override public T visit(ListTypeNode node) throws Exception   { return null; }
}

