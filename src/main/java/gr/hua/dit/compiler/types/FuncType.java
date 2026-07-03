package gr.hua.dit.compiler.types;

import java.util.Collections;
import java.util.List;
import java.util.ArrayList;
import java.util.Optional;

public class FuncType extends Type {

    private List<Type> args;     // types of the parameters
    private List<Boolean> refs;  // tracks which params are refs
    private Optional<Type> res;  // return type

    public FuncType(List<Type> args, Type res) {
        this.args = args != null ? args : new ArrayList<>();
        this.res = Optional.ofNullable(res);
        this.refs = new ArrayList<>(Collections.nCopies(this.args.size(), false));
    }

    public FuncType(List<Type> args, Type res, List<Boolean> refs) {
        this.args = args != null ? args : new ArrayList<>();
        this.res = Optional.ofNullable(res);
        this.refs = refs != null ? refs : new ArrayList<>();
    }

    public List<Type> getArgs() { return args; }
    public Optional<Type> getResult() { return res; }
    public List<Boolean> getRefs() { return refs; }

    public boolean equals(Type t) {
        if (t instanceof FuncType) {
            FuncType that = (FuncType) t;

            if (this.args.size() != that.args.size()) return false;
            for (int i = 0; i < this.args.size(); i++) {
                if (!this.args.get(i).equals(that.args.get(i))) return false;
                if (this.refs.get(i) != that.refs.get(i)) return false; 
            }
            return this.res.equals(that.res);
        }
        return false;
    }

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
        sb.append(res.map(Type::toString).orElse("void"));
        return sb.toString();
    }
}

