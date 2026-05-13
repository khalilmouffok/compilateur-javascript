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
}
