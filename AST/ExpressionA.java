package AST;

public abstract class ExpressionA extends AST {

    public abstract String toAssembly();

    public boolean isConstant() { return false; }
    public double evalNum() { throw new UnsupportedOperationException(); }
    public boolean evalBool() { throw new UnsupportedOperationException(); }
}
