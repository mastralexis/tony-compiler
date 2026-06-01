package gr.hua.dit.compiler.visitors;

import java.io.FileOutputStream;
import java.io.IOException;

import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.Label;
import org.objectweb.asm.MethodVisitor;
import org.objectweb.asm.Opcodes;

import gr.hua.dit.compiler.ast.*;
import gr.hua.dit.compiler.symbols.SymbolTable;

public class JavaASMGenerator extends AbstractVisitor<Void> {
    private ClassWriter cw;
    private MethodVisitor mv;
    private String className;
    private SymbolTable st;

    public JavaASMGenerator(String className, SymbolTable st) {
        this.className = className;
        this.st = st;

        cw = new ClassWriter(ClassWriter.COMPUTE_FRAMES);
        cw.visit(Opcodes.V1_8, Opcodes.ACC_PUBLIC, className, null, "java/lang/Object", null);
    
        // init constructor
        mv = cw.visitMethod(Opcodes.ACC_PUBLIC, "<init>", "()V", null, null);
        // start generating the contructor
        mv.visitCode();
        mv.visitVarInsn(Opcodes.ALOAD, 0); // load this
        mv.visitMethodInsn(Opcodes.INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false); // call super()
        mv.visitInsn(Opcodes.RETURN); // add return
        mv.visitMaxs(10,10);
        mv.visitEnd(); // stop generating the default constructor

        // start making the main function
        mv = cw.visitMethod(Opcodes.ACC_STATIC+ Opcodes.ACC_PUBLIC, "main", "([Ljava/lang/String;)V", null, null);
        mv.visitCode();
    }

    /**
     * Close the main method and write the file
     * @param file The filename of the file to write
     * @throws IOException If something want wrong in {@link FileOutputStream}
     */
    public void writeClass(String file) throws IOException {
        mv.visitInsn(Opcodes.RETURN);
        mv.visitMaxs(10,10);
        mv.visitEnd();
        FileOutputStream fos = new FileOutputStream(file);
        fos.write(cw.toByteArray());
        fos.close();
    }


    private int counter = 1;
    private int newVar() { return counter++; }

    @Override
    public Void visit(Program node) throws Exception {
        // TODO Auto-generated method stub
        return super.visit(node);
    }

    @Override
    public Void visit(FuncDef node) throws Exception {
        // TODO Auto-generated method stub
        return super.visit(node);
    }

    @Override
    public Void visit(FuncDecl node) throws Exception {
        // TODO Auto-generated method stub
        return super.visit(node);
    }

    @Override
    public Void visit(Header node) throws Exception {
        // TODO Auto-generated method stub
        return super.visit(node);
    }

    @Override
    public Void visit(Formal node) throws Exception {
        // TODO Auto-generated method stub
        return super.visit(node);
    }

    @Override
    public Void visit(VarDef node) throws Exception {
        // TODO Auto-generated method stub
        return super.visit(node);
    }

    @Override
    public Void visit(AssignStmt node) throws Exception {
        // TODO Auto-generated method stub
        return super.visit(node);
    }

    @Override
    public Void visit(CallStmt node) throws Exception {
        // TODO Auto-generated method stub
        return super.visit(node);
    }

    @Override
    public Void visit(ReturnStmt node) throws Exception {
        // TODO Auto-generated method stub
        return super.visit(node);
    }

    @Override
    public Void visit(IfStmt node) throws Exception {
        // TODO Auto-generated method stub
        return super.visit(node);
    }

    @Override
    public Void visit(ForStmt node) throws Exception {
        // TODO Auto-generated method stub
        return super.visit(node);
    }

    @Override
    public Void visit(CallExpr node) throws Exception {
        // TODO Auto-generated method stub
        return super.visit(node);
    }

    @Override
    public Void visit(ArrayAccessExpr node) throws Exception {
        // TODO Auto-generated method stub
        return super.visit(node);
    }

    @Override
    public Void visit(UnaryPlusNode node) throws Exception {
        // TODO Auto-generated method stub
        return super.visit(node);
    }

    @Override
    public Void visit(UnaryMinusNode node) throws Exception {
        // TODO Auto-generated method stub
        return super.visit(node);
    }

    @Override
    public Void visit(NotNode node) throws Exception {
        // TODO Auto-generated method stub
        return super.visit(node);
    }

    @Override
    public Void visit(AddNode node) throws Exception {
        // TODO Auto-generated method stub
        return super.visit(node);
    }

    @Override
    public Void visit(SubNode node) throws Exception {
        // TODO Auto-generated method stub
        return super.visit(node);
    }

    @Override
    public Void visit(MultNode node) throws Exception {
        // TODO Auto-generated method stub
        return super.visit(node);
    }

    @Override
    public Void visit(DivNode node) throws Exception {
        // TODO Auto-generated method stub
        return super.visit(node);
    }

    @Override
    public Void visit(ModNode node) throws Exception {
        // TODO Auto-generated method stub
        return super.visit(node);
    }

    @Override
    public Void visit(EqNode node) throws Exception {
        // TODO Auto-generated method stub
        return super.visit(node);
    }

    @Override
    public Void visit(NeqNode node) throws Exception {
        // TODO Auto-generated method stub
        return super.visit(node);
    }

    @Override
    public Void visit(LtNode node) throws Exception {
        // TODO Auto-generated method stub
        return super.visit(node);
    }

    @Override
    public Void visit(GtNode node) throws Exception {
        // TODO Auto-generated method stub
        return super.visit(node);
    }

    @Override
    public Void visit(LeNode node) throws Exception {
        // TODO Auto-generated method stub
        return super.visit(node);
    }

    @Override
    public Void visit(GeNode node) throws Exception {
        // TODO Auto-generated method stub
        return super.visit(node);
    }

    @Override
    public Void visit(AndNode node) throws Exception {
        // TODO Auto-generated method stub
        return super.visit(node);
    }

    @Override
    public Void visit(OrNode node) throws Exception {
        // TODO Auto-generated method stub
        return super.visit(node);
    }

    @Override
    public Void visit(ConsExpr node) throws Exception {
        // TODO Auto-generated method stub
        return super.visit(node);
    }

    @Override
    public Void visit(NilqNode node) throws Exception {
        // TODO Auto-generated method stub
        return super.visit(node);
    }

    @Override
    public Void visit(HeadExpr node) throws Exception {
        // TODO Auto-generated method stub
        return super.visit(node);
    }

    @Override
    public Void visit(TailNode node) throws Exception {
        // TODO Auto-generated method stub
        return super.visit(node);
    }

    @Override
    public Void visit(NewExpr node) throws Exception {
        // TODO Auto-generated method stub
        return super.visit(node);
    }

    @Override
    public Void visit(ExitStmt node) throws Exception {
        // TODO Auto-generated method stub
        return super.visit(node);
    }

    @Override
    public Void visit(SkipStmt node) throws Exception {
        // TODO Auto-generated method stub
        return super.visit(node);
    }

    @Override
    public Void visit(IntConstExpr node) throws Exception {
        // TODO Auto-generated method stub
        return super.visit(node);
    }

    @Override
    public Void visit(CharConstExpr node) throws Exception {
        // TODO Auto-generated method stub
        return super.visit(node);
    }

    @Override
    public Void visit(StringConstExpr node) throws Exception {
        // TODO Auto-generated method stub
        return super.visit(node);
    }

    @Override
    public Void visit(BoolConstExpr node) throws Exception {
        // TODO Auto-generated method stub
        return super.visit(node);
    }

    @Override
    public Void visit(IdExpr node) throws Exception {
        // TODO Auto-generated method stub
        return super.visit(node);
    }

    @Override
    public Void visit(NilExpr node) throws Exception {
        // TODO Auto-generated method stub
        return super.visit(node);
    }

    @Override
    public Void visit(IntTypeNode node) throws Exception {
        // TODO Auto-generated method stub
        return super.visit(node);
    }

    @Override
    public Void visit(BoolTypeNode node) throws Exception {
        // TODO Auto-generated method stub
        return super.visit(node);
    }

    @Override
    public Void visit(CharTypeNode node) throws Exception {
        // TODO Auto-generated method stub
        return super.visit(node);
    }

    @Override
    public Void visit(ArrayTypeNode node) throws Exception {
        // TODO Auto-generated method stub
        return super.visit(node);
    }

    @Override
    public Void visit(ListTypeNode node) throws Exception {
        // TODO Auto-generated method stub
        return super.visit(node);
    }
}
