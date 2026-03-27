package AST;

public class IfElse extends CommandA {
    public ExpressionA condition;
    public CommandA thenBranch;
    public CommandA elseBranch;

    public IfElse(ExpressionA condition, CommandA thenBranch, CommandA elseBranch) {
        this.condition = condition;
        this.thenBranch = thenBranch;
        this.elseBranch = elseBranch;
    }

    public String toString() {
        return "if (" + condition.toString() + ") "
             + thenBranch.toString() + " else "
             + elseBranch.toString();
    }
}
