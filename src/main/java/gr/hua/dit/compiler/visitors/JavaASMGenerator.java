package gr.hua.dit.compiler.visitors;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.Label;
import org.objectweb.asm.MethodVisitor;
import org.objectweb.asm.Opcodes;
import java.util.Arrays;

import gr.hua.dit.compiler.ast.*;
import gr.hua.dit.compiler.symbols.*;
import gr.hua.dit.compiler.types.*;

public class JavaASMGenerator extends AbstractVisitor<Void> {
    private ClassWriter cw;
    private MethodVisitor mv;
    private String className;
    private SymbolTable st;

    private Map<String, Integer> mL;
    private int counter = 1;
    private int newVar() { return counter++; }

    public JavaASMGenerator(String className, SymbolTable st) {
        this.className = className;
        this.st = st;
        this.mL = new HashMap<>();

        cw = new ClassWriter(ClassWriter.COMPUTE_FRAMES);
        cw.visit(
                Opcodes.V1_8,
                Opcodes.ACC_PUBLIC,
                className,
                null,
                "java/lang/Object",
                null);
    
        // init constructor
        mv = cw.visitMethod(
                Opcodes.ACC_PUBLIC,
                "<init>",
                "()V",
                null,
                null);
        
        // start generating the contructor
        mv.visitCode();
        mv.visitVarInsn(Opcodes.ALOAD, 0); // load this
        mv.visitMethodInsn(
                Opcodes.INVOKESPECIAL,
                "java/lang/Object",
                "<init>", 
                "()V",
                false); // call super()
        mv.visitInsn(Opcodes.RETURN); // add return
        mv.visitMaxs(10,10);
        mv.visitEnd(); // stop generating the default constructor
    }

    /**
     * Write the file
     * @param file The filename of the file to write
     * @throws IOException If something want wrong in {@link FileOutputStream}
     */
    public void writeClass(String file) throws IOException {
        FileOutputStream fos = new FileOutputStream(file);
        fos.write(cw.toByteArray());
        fos.close();
    }

    private String buildMethodDescriptor(String funcName) {
        SymbolEntry entry = st.lookupRec(funcName);
        
        if (entry == null || !(entry.getType() instanceof FuncType)) {
            return "()V";
        }
        
        FuncType type = (FuncType) entry.getType();
        StringBuilder desc = new StringBuilder("(");
        
        // Parse arguments
        for (Type argType : type.getArgs()) {
            desc.append(getDescriptorForType(argType));
        }
        desc.append(")");
        
        // Parse return type
        if (type.getResult().isPresent())  desc.append(getDescriptorForType(type.getResult().get()));
        else desc.append("V");

        return desc.toString();
    }

    /**
     * Translate AST types to JVM types
     */
    private String getDescriptorForType(Type t) {
        if (t.equals(BasicType.Int)) return "I";
        if (t.equals(BasicType.Bool)) return "Z";
        if (t.equals(BasicType.Char)) return "C";
        if (t instanceof ArrayType) return "[C";
        return "V";
    }

    /**
     * Depending of what is going to be stored
     * return ISTORE for primitives and ASTORE for references
     */
    private int getStoreOpCode(Type t) {
        if (t instanceof BasicType) return Opcodes.ISTORE;
        return Opcodes.ASTORE;
    }

    /**
     * Same as getStoreOpcode but for array assignments
     */
    private int getArrayStoreOpcode(Type t) {
        if (t.equals(BasicType.Char)) return Opcodes.CASTORE;
        if (t.equals(BasicType.Bool)) return Opcodes.CASTORE;
        return Opcodes.IASTORE;
    }

    /**
     * Get the correct return opcode based on the type
     */
    private int getReturnOpcode(Type t) {
        if (t == null)              return Opcodes.RETURN;
        if (t instanceof BasicType) return Opcodes.IRETURN;
        return Opcodes.ARETURN;
    }

    /**
     * Get the correct array load opcode based on the array's type
     */
    private int getArrayLoadOpcode(gr.hua.dit.compiler.types.Type t) {
        if (t instanceof gr.hua.dit.compiler.types.BasicType) {
            if (t.equals(BasicType.Char)) return Opcodes.CALOAD;
            if (t.equals(BasicType.Bool)) return Opcodes.BALOAD;
            return Opcodes.IALOAD;
        }
        return Opcodes.AALOAD;
    }

    /**
     * Get the correct JVM Primitive array type constant
     */
    private int getPrimitiveArrayType(Type t) {
        if (t.equals(BasicType.Char)) return Opcodes.T_CHAR;
        if (t.equals(BasicType.Bool)) return Opcodes.T_BOOLEAN;
        return Opcodes.T_INT;
    }

    /**
     * Check if a function name is from the Tony built in functions
     */
    private boolean isStandardLibraryFunction(String name) {
        return Arrays.asList("puti", "putb", "putc", "puts", "geti", "getb", "getc", "gets", 
                                       "abs", "ord", "chr", "strlen", "strcmp", "strcpy", "strcat").contains(name);
    }

    /**
     * Get the correct load opcode based on the variable's type
     * ILOAD for primitives and ALOAD for references
     */
    private int getLoadOpcode(Type t) {
        if (t instanceof BasicType) {
            return Opcodes.ILOAD;
        }
        return Opcodes.ALOAD;
    }

    /**
     * Just call the accept method of main()
     */
    @Override
    public Void visit(Program node) throws Exception {
        node.getMainFunction().accept(this);
        return null;
    }

    @Override
    public Void visit(FuncDef node) throws Exception {
        String funcName = node.getHeader().getName();
        boolean isMain = funcName.equals("main");
        String descriptor = isMain ? "([Ljava/lang/String;)V" : buildMethodDescriptor(funcName);

        // save the previous state
        MethodVisitor previousMv = this.mv;
        Map<String, Integer> prevLocals = this.mL;
        int prevCounter = this.counter;

        // reset the state
        this.mL = new HashMap<>();
        this.counter = isMain ? 1 : 0;  // main uses local variable slot 0 for String[] args
        // enter scope
        st.pushScope(node.getLocalScope());

        // open JVM method
        this.mv = cw.visitMethod(Opcodes.ACC_PUBLIC + Opcodes.ACC_STATIC, funcName, descriptor, null, null);
        this.mv.visitCode();
 
        // visit header
        if (node.getHeader() != null) node.getHeader().accept(this);

        // visit all the variables
        for (ASTNode def : node.getLocalDefs()) {
            if (def instanceof VarDef) def.accept(this);
        }
        // visit the statements to insert the bytecode instructions
        for (Stmt stmt : node.getStatements()) {
            if (stmt != null) stmt.accept(this);
        }
        // if it's a void function insert the return instruction
        if (isMain || node.getHeader().getReturnType().isEmpty()) {
            this.mv.visitInsn(Opcodes.RETURN); 
        }
        // calculate the memory and close the main method 
        this.mv.visitMaxs(0, 0);
        this.mv.visitEnd();

        // check for other functions inside main to do the same thing as before
        for (ASTNode def : node.getLocalDefs()) {
            if (def instanceof FuncDef || def instanceof FuncDecl) def.accept(this);
        }

        // restore prev state and exit scope
        st.closeScope();
        this.mv = previousMv;
        this.mL = prevLocals;
        this.counter = prevCounter;
        return null;
    }

    /**
     * Just skip it
     */
    @Override
    public Void visit(FuncDecl node) throws Exception {
        return null;
    }

    /**
     * Visit the parameters
     */
    @Override
    public Void visit(Header node) throws Exception {
        for (Formal f : node.getFormals()) f.accept(this);
        return null;
    }

    /**
     * Assigns a local variable slot index to every parameter and saves it in the map
     */
    @Override
    public Void visit(Formal node) throws Exception {
        for (String pName : node.getVariableNames()) mL.put(pName, newVar());
        return null;
    }

    /**
     * for every variable declered in the function
     * give it a new array index and save it to the map
     */
    @Override
    public Void visit(VarDef node) throws Exception {
        for (String vName : node.getVarNames()) mL.put(vName, newVar());
        return null;
    }

    /**
     * write the bytecode instructions assignment statements
     * both variable and array index assignment
     */
    @Override
    public Void visit(AssignStmt node) throws Exception {
        // for basic assignment
        if (node.getVar() instanceof IdExpr) {
            IdExpr idNode = (IdExpr) node.getVar();
            String varName = idNode.getName();
            node.getE().accept(this); // push the assigned value to the stack

            Integer slot = mL.get(varName);
            if (slot == null) {
                throw new Exception("Variable " + varName + " used without being assigned a slot");
            }
            // store the value in the local variable array
            mv.visitVarInsn(getStoreOpCode(idNode.getType()), slot);
        }
        // array assignment
        else if (node.getVar() instanceof ArrayAccessExpr) {
            ArrayAccessExpr arrNode = (ArrayAccessExpr) node.getVar();
            // visit nodes so they are saved in the stack like this  [ Array Reference, Index, Value ]
            arrNode.getArray().accept(this);
            arrNode.getIndex().accept(this);
            node.getE().accept(this);
            int opcode = getArrayStoreOpcode(arrNode.getType());
            mv.visitInsn(opcode);
        }
        return null;
    }

    /**
     * Visit call Expression
     */
    @Override
    public Void visit(CallStmt node) throws Exception {
        if (node.getCall() != null) node.getCall().accept(this);
        return null;
    }

    /**
     * push it to the stack and write the return opcode
     */
    @Override
    public Void visit(ReturnStmt node) throws Exception {
        if (node.getE() != null) {
            node.getE().accept(this); // push the return value to the stack
            mv.visitInsn(getReturnOpcode(node.getE().getType())); // write return instractuin
        }
        else {
            mv.visitInsn(Opcodes.RETURN);// write void return
        }
        return null;
    }

    /**
     * Evaluate condition, jump to ELSE if false
     * otherwise execute then block and skip the ELSE block
     */
    @Override
    public Void visit(IfStmt node) throws Exception {
        Label elseLabel = new Label();
        Label endLabel = new Label();
        // visit condition to push 1 or 0 for true and false respectively
        if (node.getC() != null) node.getC().accept(this);
        mv.visitJumpInsn(Opcodes.IFEQ, elseLabel); // if top of stack is 0 jump to else
        // write then block instructions
        if (node.getThenStmt() != null) {
            for (Stmt s : node.getThenStmt()) 
                if (s != null) s.accept(this);
        }

        // skip the ELSE block by goto to the end
        mv.visitJumpInsn(Opcodes.GOTO, endLabel);

        // write the ELSE label and write ELSE block instructions
        mv.visitLabel(elseLabel);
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

        // write the END label
        mv.visitLabel(endLabel);
        return null;
    }

    /**
     * Writes the bytecode for a For loop
     * Evaluates initialization, plants a start label, checks the condition
     * executes the body and step, and unconditionally jumps back to the start
     */
    @Override
    public Void visit(ForStmt node) throws Exception {
        Label startLabel = new Label();
        Label endLabel   = new Label();
        // loop init
        if (node.getInit() != null) for (Stmt s : node.getInit()) if (s != null) s.accept(this);

        // write START label
        mv.visitLabel(startLabel);

        // condition
        if (node.getCond() != null) {
            node.getCond().accept(this);           // push 1 or 0
            mv.visitJumpInsn(Opcodes.IFEQ, endLabel); // if not equal to false jump out
        }
        // loop bodu
        if (node.getBody() != null) {
            for (Stmt s : node.getBody()) if (s!=null) s.accept(this);
        }
        // step
        if (node.getStep() != null) {
            for (Stmt s : node.getStep()) if (s!=null) s.accept(this);
        }
        mv.visitJumpInsn(Opcodes.GOTO, startLabel);// write jump back to start
        mv.visitLabel(endLabel); // write end label
        return null;
    }

    /**
     * Add code for built in functions or user defined functions
     */
    @Override
    public Void visit(CallExpr node) throws Exception {
        String funcName = node.getId();
        // push all arguments
        if (node.getArgs() != null) { for (Expr arg : node.getArgs()) if (arg!=null) arg.accept(this); }
        String ownerClass = isStandardLibraryFunction(funcName) ? "gr/hua/dit/compiler/runtime/TonyStdLib" : this.className;
        mv.visitMethodInsn(Opcodes.INVOKESTATIC, ownerClass, funcName, buildMethodDescriptor(funcName), false); // call the function
        return null;
    }

    /**
     * Push the array reference and index to the stack
     * then execute the array load instruction to leave the value on the stack
     */
    @Override
    public Void visit(ArrayAccessExpr node) throws Exception {
        if (node.getArray() != null) node.getArray().accept(this);
        if (node.getIndex() != null) node.getIndex().accept(this);
        mv.visitInsn(getArrayLoadOpcode(node.getType()));
        return null;
    }

    /**
     * Push the the number of the expression to the stack
     */
    @Override
    public Void visit(UnaryPlusNode node) throws Exception {
        if (node.getE() != null) node.getE().accept(this);
        return null;
    }

    /**
     * Push the the number of the expression to the stack
     * and changes the number to negative
     */
    @Override
    public Void visit(UnaryMinusNode node) throws Exception {
        if (node.getE() != null) node.getE().accept(this);
        mv.visitInsn(Opcodes.INEG);
        return null;
    }

    /**
     * Push the boolean expression result into the stack and use the 
     * IXOR to flip the bit
     */
    @Override
    public Void visit(NotNode node) throws Exception {
        if (node.getE() != null) node.getE().accept(this);
        mv.visitInsn(Opcodes.ICONST_1);
        mv.visitInsn(Opcodes.IXOR);
        return null;
    }

    /**
     * Push left and right expressions into the stack 
     * and write the add instruction
     */
    @Override
    public Void visit(AddNode node) throws Exception {
        if (node.getE1() != null) node.getE1().accept(this);
        if (node.getE2() != null) node.getE2().accept(this);
        mv.visitInsn(Opcodes.IADD);
        return null;
    }

    /**
     * Push left and right expressions into the stack 
     * and write the subtract instruction
     */
    @Override
    public Void visit(SubNode node) throws Exception {
        if (node.getE1() != null) node.getE1().accept(this);
        if (node.getE2() != null) node.getE2().accept(this);
        mv.visitInsn(Opcodes.ISUB);
        return null;
    }

    /**
     * Push left and right expressions into the stack 
     * and write the multiplication instrumentation
     */
    @Override
    public Void visit(MultNode node) throws Exception {
        if (node.getE1() != null) node.getE1().accept(this);
        if (node.getE2() != null) node.getE2().accept(this);
        mv.visitInsn(Opcodes.IMUL);
        return null;
    }

    /**
     * Push left and right expressions into the stack 
     * and write the division instrumentation
     */
    @Override
    public Void visit(DivNode node) throws Exception {
        if (node.getE1() != null) node.getE1().accept(this);
        if (node.getE2() != null) node.getE2().accept(this);
        mv.visitInsn(Opcodes.IDIV);
        return null;
    }

    /**
     * Push left and right expressions into the stack 
     * and write the remainder instrumentation
     */
    @Override
    public Void visit(ModNode node) throws Exception {
        if (node.getE1() != null) node.getE1().accept(this);
        if (node.getE2() != null) node.getE2().accept(this);
        mv.visitInsn(Opcodes.IREM);
        return null;
    }

    /**
     * Compare two values.
     * Leaves 1 on the stack if they are equal
     * 0 otherwise
     */
    @Override
    public Void visit(EqNode node) throws Exception {
        Label trueLabel = new Label();
        Label endLabel  = new Label();
        if (node.getE1() != null) node.getE1().accept(this);
        if (node.getE2() != null) node.getE2().accept(this);
        mv.visitJumpInsn(Opcodes.IF_ICMPEQ, trueLabel);// jump if equal
        mv.visitInsn(Opcodes.ICONST_0);// false branch
        mv.visitJumpInsn(Opcodes.GOTO, endLabel);
        mv.visitLabel(trueLabel);
        mv.visitInsn(Opcodes.ICONST_1); // trur branch
        mv.visitLabel(endLabel);
        return null;
    }

    /**
     * Compare two values.
     * Leaves 1 on the stack if they are not equal
     * 0 otherwise
     */
    @Override
    public Void visit(NeqNode node) throws Exception {
        Label trueLabel = new Label();
        Label endLabel = new Label();
        if (node.getE1() != null) node.getE1().accept(this);
        if (node.getE2() != null) node.getE2().accept(this);
        mv.visitJumpInsn(Opcodes.IF_ICMPNE, trueLabel); // jump if not equal
        mv.visitInsn(Opcodes.ICONST_0); // false branch
        mv.visitJumpInsn(Opcodes.GOTO, endLabel);
        mv.visitLabel(trueLabel);
        mv.visitInsn(Opcodes.ICONST_1); // true branch
        mv.visitLabel(endLabel);
        return null;
    }

    /**
     * Compare two values.
     * Leaves 1 on the stack if left is less then right
     * 0 otherwise
     */
    @Override
    public Void visit(LtNode node) throws Exception {
        Label trueLabel = new Label();
        Label endLabel = new Label();
        if (node.getE1() != null) node.getE1().accept(this);
        if (node.getE2() != null) node.getE2().accept(this);
        mv.visitJumpInsn(Opcodes.IF_ICMPLT, trueLabel); // jump if Less Than
        mv.visitInsn(Opcodes.ICONST_0);
        mv.visitJumpInsn(Opcodes.GOTO, endLabel);
        mv.visitLabel(trueLabel);
        mv.visitInsn(Opcodes.ICONST_1);
        mv.visitLabel(endLabel);
        return null;
    }

    /**
     * Compare two values.
     * Leaves 1 on the stack if right is less then left
     * 0 otherwise
     */
    @Override
    public Void visit(GtNode node) throws Exception {
        Label trueLabel = new Label();
        Label endLabel = new Label();

        if (node.getE1() != null) node.getE1().accept(this);
        if (node.getE2() != null) node.getE2().accept(this);
        mv.visitJumpInsn(Opcodes.IF_ICMPGT, trueLabel); // jump if Greater Than
        mv.visitInsn(Opcodes.ICONST_0);
        mv.visitJumpInsn(Opcodes.GOTO, endLabel);
        mv.visitLabel(trueLabel);
        mv.visitInsn(Opcodes.ICONST_1);
        mv.visitLabel(endLabel);
        return null;
    }

    /**
     * Compare two values.
     * Leaves 1 on the stack if left is less equal right
     * 0 otherwise
     */
    @Override
    public Void visit(LeNode node) throws Exception {
        Label trueLabel = new Label();
        Label endLabel = new Label();
        if (node.getE1() != null) node.getE1().accept(this);
        if (node.getE2() != null) node.getE2().accept(this);
        mv.visitJumpInsn(Opcodes.IF_ICMPLE, trueLabel); // jump if Less than or Equal
        mv.visitInsn(Opcodes.ICONST_0);
        mv.visitJumpInsn(Opcodes.GOTO, endLabel);
        mv.visitLabel(trueLabel);
        mv.visitInsn(Opcodes.ICONST_1);
        mv.visitLabel(endLabel);
        return null;
    }

    /**
     * Compare two values.
     * Leaves 1 on the stack if right is less equal left
     * 0 otherwise
     */
    @Override
    public Void visit(GeNode node) throws Exception {
        Label trueLabel = new Label();
        Label endLabel = new Label();
        if (node.getE1() != null) node.getE1().accept(this);
        if (node.getE2() != null) node.getE2().accept(this);
        mv.visitJumpInsn(Opcodes.IF_ICMPGE, trueLabel); // jump if Greater than or Equal
        mv.visitInsn(Opcodes.ICONST_0);
        mv.visitJumpInsn(Opcodes.GOTO, endLabel);
        mv.visitLabel(trueLabel);
        mv.visitInsn(Opcodes.ICONST_1);
        mv.visitLabel(endLabel);
        return null;
    }

    /**
     * Evaluate the expressions on the stack and write the and instruction
     */
    @Override
    public Void visit(AndNode node) throws Exception {
        if (node.getE1() != null) node.getE1().accept(this);
        if (node.getE2() != null) node.getE2().accept(this);
        mv.visitInsn(Opcodes.IAND);
        return null;
    }

    /**
     * Evaluate the expressions on the stack and write the or instruction
     */
    @Override
    public Void visit(OrNode node) throws Exception {
        if (node.getE1() != null) node.getE1().accept(this);
        if (node.getE2() != null) node.getE2().accept(this);
        mv.visitInsn(Opcodes.IOR);
        return null;
    }

    /**
     * Pushes the element to add to the list
     * Pushes the list and calls TonyStdLib.cons()
     */
    @Override
    public Void visit(ConsExpr node) throws Exception {
        if (node.getE1() != null) node.getE1().accept(this);// push element
        if (node.getE2() != null) node.getE2().accept(this);// push list
        mv.visitMethodInsn(
                Opcodes.INVOKESTATIC,
                "gr/hua/dit/compiler/runtime/TonyStdLib",
                "cons",
                "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;",
                false);
        return null;
    }

    /**
     * Pushes the list, calls TonyStdLib.isNil(), leaves boolean on stack
     */
    @Override
    public Void visit(NilqNode node) throws Exception {
        if (node.getE() != null) node.getE().accept(this);
        mv.visitMethodInsn(
                Opcodes.INVOKESTATIC,
                "gr/hua/dit/compiler/runtime/TonyStdLib",
                "isNil", 
                "(Ljava/lang/Object;)Z", 
                false);
        return null;
    }

    /**
     * Evaluate the expression to be added to the list and call head function from TonyStdLib
     */
    @Override
    public Void visit(HeadExpr node) throws Exception {
        if (node.getE() != null) node.getE().accept(this);
        mv.visitMethodInsn(Opcodes.INVOKESTATIC,
                "gr/hua/dit/compiler/runtime/TonyStdLib",
                "head",
                "(Ljava/lang/Object;)Ljava/lang/Object;",
                false);
        return null;
    }

    /**
     * Evaluate the expression to 
     */
    @Override
    public Void visit(TailNode node) throws Exception {
        if (node.getE() != null) node.getE().accept(this);
        mv.visitMethodInsn(Opcodes.INVOKESTATIC,
                "gr/hua/dit/compiler/runtime/TonyStdLib", 
                "tail",
                "(Ljava/lang/Object;)Ljava/lang/Object;",
                false);
        return null;
    }

    /**
     * Evaluates the size of the array, pushes it to the stack
     * and allocates a new array in memory
     */
    @Override
    public Void visit(NewExpr node) throws Exception {
        if (node.getE() != null) node.getE().accept(this);
        mv.visitIntInsn(Opcodes.NEWARRAY, getPrimitiveArrayType(node.getType()));
        return null;
    }

    @Override
    public Void visit(ExitStmt node) throws Exception {
        mv.visitInsn(Opcodes.ICONST_0); // push the exit code
        mv.visitMethodInsn(Opcodes.INVOKESTATIC, "java/lang/System", "exit", "(I)V", false);
        return null;
    }

    /**
     * Dont generate bytecode instructions
     */
    @Override
    public Void visit(SkipStmt node) throws Exception {
        return null;
    }

    /**
     * Pushes an int constant to the stack
     * Uses 1-byte instructions for value (0-5),
     * and safaly falls back to BIPUSH, SIPUSH, LDC for larger numbers
     */
    @Override
    public Void visit(IntConstExpr node) throws Exception {
        int val = node.getValue();
        switch (val) {
            case 0: mv.visitInsn(Opcodes.ICONST_0); break;
            case 1: mv.visitInsn(Opcodes.ICONST_1); break;
            case 2: mv.visitInsn(Opcodes.ICONST_2); break;
            case 3: mv.visitInsn(Opcodes.ICONST_3); break;
            case 4: mv.visitInsn(Opcodes.ICONST_4); break;
            case 5: mv.visitInsn(Opcodes.ICONST_5); break;
            default:
                if (val >= Byte.MIN_VALUE && val <= Byte.MAX_VALUE) {
                    mv.visitIntInsn(Opcodes.BIPUSH, val);
                }
                else if (val >= Short.MIN_VALUE && val <= Short.MAX_VALUE) {
                    mv.visitIntInsn(Opcodes.SIPUSH, val);
                }
                else {
                    mv.visitLdcInsn(val);
                }
        }
        return null;
    }

    /**
     * Pushes a char into the stack
     */
    @Override
    public Void visit(CharConstExpr node) throws Exception {
        mv.visitLdcInsn((int) node.getValue());
        return null;
    }

    /**
     * Pushes a string into the stack
     */
    @Override
    public Void visit(StringConstExpr node) throws Exception {
        mv.visitLdcInsn(node.getValue()); // push the string
        // convert it into char array
        mv.visitMethodInsn(
                Opcodes.INVOKEVIRTUAL,
                "java/lang/String", 
                "toCharArray",
                "()[C",
                false);
        return null;
    }

    /**
     * Pushes a boolean constant (0 or 1) into the stack
     */
    @Override
    public Void visit(BoolConstExpr node) throws Exception {
        if (node.getValue()) mv.visitInsn(Opcodes.ICONST_1);
        else mv.visitInsn(Opcodes.ICONST_0);
        return null;
    }

    /**
     * Loads a variable's value from the local variable array into the stack
     * Looks up the slot index in the mL map
     */
    @Override
    public Void visit(IdExpr node) throws Exception {
        String vName = node.getName();
        Integer slot = mL.get(vName);
        if (slot == null) throw new Exception("Variable (" + vName + ") used before assignment");
        mv.visitVarInsn(getLoadOpcode(node.getType()), slot);
        return null;
    }

    /**
     * Pushes an empty list into the stack (null)
     */
    @Override
    public Void visit(NilExpr node) throws Exception {
        mv.visitInsn(Opcodes.ACONST_NULL);
        return null;
    }

    // Type nodes do not generate bytecode
    @Override public Void visit(IntTypeNode node) throws Exception   { return null; }
    @Override public Void visit(BoolTypeNode node) throws Exception  { return null; }
    @Override public Void visit(CharTypeNode node) throws Exception  { return null; }
    @Override public Void visit(ArrayTypeNode node) throws Exception { return null; }
    @Override public Void visit(ListTypeNode node) throws Exception  { return null; }
}
