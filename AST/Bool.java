package AST;

public class Bool extends ExpressionA {
    public boolean value;

    public Bool(boolean value) {
        this.value = value;
    }

    public String toString() {
        return value ? "True" : "False";
    }

    public String toAssembly() {
        return "CsteBo " + (value ? "True" : "False") + "\n";
    }

    public boolean isConstant() { return true; }
    public boolean evalBool() { return value; }
}
