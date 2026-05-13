package AST;

public class NullObj extends ExpressionA {

    public NullObj() {}

    public String toString() {
        return "Null";
    }

    public String toAssembly() {
        return "Null\n";
    }

    public boolean isConstant() { return true; }
    public boolean evalAsBool() { return false; }
    public double evalAsNum() { return 0.0; }
}
