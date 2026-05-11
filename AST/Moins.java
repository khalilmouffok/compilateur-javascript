package AST;

public class Moins extends ExpressionA_Binaire {

public Moins(ExpressionA gauche,ExpressionA droite) {super(gauche, droite);}

public String symbole() { return "moins"; }
public String instruction() { return "SubiNb"; }
public double evalNum() { return gauche.evalAsNum() - droite.evalAsNum(); }
}
