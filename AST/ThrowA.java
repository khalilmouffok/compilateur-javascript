package AST;

public class ThrowA extends CommandA {
    public ExpressionA expr;

    public ThrowA(ExpressionA expr) {
        this.expr = expr;
    }

    public String toString() {
        return "throw " + expr.toString() + ";";
    }

    public String toAssembly() {
        return expr.toAssembly() + "Throw\n";
    }
}
