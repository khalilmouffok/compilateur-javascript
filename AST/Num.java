package AST;

public class Num extends ExpressionA {
  public double num;

  public Num(double num) {
    this.num = num;
  }

  public String toString() {
    return Double.toString(num);
  }

  public String toAssembly() {
    return "CsteNb " + num + "\n";
  }

  public boolean isConstant() { return true; }
  public double evalNum() { return num; }
}
