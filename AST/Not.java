package AST;

public class Not extends ExpressionA {
    public ExpressionA arg;

    public Not(ExpressionA arg) {
        this.arg = arg;
    }

    public String toString() {
        return String.format("not(%1$s)", arg.toString());
    }

    public String toAssembly() {
        if (isConstant()) return "CsteBo " + (evalBool() ? "True" : "False") + "\n";
        return arg.toAssembly() + castToBoolIfNumber() + "Not\n";
    }

    public boolean isConstant() { return arg.isConstant(); }
    public boolean evalBool() { return !arg.evalAsBool(); }
}
