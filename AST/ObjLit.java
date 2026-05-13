package AST;

import java.util.List;

public class ObjLit extends ExpressionA {
    public List<String> keys;
    public List<ExpressionA> values;

    public ObjLit(List<String> keys, List<ExpressionA> values) {
        this.keys = keys;
        this.values = values;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("{");
        for (int i = 0; i < keys.size(); i++) {
            if (i > 0) sb.append(", ");
            sb.append(keys.get(i)).append(": ").append(values.get(i));
        }
        sb.append("}");
        return sb.toString();
    }

    public String toAssembly() {
        StringBuilder sb = new StringBuilder();
        sb.append("NewObj\n");
        sb.append("Local 0\n");
        sb.append("DclVar this\n");
        sb.append("Copy\n");
        sb.append("SetVar this\n");
        for (int i = 0; i < keys.size(); i++) {
            sb.append(values.get(i).toAssembly());
            sb.append("SetObj ").append(keys.get(i)).append("\n");
        }
        sb.append("Global 0\n");
        return sb.toString();
    }
}
