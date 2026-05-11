package AST;

public class LessEq extends ExpressionA_Binaire {
    public LessEq(ExpressionA gauche, ExpressionA droite) { super(gauche, droite); }
    public String symbole() { return "infEq"; }
    public String instruction() { return "LoEqNb"; }
    public boolean evalBool() { return gauche.evalAsNum() <= droite.evalAsNum(); }
    protected String foldedAssembly() { return "CsteBo " + (evalBool() ? "True" : "False") + "\n"; }
}
