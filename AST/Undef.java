package AST;

public class Undef extends ExpressionA {

    public Undef() {}

    public String toString() {
        return "undefined";
    }

    public String toAssembly() {
        return "CsteUn\n";
    }

    public boolean isConstant() { return true; }
    public boolean evalAsBool() { return false; }
    public double evalAsNum() { return Double.NaN; }
}
