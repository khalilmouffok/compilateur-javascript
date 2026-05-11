package AST;

abstract class ExpressionA_Binaire extends ExpressionA {
  ExpressionA gauche;
  ExpressionA droite;

  ExpressionA_Binaire(ExpressionA gauche, ExpressionA droite) {
    this.gauche = gauche;
    this.droite = droite;
  }

  abstract String symbole();
  abstract String instruction();

  public String toString() {
    return String.format("%1$s(%2$s,%3$s)", symbole(), gauche.toString(), droite.toString());
  }

  public boolean isConstant() {
    return gauche.isConstant() && droite.isConstant();
  }

  protected String foldedAssembly() {
    return "CsteNb " + evalNum() + "\n";
  }

  public String toAssembly() {
    if (isConstant()) return foldedAssembly();
    return gauche.toAssembly() + castToNumIfBool()
         + droite.toAssembly() + castToNumIfBool()
         + instruction() + "\n";
  }
}
