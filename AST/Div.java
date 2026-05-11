package AST;

public class Div extends ExpressionA_Binaire {

public Div(ExpressionA gauche, ExpressionA droite) { super(gauche, droite); }

public String symbole() { return "div"; }
public String instruction() { return "DiviNb"; }
public double evalNum() { return gauche.evalAsNum() / droite.evalAsNum(); }
}
