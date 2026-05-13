package gr.hua.dit.compiler.types;

import java.util.Collections;
import java.util.List;
import java.util.ArrayList;

public class FuncType extends Type {

    private List<Type> args;
    private Type res;
    private List<Boolean> refs; // to represent if an argument is a reference

    public FuncType(List<Type> args, Type res) {
        this.args = args;
        this.res = res;
        this.refs = new ArrayList<>(Collections.nCopies(args.size(), false)); // list of falses
    }

    public FuncType(List<Type> args, Type res, List<Boolean> refs) {
        this.args = args;
        this.refs = refs;
        this.res = res;
    }

    public boolean equals(Type t) {
        if (t instanceof FuncType) {
            FuncType that = (FuncType) t;

            if (this.args.size() != that.args.size()) return false;
            
            for (int i = 0; i < this.args.size(); i++) {
                if (!this.args.get(i).equals(that.args.get(i))) return false;
                if (this.refs.get(i) != that.refs.get(i)) return false; 
            }
            
            if (this.res == null && that.res == null) return true;
            if (this.res == null || that.res == null) return false;

            return this.res.equals(that.res);
        }
        return false;
    }

    public List<Type> getArgs() { return args; }
    public Type getResult() { return res; }
    public List<Boolean> getRefs() { return refs; }
    
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("(");
        if (args != null) {
            for (int i = 0; i < args.size(); i++) {
                sb.append(args.get(i).toString());
                if (i < args.size() - 1) sb.append(", ");
            }
        }
        sb.append(") -> ");
        sb.append(res != null ? res.toString() : "void");
        return sb.toString();
    }
}

