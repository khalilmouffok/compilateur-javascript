package AST;

public class SetVar extends CommandA {
    public String name;
    public ExpressionA expr;

    public SetVar(String name, ExpressionA expr) {
        this.name = name;
        this.expr = expr;
    }

    public String toString() {
        return name + " = " + expr.toString();
    }
}
