package gr.hua.dit.compiler.visitors;

import java.util.List;

import gr.hua.dit.compiler.ast.*;
import gr.hua.dit.compiler.symbols.SymbolEntry;
import gr.hua.dit.compiler.symbols.SymbolTable;
import gr.hua.dit.compiler.types.*;
import gr.hua.dit.compiler.errors.*;

/**
 * The TypeChecker ensures type safety in the program
 * It requires the ScopeChecker to have run so it has access to the SymbolTable
 */
public class TypeChecker extends AbstractVisitor<Type> {

    private SymbolTable t;

    public TypeChecker(SymbolTable t) {
        this.t = t;
    }

    /**
     * The entry point of the type checking
     * It starts the traversal from the main function
     */
    @Override
    public Type visit(Program node) throws Exception {
        if (node.getMainFunction() != null) node.getMainFunction().accept(this);
        return null;
    }

    /**
     * Visits a function definition
     * It pushes the pre-built local scope into the symbol table, visits all local definitions
     * checks the statements, and then pops the scope
     */
    @Override
    public Type visit(FuncDef node) throws Exception {
        t.pushScope(node.getLocalScope());   // pushes the scope from FuncDef node made by the ScopeChecker

            // call accept for any nested function
            for (ASTNode def : node.getLocalDefs()) {
                if (def != null) def.accept(this);
            }

            // call accept for the code of the function
            for (Stmt stmt : node.getStatements()) {
                if (stmt != null) stmt.accept(this);
            }

        t.closeScope(); // pop the scope off the stack on exit
        return null;
    }

    /**
     * Return null because there is no expressions to check the type
     */
    @Override
    public Type visit(VarDef node) throws Exception {
        return null;
    }

    /**
     * Same as VarDef
     */
    @Override
    public Type visit(FuncDecl node) throws Exception {
        return null;
    }

    // ------------ Binary operation methods -----------------
    // Check if the two operands follow the rules
    @Override public Type visit(AddNode node)  throws Exception { return checkNumericOp(node.getE1(), node.getE2(), node); }
    @Override public Type visit(SubNode node)  throws Exception { return checkNumericOp(node.getE1(), node.getE2(), node); }
    @Override public Type visit(MultNode node) throws Exception { return checkNumericOp(node.getE1(), node.getE2(), node); }
    @Override public Type visit(DivNode node)  throws Exception { return checkNumericOp(node.getE1(), node.getE2(), node); }
    @Override public Type visit(ModNode node)  throws Exception { return checkNumericOp(node.getE1(), node.getE2(), node); }

    @Override public Type visit(EqNode node)   throws Exception { return checkRelationalOp(node.getE1(), node.getE2(), node); }
    @Override public Type visit(NeqNode node)  throws Exception { return checkRelationalOp(node.getE1(), node.getE2(), node); }
    @Override public Type visit(LtNode node)   throws Exception { return checkRelationalOp(node.getE1(), node.getE2(), node); }
    @Override public Type visit(GtNode node)   throws Exception { return checkRelationalOp(node.getE1(), node.getE2(), node); }
    @Override public Type visit(LeNode node)   throws Exception { return checkRelationalOp(node.getE1(), node.getE2(), node); }
    @Override public Type visit(GeNode node)   throws Exception { return checkRelationalOp(node.getE1(), node.getE2(), node); }

    @Override public Type visit(AndNode node) throws Exception { return checkLogicalOp(node.getE1(), node.getE2(), node); }
    @Override public Type visit(OrNode node)  throws Exception { return checkLogicalOp(node.getE1(), node.getE2(), node); }

    // ------- Constant Expressions ---------
    // Assign them there static semantic types and return it
    @Override public Type visit(IntConstExpr node) throws Exception  { node.setType(BasicType.Int); return BasicType.Int; }
    @Override public Type visit(BoolConstExpr node) throws Exception { node.setType(BasicType.Bool); return BasicType.Bool; }
    @Override public Type visit(CharConstExpr node) throws Exception { node.setType(BasicType.Char); return BasicType.Char; }

    @Override public Type visit(StringConstExpr node) throws Exception {
        Type t = new ArrayType(BasicType.Char);
        node.setType(t);
        return t;
    }

    @Override public Type visit(NilExpr node) throws Exception {
        Type t = new ListType(null); // nil is represented as an empty list of null type
        node.setType(t);
        return t;
    }


    /**
     * Validates an exit statement by checking if:
     *      It is inside a void procedure
     */
    @Override
    public Type visit(ExitStmt node) throws Exception {
        SymbolEntry expectedRet = t.lookupRec("@return_type");
        if (expectedRet != null && expectedRet.getType() != null) {
            throw new TypeException("Cannot use (exit) in a function that returns a value.", node);
        }
        return null;
    }

    // ---------- Unary Operation -----------
    // Evaluate the single child expression and enforce its type
    @Override
    public Type visit(UnaryPlusNode node) throws Exception {
        Type t = node.getE().accept(this); // get type of the constant in the unary expr
        // if it isnt int throw Exception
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
    public Type visit(NotNode node) throws Exception {
        Type t = node.getE().accept(this);
        // if expression in notnode isnt bool throw Exception
        if (t == null || !t.equals(BasicType.Bool)) {
            throw new TypeException("Operand of (not) must be a boolean", node);
        }
        node.setType(BasicType.Bool);
        return BasicType.Bool;
    }

    /**
     * Looks up a variable in the SymbolTable to find its type
     */
    @Override
    public Type visit(IdExpr node) throws Exception {
        SymbolEntry entry = t.lookupRec(node.getName());
        node.setType(entry.getType());
        return entry.getType();
    }

    /**
     * Validates a function call used as an expression by checking if:
     * the function exists in the Symbol Table,
     * the number and the types of provided arguments match the expected parameters,
     * a parameter is based by reference
     * @return The type of the value the function returns
     */
    @Override
    public Type visit(CallExpr node) throws Exception {
        SymbolEntry entry = t.lookupRec(node.getId()); // look up the scopes to find the function
        FuncType fType = (FuncType) entry.getType();        // extract the type from the function entry (cast to FuncType because SymbolTable return a generic Type)

        List<Type> expectedTypes = fType.getArgs();         // get types of all parameters
        List<Boolean> expectedRefs = fType.getRefs();       // if the types are references
        List<Expr> providedArgs = node.getArgs();           // get the actual parameters of the call

        // check if the arguments of the call is the same as the arguments of the function definition
        if (providedArgs.size() != expectedTypes.size()) {
            throw new SemanticException("Function " + node.getId() + " expects " + expectedTypes.size() + " arguments, got " + providedArgs.size(), node);
        }

        // for every argument
        for (int i = 0; i < providedArgs.size(); i++) {
            Expr arg = providedArgs.get(i);
            Type argType = arg.accept(this);

            // check if the type of the parameter is correct with the type of the definition
            if (argType == null || !argType.equals(expectedTypes.get(i))) {
                throw new TypeException("Type mismatch in argument " + (i + 1) + " of function " + node.getId() + ". Expected " + expectedTypes.get(i) + " but got " + argType, node);
            }

            // if the parameter is passed by reference
            if (expectedRefs.get(i)) {
                // check if its an L-value and not a constant
                if (!arg.isLValue()) {
                    throw new SemanticException("Argument " + (i + 1) + " of function " + node.getId() + " is passed by reference and must be an L-Value.", node);
                }
                // check if the ref was a string constant
                if (arg.isStringConstant()) {
                    throw new SemanticException("Argument " + (i + 1) + " of function " + node.getId() + " is passed by ref but refers to a constant string.", node);
                }
            }
        }

        // set return type to null if its a procedure
        if (!fType.getResult().isPresent()) {
            node.setType(null);
            return null;
        }

        // set type to whatevery it returns
        Type returnType = fType.getResult().get();
        node.setType(returnType);
        return returnType;
    }

    /**
     * Validates a function call used as a statement ( without assignment to anything ) by checking if:
     * the function call itself ... and the function doesnt return a anything
     */
    @Override
    public Type visit(CallStmt node) throws Exception {
        if (node.getCall() != null) {
            SymbolEntry entry = t.lookupRec(node.getCall().getId()); // get functions id in the symbol table to inspect its signature
            FuncType fType = (FuncType) entry.getType(); // extract the signature
            node.getCall().accept(this);              // visit the nested CallExpr to validate its arguments
            // checks if the CallStmt returns anything
            if (fType.getResult().isPresent()) {
                throw new SemanticException("Function calls used as standalone statements must not return a value", node);
            }
        }
        return null;
    }

    /**
     * Validates an assignment statement by visiting both left and right sides to evaluate their types and ensure that
     * The left side must be a valid memory location ( variable or array access ),
     * the left side cannot be an element of a constant string,
     * the left and right cannot be null
     * and finally the type of the left side must exactly be the type of the right side expression
     */
    @Override
    public Type visit(AssignStmt node) throws Exception {
        // check if assignment variable isnt an lvalue (for example 5:=x or f(x) := y)
        if (!node.getVar().isLValue())        throw new SemanticException("The expression before ':=' must be a valid L-Value", node);
        // check if the "variable" is a string ( for example "hello" := 'H')
        if (node.getVar().isStringConstant()) throw new SemanticException("Cannot assign a value to an element of a constant string", node);

        // evaluatges variable and expression to get there types
        Type varType = node.getVar().accept(this);
        Type eType = node.getE().accept(this);

        // they are not the same type throw an error
        if (varType == null || eType == null || !varType.equals(eType)) {
             throw new TypeException("Variable and expression must be of the same type. Got " + varType + " and " + eType, node);
        }
        return null;
    }

    /**
     * Validates accessing an element from an array
     * It checks if the index inside the brackets is an int
     * and that the variable being accessed is actually an array
     * @return resultType The base type of the array
     */
    @Override
    public Type visit(ArrayAccessExpr node) throws Exception {
        // get array and index types
        Type arrayType = node.getArray().accept(this);
        Type indexType = node.getIndex().accept(this);

        // if index isnt an int (array[true]) throw error
        if (!indexType.equals(BasicType.Int)) {
            throw new TypeException("Array index must be an integer", node);
        }
        // if the code tries to index something like isnt an array (like an int) throw error
        if (!(arrayType instanceof ArrayType)) {
            throw new TypeException("Expected an array type before []", node);
        }
        // bind the base type into the expr node and return it
        Type resultType = ((ArrayType) arrayType).getBaseType();
        node.setType(resultType);
        return resultType;
    }

    /**
     * Validates the creation of a new array
     * Checks if the size of the array is an int
     * @return resultType A new ArrayType containing the specified base type
     */
    @Override
    public Type visit(NewExpr node) throws Exception {
        // get the type of the size and check if it's not an int (new t["something"] throws error)
        Type sizeType = node.getE().accept(this);
        if (!sizeType.equals(BasicType.Int)) {
            throw new TypeException("Array size must be an integer", node);
        }

        // retrieves the base type from the typenode, save it as Type to the NewExpr node and return it
        Type resultType = new ArrayType(node.getT().getType());
        node.setType(resultType);
        return resultType;
    }

    /**
     * Validates the cons operator by
     * checking if the right operand is a list,
     * the left operand is not void
     * and the left operand must be the same type as the list's base type
     * @return resultType The resulting ListType
     */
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

    /**
     * Validates the nil? operand by checking that the operand is a list
     * @return a Boolean
     */
    @Override
    public Type visit(NilqNode node) throws Exception {
        Type listType = node.getE().accept(this);
        if (!(listType instanceof ListType)) throw new TypeException("nil? operator requires a list", node);

        node.setType(BasicType.Bool);
        return BasicType.Bool;
    }

    /**
     * Validates the head operand by checking if the operand is a list
     * and the list is not empty
     * @return The base type of the list
     */
    @Override
    public Type visit(HeadExpr node) throws Exception {
        Type listType = node.getE().accept(this);
        if (!(listType instanceof ListType)) throw new TypeException("head operator requires a list", node);

        Type base = ((ListType) listType).getBaseType();
        if (base == null) throw new SemanticException("head operator must not be called on an empty list", node);
        node.setType(base);
        return base;
    }

    /**
     * Validates the tail operand by checking if the operand is a list
     * and the list is not empty
     * @return listType The type of the list
     */
    @Override
    public Type visit(TailNode node) throws Exception {
        Type listType = node.getE().accept(this);
        if (!(listType instanceof ListType)) throw new TypeException("tail operator requires a list", node);
        
        Type base = ((ListType) listType).getBaseType();
        if (base == null) throw new SemanticException("tail operator must not be called on an empty list", node);
        node.setType(listType);
        return listType;
    }

    /**
     * Validates an If statement by checking if a condition evaluates to a boolean
     * Then visits all the statements inside the then adn else blocks
     */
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

    /**
     * Validates a for statement by visiting the init statements,
     * ensures if the loop condition evaluates to a bool and then visites the body
     */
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

    /**
     * Validates a return statement inside a function by checking if:
     *      it is inside the function scope
     *      isnt used inside a void procedure
     *      the return type is the same as in the expected function return type
     */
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

    /**
     * Validates arithmetic binary operations
     * Enforces that both child operands evaluate to integer types
     * @param e1 The left operand
     * @param e2 The right operand
     * @param node The parent expression node being evaluated
     * @return BasicType.Int If it was validated successfully
     * @throws SemanticException If an operand is void
     * @throws TypeException If type mismatch occurs
     */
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

    /**
     * Validates relational binary operations
     * Enforces type equivalence between operands and restricts operations exclusively to basic primitive types
     * @param e1 The left operand expression
     * @param e2 The right operand expression
     * @param node The parent expression node being evaluated
     * @return BasicType.Bool upon successful validation
     * @throws TypeException If operands lack type equivalence or are not basic types
     */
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

    /**
     * Validates logical binary operations
     * Enforces that both child operands evaluate strictly to boolean types
     * @param e1 The left operand expression
     * @param e2 The right operand expression
     * @param node The parent expression node being evaluated
     * @return BasicType.Bool upon successful validation
     */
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
}
