package AST;

public class Neg extends ExpressionA {

  public ExpressionA arg;

  public Neg(ExpressionA arg) {
    this.arg = arg;
  }

  public String toString() {
    return String.format("neg(%1$s)", arg.toString());
  }

  public String toAssembly() {
    if (isConstant()) return "CsteNb " + evalNum() + "\n";
    return arg.toAssembly() + castToNumIfBool() + "NegaNb\n";
  }

  public boolean isConstant() { return arg.isConstant(); }
  public double evalNum() { return -arg.evalAsNum(); }
}
