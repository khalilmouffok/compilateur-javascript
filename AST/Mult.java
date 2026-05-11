package AST;

public class Mult extends ExpressionA_Binaire {

public Mult(ExpressionA gauche,ExpressionA droite) {super(gauche, droite);}

public String symbole() { return "fois"; }
public String instruction() { return "MultNb"; }
public double evalNum() { return gauche.evalAsNum() * droite.evalAsNum(); }
}
