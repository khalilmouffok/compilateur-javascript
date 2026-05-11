package AST;

import java.util.List;

public class FunExpr extends ExpressionA {
    public List<String> params;
    public CommandA body;

    public FunExpr(List<String> params, CommandA body) {
        this.params = params;
        this.body = body;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("function(");
        for (int i = 0; i < params.size(); i++) {
            if (i > 0) sb.append(", ");
            sb.append(params.get(i));
        }
        sb.append(") { ").append(body).append(" }");
        return sb.toString();
    }
}
