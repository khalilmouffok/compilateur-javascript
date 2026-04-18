package AST;

import java.util.List;

public class FunDecl extends CommandA {
    public String name;
    public List<String> params;
    public CommandA body;

    public FunDecl(String name, List<String> params, CommandA body) {
        this.name = name;
        this.params = params;
        this.body = body;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("function ");
        sb.append(name).append("(");
        for (int i = 0; i < params.size(); i++) {
            if (i > 0) sb.append(", ");
            sb.append(params.get(i));
        }
        sb.append(") { ").append(body).append(" }");
        return sb.toString();
    }
}
