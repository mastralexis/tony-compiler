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
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'visit'");
    }
    @Override
    public T visit(FuncDef node) throws Exception {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'visit'");
    }
    @Override
    public T visit(FuncDecl node) throws Exception {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'visit'");
    }
    @Override
    public T visit(Header node) throws Exception {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'visit'");
    }
    @Override
    public T visit(Formal node) throws Exception {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'visit'");
    }
    @Override
    public T visit(VarDef node) throws Exception {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'visit'");
    }
    @Override
    public T visit(AssignStmt node) throws Exception {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'visit'");
    }
    @Override
    public T visit(CallStmt node) throws Exception {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'visit'");
    }
    @Override
    public T visit(ReturnStmt node) throws Exception {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'visit'");
    }
    @Override
    public T visit(IfStmt node) throws Exception {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'visit'");
    }
    @Override
    public T visit(ForStmt node) throws Exception {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'visit'");
    }
    @Override
    public T visit(CallExpr node) throws Exception {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'visit'");
    }
    @Override
    public T visit(ArrayAccessExpr node) throws Exception {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'visit'");
    }
    @Override
    public T visit(UnaryPlusNode node) throws Exception {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'visit'");
    }
    @Override
    public T visit(UnaryMinusNode node) throws Exception {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'visit'");
    }
    @Override
    public T visit(NotNode node) throws Exception {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'visit'");
    }
    @Override
    public T visit(AddNode node) throws Exception {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'visit'");
    }
    @Override
    public T visit(SubNode node) throws Exception {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'visit'");
    }
    @Override
    public T visit(MultNode node) throws Exception {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'visit'");
    }
    @Override
    public T visit(DivNode node) throws Exception {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'visit'");
    }
    @Override
    public T visit(ModNode node) throws Exception {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'visit'");
    }
    @Override
    public T visit(EqNode node) throws Exception {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'visit'");
    }
    @Override
    public T visit(NeqNode node) throws Exception {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'visit'");
    }
    @Override
    public T visit(LtNode node) throws Exception {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'visit'");
    }
    @Override
    public T visit(GtNode node) throws Exception {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'visit'");
    }
    @Override
    public T visit(LeNode node) throws Exception {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'visit'");
    }
    @Override
    public T visit(GeNode node) throws Exception {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'visit'");
    }
    @Override
    public T visit(AndNode node) throws Exception {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'visit'");
    }
    @Override
    public T visit(OrNode node) throws Exception {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'visit'");
    }
    @Override
    public T visit(ConsExpr node) throws Exception {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'visit'");
    }
    @Override
    public T visit(NilqNode node) throws Exception {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'visit'");
    }
    @Override
    public T visit(HeadExpr node) throws Exception {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'visit'");
    }
    @Override
    public T visit(TailNode node) throws Exception {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'visit'");
    }
    @Override
    public T visit(NewExpr node) throws Exception {
        // TODO Auto-generated method stub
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

