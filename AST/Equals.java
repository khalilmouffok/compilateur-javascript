package AST;

public class Equals extends ExpressionA_Binaire {
    public Equals(ExpressionA gauche, ExpressionA droite) { super(gauche, droite); }
    public String symbole() { return "egal"; }
    public String instruction() { return "Equals"; }
    public boolean evalBool() { return gauche.evalAsNum() == droite.evalAsNum(); }
    protected String foldedAssembly() { return "CsteBo " + (evalBool() ? "True" : "False") + "\n"; }
}
