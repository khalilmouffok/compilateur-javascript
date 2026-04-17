package AST;

public class While extends CommandA {
    public ExpressionA condition;
    public CommandA body;
    public While(ExpressionA condition, CommandA body) {
        this.condition = condition;
        this.body = body;
    }

    public String toString() {
        return "while (" + condition + ") " + body;
    }
}
