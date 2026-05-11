package AST;

public class Plus extends ExpressionA_Binaire {

public Plus(ExpressionA gauche,ExpressionA droite) {super(gauche, droite);}
    
public String symbole() { return "plus"; }
public String instruction() { return "AddiNb"; }
public double evalNum() { return gauche.evalAsNum() + droite.evalAsNum(); }
}
