package AST;

public class GreaterThan extends ExpressionA_Binaire {
    public GreaterThan(ExpressionA gauche, ExpressionA droite) { super(gauche, droite); }
    public String symbole() { return "sup"; }
    public String instruction() { return "GrStNb"; }
}
