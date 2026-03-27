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

    private static int counter = 0;

    public String toAssembly() {
        int id = counter++;
        String lFalse = "L_and_false_" + id;
        String lEnd   = "L_and_end_"   + id;
        return gauche.toAssembly()
             + "ConJmp " + lFalse + "\n"
             + droite.toAssembly()
             + "Jump " + lEnd + "\n"
             + lFalse + ":\n"
             + "CsteBo False\n"
             + lEnd + ":\n";
    }
}
