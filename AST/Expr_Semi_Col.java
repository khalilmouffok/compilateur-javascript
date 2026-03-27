package AST;

public class Expr_Semi_Col extends CommandA {

  public ExpressionA expr;

  public Expr_Semi_Col(ExpressionA expr) {
    this.expr = expr;
  }

  public String toString() {
    return String.format("expr_semi_col(%1$s)", expr.toString());
  }

  public String toAssembly() {
    return expr.toAssembly() + "Drop\n";
  }
}
