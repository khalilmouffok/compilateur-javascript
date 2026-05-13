package AST;

import java.util.List;

public class MethodCall extends ExpressionA {
    public ExpressionA target;
    public String method;
    public List<ExpressionA> args;

    public MethodCall(ExpressionA target, String method, List<ExpressionA> args) {
        this.target = target;
        this.method = method;
        this.args = args;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(target).append(".").append(method).append("(");
        for (int i = 0; i < args.size(); i++) {
            if (i > 0) sb.append(", ");
            sb.append(args.get(i));
        }
        sb.append(")");
        return sb.toString();
    }

    public String toAssembly() {
        StringBuilder sb = new StringBuilder();
        sb.append(target.toAssembly());
        sb.append("Copy\n");
        sb.append("GetObj ").append(method).append("\n");
        sb.append("StCall\n");
        sb.append("Swap\n");
        sb.append("SetIn this\n");
        for (int i = args.size() - 1; i >= 0; i--) {
            sb.append(args.get(i).toAssembly());
            sb.append("SetArg\n");
        }
        sb.append("Call\n");
        return sb.toString();
    }
}
