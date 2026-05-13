package AST;

import java.util.List;

public class ClassDecl extends CommandA {
    public String name;
    public ExpressionA parent;
    public List<String> fields;
    public List<String> methodNames;
    public List<FunExpr> methods;

    public ClassDecl(String name, ExpressionA parent, List<String> fields,
                     List<String> methodNames, List<FunExpr> methods) {
        this.name = name;
        this.parent = parent;
        this.fields = fields;
        this.methodNames = methodNames;
        this.methods = methods;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("class ");
        sb.append(name);
        if (parent != null) sb.append(" extends ").append(parent);
        sb.append(" { ");
        for (String f : fields) sb.append(f).append("; ");
        for (int i = 0; i < methodNames.size(); i++) {
            sb.append(methodNames.get(i)).append(methods.get(i)).append(" ");
        }
        sb.append("}");
        return sb.toString();
    }

    public String toAssembly() {
        StringBuilder sb = new StringBuilder();
        sb.append("NewObj\n");
        if (parent != null) {
            sb.append(parent.toAssembly());
            sb.append("GetObj prototype\n");
        } else {
            sb.append("Null\n");
        }
        sb.append("FrmPrt\n");
        for (int i = 0; i < methodNames.size(); i++) {
            sb.append(methods.get(i).toAssembly());
            sb.append("SetObj ").append(methodNames.get(i)).append("\n");
        }
        sb.append("SetObj prototype\n");
        sb.append("SetVar ").append(name).append("\n");
        return sb.toString();
    }
}
