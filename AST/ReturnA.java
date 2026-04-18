package AST;

public class ReturnA extends CommandA {
    public ExpressionA expr;

    public ReturnA(ExpressionA expr) {
        this.expr = expr;
    }

    public String toString() {
        return "return " + expr + ";";
    }
}
