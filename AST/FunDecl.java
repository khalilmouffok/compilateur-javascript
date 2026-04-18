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

    private static int counter = 0;

    public String toAssembly() {
        int id = counter++;
        String lFun = "L_fun_" + id;
        String lEnd = "L_endfun_" + id;
        StringBuilder sb = new StringBuilder();
        sb.append("NewClot ").append(lFun).append("\n");
        sb.append("SetVar ").append(name).append("\n");
        sb.append("Jump ").append(lEnd).append("\n");
        sb.append(lFun).append(":\n");
        for (String p : params) {
            sb.append("DclArg ").append(p).append("\n");
        }
        sb.append(body.toAssembly());
        sb.append("CsteNb 0.0\n");
        sb.append("Return\n");
        sb.append(lEnd).append(":\n");
        return sb.toString();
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
