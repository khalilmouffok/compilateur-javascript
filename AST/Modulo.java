package AST;

public class Modulo extends ExpressionA_Binaire {
    public Modulo(ExpressionA gauche, ExpressionA droite) { super(gauche, droite); }
    public String symbole() { return "mod"; }
    public String instruction() { return "ModuNb"; }
    public double evalNum() { return gauche.evalAsNum() % droite.evalAsNum(); }
}
