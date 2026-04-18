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
        sb.append("StCall\n");
        for (ExpressionA arg : args) {
            sb.append(arg.toAssembly());
            sb.append("SetArg\n");
        }
        sb.append("Call ").append(name).append("\n");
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
