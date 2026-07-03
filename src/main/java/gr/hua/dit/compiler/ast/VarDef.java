package gr.hua.dit.compiler.ast;

import java.util.ArrayList;
import java.util.List;

import gr.hua.dit.compiler.visitors.Visitor;

/**
 * Represents a variable definition node in the AST
 * A definition can have one or more variables of the same type
 * (e.g. int x, y, x)
 */
public class VarDef extends ASTNode {
    private TypeNode type;          // int, char, bool
    private List<String> varNames;  // variable names

    public VarDef(TypeNode type, List<String> varNames) {
        this.type = type;
        this.varNames = varNames;
    }

    public TypeNode getType() { return type; }

    public List<String> getVarNames() {
        if (varNames == null) {
            varNames = new ArrayList<>();
        }
        return varNames;
    }

    @Override
    public <T> T accept(Visitor<T> v) throws Exception {
        return v.visit(this);
    }
}
