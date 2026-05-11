package AST;

import java.util.List;

public class FunCall extends ExpressionA {
    public String name;
    public List<ExpressionA> args;

    public FunCall(String name, List<ExpressionA> args) {
        this.name = name;
        this.args = args;
    }

    public String toAssembly() {
        StringBuilder sb = new StringBuilder();
        sb.append("GetVar ").append(name).append("\n");
        sb.append("StCall\n");
        for (int i = args.size() - 1; i >= 0; i--) {
            sb.append(args.get(i).toAssembly());
            sb.append("SetArg\n");
        }
        sb.append("Call\n");
        return sb.toString();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(name);
        sb.append("(");
        for (int i = 0; i < args.size(); i++) {
            if (i > 0) sb.append(", ");
            sb.append(args.get(i));
        }
        sb.append(")");
        return sb.toString();
    }
}
