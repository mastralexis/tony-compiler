package gr.hua.dit.compiler.visitors;

import gr.hua.dit.compiler.ast.*;

/**
 * The core interface for the Visitor
 * @param <T> The return type of the visitor operations.
 */
public interface Visitor<T> {
    T visit(Program node);
    T visit(FuncDef node);
    T visit(FuncDecl node);
    T visit(Header node);
    T visit(Formal node);
    T visit(VarDef node);
    T visit(SkipStmt node);
    T visit(AssignStmt node);
    T visit(CallStmt node);
    T visit(ExitStmt node);
    T visit(ReturnStmt node);
    T visit(IfStmt node);
    T visit(ForStmt node);
    T visit(IntConstExpr node);
    T visit(CharConstExpr node);
    T visit(StringConstExpr node);
    T visit(BoolConstExpr node);
    T visit(IdExpr node);
    T visit(CallExpr node);
    T visit(ArrayAccessExpr node);
    T visit(UnaryPlusNode node);
    T visit(UnaryMinusNode node);
    T visit(NotNode node);
    T visit(AddNode node);
    T visit(SubNode node);
    T visit(MultNode node);
    T visit(DivNode node);
    T visit(ModNode node);
    T visit(EqNode node);
    T visit(NeqNode node);
    T visit(LtNode node);
    T visit(GtNode node);
    T visit(LeNode node);
    T visit(GeNode node);
    T visit(AndNode node);
    T visit(OrNode node);
    T visit(ConsExpr node);
    T visit(NilExpr node);
    T visit(NilqNode node);
    T visit(HeadExpr node);
    T visit(TailNode node);
    T visit(NewExpr node);
    T visit(IntTypeNode node);
    T visit(BoolTypeNode node);
    T visit(CharTypeNode node);
    T visit(ArrayTypeNode node);
    T visit(ListTypeNode node);
}
