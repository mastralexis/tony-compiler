package gr.hua.dit.compiler.visitors;

import java.util.List;

import gr.hua.dit.compiler.ast.*;

public class ASTPrintVisitor implements Visitor<Void> {
    // the indent of the current scope (it is going to get updated everytime it enters and gets out of a scope
    private String currentIndent = "";  

    private void increaseIndent() { currentIndent += "  ";}
    private void decreaseIndent() { currentIndent = currentIndent.substring(0, currentIndent.length());}

    @Override
    public Void visit(Program node) throws Exception {
        FuncDef mainFunc = node.getMainFunction();
        System.out.println(currentIndent + "Program");
        increaseIndent();

            if (mainFunc != null) mainFunc.accept(this);

        decreaseIndent();
        return null;
    }
    @Override
    public Void visit(FuncDef node) throws Exception {
        System.out.println(currentIndent + "Function Definition");
        increaseIndent();

            if (node.getHeader() != null) node.getHeader().accept(this);
            for (ASTNode n : node.getLocalDefs()) if (n != null) n.accept(this);
            for (Stmt s : node.getStatements()) if (s != null) s.accept(this);

        decreaseIndent();
        return null;
    }
    @Override
    public Void visit(FuncDecl node) throws Exception {
        System.out.println(currentIndent);
        increaseIndent();

            if (node.getHeader() != null) node.getHeader().accept(this);

        decreaseIndent();
        return null;
    }
    @Override
    public Void visit(Header node) throws Exception {
        System.out.println(currentIndent + "Header: " + node.getName());
        increaseIndent();

            if (node.getReturnType() != null) {
                node.getReturnType().accept(this);
            }
            if (node.getFormals() != null && !node.getFormals().isEmpty()) {
                for (Formal formal : node.getFormals()) {
                    if (formal != null) 
                        formal.accept(this);
                }
            }

        decreaseIndent();
        return null;
    }
    @Override
    public Void visit(Formal node) throws Exception {
        String refString = node.isReference() ? "ref(" : "";
        String closing = node.isReference() ? ")" : "";
        String vars = (node.getVariableNames() != null) ? String.join(", ", node.getVariableNames()) : "";
        System.out.print(currentIndent + refString + vars + closing);
        if (node.getType() != null) { 
            System.out.print(" : ");
            String temp = currentIndent;
            currentIndent = "";
            node.getTypeNode().accept(this);
            currentIndent = temp;
        }
        System.out.println();
        return null;
    }
    @Override
    public Void visit(VarDef node) throws Exception {
        System.out.print(currentIndent + "var: ");
        if (node.getVarNames() != null) {
            System.out.print(String.join(", ", node.getVarNames()));
        } 
        if (node.getType() != null) {
            System.out.print(" : ");
            String temp = currentIndent;
            currentIndent = "";
            node.getType().accept(this);
            currentIndent = temp;
        }
        System.out.println();
        return null;
    }
    @Override
    public Void visit(CallStmt node) throws Exception {
        if (node.getCall() != null) node.getCall().accept(this);
        return null;
    }
    @Override
    public Void visit(ReturnStmt node) throws Exception {
        System.out.println(currentIndent + "return");
        if (node.getE() != null) { increaseIndent(); node.getE().accept(this); decreaseIndent(); }
        return null;
    }
    @Override
    public Void visit(ForStmt node) throws Exception {
        System.out.println(currentIndent + "for");

        if (node.getInit() != null && !node.getInit().isEmpty()) {
            System.out.println(currentIndent + "init:");
            increaseIndent();
            for (Stmt stmt : node.getInit()) if (stmt != null) stmt.accept(this);
            decreaseIndent();
        }

        if (node.getCond() != null) {
            System.out.println(currentIndent + "cond:");
            increaseIndent();
            node.getCond().accept(this);
            decreaseIndent();
        }

        if (node.getStep() != null && !node.getStep().isEmpty()) {
            System.out.println(currentIndent + "step:");
            increaseIndent();
            for (Stmt stmt : node.getStep()) if (stmt != null) stmt.accept(this);
            decreaseIndent();
        }

        if (node.getBody() != null && !node.getBody().isEmpty()) {
            System.out.println(currentIndent + "body:");
            increaseIndent();
            for (Stmt stmt : node.getBody()) if (stmt != null) stmt.accept(this);
            decreaseIndent();
        }
        return null;
    }
    @Override
    public Void visit(CallExpr node) throws Exception {
        System.out.println(currentIndent + "call: " + node.getId());
        if (node.getArgs() != null && !node.getArgs().isEmpty()) {
            increaseIndent();
            for (Expr arg : node.getArgs()) {
                if (arg != null) arg.accept(this);
            }
            decreaseIndent();
        }
        return null;
    }
    @Override
    public Void visit(ArrayAccessExpr node) throws Exception {
        System.out.println(currentIndent + "[]");
        increaseIndent();

            if (node.getArray() != null) {
                node.getArray().accept(this);
            }
            if (node.getIndex() != null) {
                node.getIndex().accept(this);
            }

        decreaseIndent();
        return null;
    }
    @Override
    public Void visit(UnaryPlusNode node) throws Exception {
        System.out.println(currentIndent + "(+)");
        if (node.getE() != null) { increaseIndent(); node.getE().accept(this); decreaseIndent(); }
        return null;
    }
    @Override
    public Void visit(UnaryMinusNode node) throws Exception {
        System.out.println(currentIndent + "(-)");
        if (node.getE() != null) { increaseIndent(); node.getE().accept(this); decreaseIndent(); }
        return null;
    }
    @Override
    public Void visit(NotNode node) throws Exception {
        System.out.println(currentIndent + "not");
        if (node.getE() != null) { increaseIndent(); node.getE().accept(this); decreaseIndent(); }
        return null;
    }
    @Override
    public Void visit(AddNode node) throws Exception {
        System.out.println(currentIndent + "(+)");
        increaseIndent();
            if (node.getE1() != null) node.getE1().accept(this);
            if (node.getE2() != null) node.getE2().accept(this);
        decreaseIndent();
        return null;
    }
    @Override
    public Void visit(SubNode node) throws Exception {
        System.out.println(currentIndent + "(-)");
        increaseIndent();
            if (node.getE1() != null) node.getE1().accept(this);
            if (node.getE2() != null) node.getE2().accept(this);
        decreaseIndent();
        return null;
    }
    @Override
    public Void visit(MultNode node) throws Exception {
        System.out.println(currentIndent + "(*)");
        increaseIndent();
            if (node.getE1() != null) node.getE1().accept(this);
            if (node.getE2() != null) node.getE2().accept(this);
        decreaseIndent();
        return null;
    }
    @Override
    public Void visit(DivNode node) throws Exception {
        System.out.println(currentIndent + "(/)");
        increaseIndent();
            if (node.getE1() != null) node.getE1().accept(this);
            if (node.getE2() != null) node.getE2().accept(this);
        decreaseIndent();
        return null;
    }
    @Override
    public Void visit(ModNode node) throws Exception {
        System.out.println(currentIndent + "(mod)");
        increaseIndent();
            if (node.getE1() != null) node.getE1().accept(this);
            if (node.getE2() != null) node.getE2().accept(this);
        decreaseIndent();
        return null;
    }
    @Override
    public Void visit(EqNode node) throws Exception {
        System.out.println(currentIndent + "(=)");
        increaseIndent();
            if (node.getE1() != null) node.getE1().accept(this);
            if (node.getE2() != null) node.getE2().accept(this);
        decreaseIndent();
        return null;
    }
    @Override
    public Void visit(NeqNode node) throws Exception {
        System.out.println(currentIndent + "(<>)");
        increaseIndent();
            if (node.getE1() != null) node.getE1().accept(this);
            if (node.getE2() != null) node.getE2().accept(this);
        decreaseIndent();
        return null;
    }
    @Override
    public Void visit(LtNode node) throws Exception {
        System.out.println(currentIndent + "(<)");
        increaseIndent();
            if (node.getE1() != null) node.getE1().accept(this);
            if (node.getE2() != null) node.getE2().accept(this);
        decreaseIndent();
        return null;
    }
    @Override
    public Void visit(GtNode node) throws Exception {
        System.out.println(currentIndent + "(>)");
        increaseIndent();
            if (node.getE1() != null) node.getE1().accept(this);
            if (node.getE2() != null) node.getE2().accept(this);
        decreaseIndent();
        return null;
    }
    @Override
    public Void visit(LeNode node) throws Exception {
        System.out.println(currentIndent + "(<=)");
        increaseIndent();
            if (node.getE1() != null) node.getE1().accept(this);
            if (node.getE2() != null) node.getE2().accept(this);
        decreaseIndent();
        return null;
    }
    @Override
    public Void visit(GeNode node) throws Exception {
        System.out.println(currentIndent + "(>=)");
        increaseIndent();
            if (node.getE1() != null) node.getE1().accept(this);
            if (node.getE2() != null) node.getE2().accept(this);
        decreaseIndent();
        return null;
    }
    @Override
    public Void visit(AndNode node) throws Exception {
        System.out.println(currentIndent + "(and)");
        increaseIndent();
            if (node.getE1() != null) node.getE1().accept(this);
            if (node.getE2() != null) node.getE2().accept(this);
        decreaseIndent();
        return null;
    }
    @Override
    public Void visit(OrNode node) throws Exception {
        System.out.println(currentIndent + "(or)");
        increaseIndent();
            if (node.getE1() != null) node.getE1().accept(this);
            if (node.getE2() != null) node.getE2().accept(this);
        decreaseIndent();
        return null;
    }
    @Override
    public Void visit(IfStmt node) throws Exception {
        System.out.println(currentIndent + "if");
        increaseIndent();
        
            if (node.getC() != null) {
                node.getC().accept(this);
            }
            
            if (node.getThenStmt() != null && !node.getThenStmt().isEmpty()) {
                for (Stmt stmt : node.getThenStmt()) {
                    if (stmt != null) stmt.accept(this);
                }
            }

        decreaseIndent();

        if (node.getElseStmt() != null) {
            System.out.println(currentIndent + "else");
            increaseIndent();

                Object elseBranch = node.getElseStmt();
                if (elseBranch instanceof ASTNode) {
                    ((ASTNode) elseBranch).accept(this);
                } else if (elseBranch instanceof List) {
                    for (Object o : (List<?>) elseBranch) {
                        if (o instanceof ASTNode) ((ASTNode) o).accept(this);
                    }
                }

            decreaseIndent();
        }
        return null;
    }
    @Override
    public Void visit(ConsExpr node) throws Exception {
        System.out.println(currentIndent + "(#)");
        increaseIndent();
            if (node.getE1() != null) node.getE1().accept(this);
            if (node.getE2() != null) node.getE2().accept(this);
        decreaseIndent();
        return null;
    }
    @Override
    public Void visit(NilqNode node) throws Exception {
        System.out.println(currentIndent + "(nil?)");
        increaseIndent();
            if (node.getE() != null) node.getE().accept(this);
        decreaseIndent();
        return null;
    }
    @Override
    public Void visit(HeadExpr node) throws Exception {
        System.out.println(currentIndent + "head");
        increaseIndent();
            if (node.getE() != null) node.getE().accept(this);
        decreaseIndent();
        return null;
    }
    @Override
    public Void visit(TailNode node) throws Exception {
        System.out.println(currentIndent + "tail");
        increaseIndent();
            if (node.getE() != null) node.getE().accept(this);
        decreaseIndent();
        return null;
    }
    @Override
    public Void visit(NewExpr node) throws Exception {
        System.out.println(currentIndent + "new");
        increaseIndent();
            if (node.getT() != null) {
                node.getT().accept(this);
                System.out.println();
            }
            if (node.getE() != null) {
                node.getE().accept(this);
            }
        decreaseIndent();
        return null;
    }
    @Override
    public Void visit(ArrayTypeNode node) throws Exception {
        if (node.getInnerType() != null) {
            node.getInnerType().accept(this);
        }
        System.out.print("[]");
        return null;
    }
    @Override
    public Void visit(ListTypeNode node) throws Exception {
        System.out.print(currentIndent + "list[");
        
        if (node.getInnerType() != null) {
            String temp = currentIndent;
            currentIndent = "";
            node.getInnerType().accept(this);
            currentIndent = temp;
        }
        
        System.out.print("]");
        return null;
    }

    @Override
    public Void visit(AssignStmt node) throws Exception {
        System.out.println(currentIndent + "(:=)");
        increaseIndent();
            if (node.getVar() != null) node.getVar().accept(this);
            if (node.getE() != null) node.getE().accept(this);
        decreaseIndent();
        return null;
    }

    @Override public Void visit(SkipStmt node) throws Exception { System.out.println(currentIndent + "skip"); return null; }
    @Override public Void visit(ExitStmt node) throws Exception { System.out.println(currentIndent + "exit"); return null; }
    @Override public Void visit(NilExpr node) throws Exception { System.out.println(currentIndent + "nil"); return null; }
    
    @Override public Void visit(IntConstExpr node) throws Exception { System.out.println(currentIndent + node.getValue()); return null; }
    @Override public Void visit(CharConstExpr node) throws Exception { System.out.println(currentIndent + "'" + node.getValue() + "'"); return null; }
    @Override public Void visit(StringConstExpr node) throws Exception { System.out.println(currentIndent + node.getValue()); return null; }
    @Override public Void visit(BoolConstExpr node) throws Exception { System.out.println(currentIndent + node.getValue()); return null; }
    @Override public Void visit(IdExpr node) throws Exception { System.out.println(currentIndent + node.getName()); return null; }

    @Override public Void visit(IntTypeNode node) throws Exception { System.out.print(currentIndent + "int"); return null; }
    @Override public Void visit(BoolTypeNode node) throws Exception { System.out.print(currentIndent + "bool"); return null; }
    @Override public Void visit(CharTypeNode node) throws Exception { System.out.print(currentIndent + "char"); return null; }


}
