package AST;

public class GreaterThan extends ExpressionA_Binaire {
    public GreaterThan(ExpressionA gauche, ExpressionA droite) { super(gauche, droite); }
    public String symbole() { return "sup"; }
    public String instruction() { return "GrStNb"; }
    public boolean evalBool() { return gauche.evalAsNum() > droite.evalAsNum(); }
    protected String foldedAssembly() { return "CsteBo " + (evalBool() ? "True" : "False") + "\n"; }
}
