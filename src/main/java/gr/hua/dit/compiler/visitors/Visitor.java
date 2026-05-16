package gr.hua.dit.compiler.visitors;

import gr.hua.dit.compiler.ast.*;

/**
 * The core interface for the Visitor
 * @param <T> The return type of the visitor operations.
 */
public interface Visitor<T> {
    T visit(Program node)        throws Exception;
    T visit(FuncDef node)        throws Exception;
    T visit(FuncDecl node)       throws Exception;
    T visit(Header node)         throws Exception;
    T visit(Formal node)         throws Exception;
    T visit(VarDef node)         throws Exception;
    T visit(SkipStmt node)       throws Exception;
    T visit(AssignStmt node)     throws Exception;
    T visit(CallStmt node)       throws Exception;
    T visit(ExitStmt node)       throws Exception;
    T visit(ReturnStmt node)     throws Exception;
    T visit(IfStmt node)         throws Exception;
    T visit(ForStmt node)        throws Exception;
    T visit(IntConstExpr node)   throws Exception;
    T visit(CharConstExpr node)  throws Exception;
    T visit(StringConstExpr node)throws Exception;
    T visit(BoolConstExpr node)  throws Exception;
    T visit(IdExpr node)         throws Exception;
    T visit(CallExpr node)       throws Exception;
    T visit(ArrayAccessExpr node)throws Exception;
    T visit(UnaryPlusNode node)  throws Exception;
    T visit(UnaryMinusNode node) throws Exception;
    T visit(NotNode node)        throws Exception;
    T visit(AddNode node)        throws Exception;
    T visit(SubNode node)        throws Exception;
    T visit(MultNode node)       throws Exception;
    T visit(DivNode node)        throws Exception;
    T visit(ModNode node)        throws Exception;
    T visit(EqNode node)         throws Exception;
    T visit(NeqNode node)        throws Exception;
    T visit(LtNode node)         throws Exception;
    T visit(GtNode node)         throws Exception;
    T visit(LeNode node)         throws Exception;
    T visit(GeNode node)         throws Exception;
    T visit(AndNode node)        throws Exception;
    T visit(OrNode node)         throws Exception;
    T visit(ConsExpr node)       throws Exception;
    T visit(NilExpr node)        throws Exception;
    T visit(NilqNode node)       throws Exception;
    T visit(HeadExpr node)       throws Exception;
    T visit(TailNode node)       throws Exception;
    T visit(NewExpr node)        throws Exception;
    T visit(IntTypeNode node)    throws Exception;
    T visit(BoolTypeNode node)   throws Exception;
    T visit(CharTypeNode node)   throws Exception;
    T visit(ArrayTypeNode node)  throws Exception;
    T visit(ListTypeNode node)   throws Exception;
}
