package AST;

import java.util.List;

public class NewObj extends ExpressionA {
    public String className;
    public List<ExpressionA> args;

    public NewObj(String className, List<ExpressionA> args) {
        this.className = className;
        this.args = args;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("new ");
        sb.append(className).append("(");
        for (int i = 0; i < args.size(); i++) {
            if (i > 0) sb.append(", ");
            sb.append(args.get(i));
        }
        sb.append(")");
        return sb.toString();
    }

    public String toAssembly() {
        StringBuilder sb = new StringBuilder();
        sb.append("GetVar ").append(className).append("\n");
        sb.append("GetObj prototype\n");
        sb.append("FrmPrt\n");
        for (ExpressionA arg : args) {
            sb.append(arg.toAssembly());
            sb.append("Drop\n");
        }
        return sb.toString();
    }
}
