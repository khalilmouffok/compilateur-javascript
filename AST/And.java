package AST;

public class And extends ExpressionA {
    public ExpressionA gauche;
    public ExpressionA droite;

    public And(ExpressionA gauche, ExpressionA droite) {
        this.gauche = gauche;
        this.droite = droite;
    }

    public String toString() {
        return "(" + gauche.toString() + " && " + droite.toString() + ")";
    }
}
