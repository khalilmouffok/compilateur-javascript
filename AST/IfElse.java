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

    private static int counter = 0;

    public String toAssembly() {
        int id = counter++;
        String lElse = "L_else_"  + id;
        String lEnd  = "L_endif_" + id;
        return condition.toAssembly()
             + ExpressionA.castToBoolIfNumber()
             + "ConJmp " + lElse + "\n"
             + thenBranch.toAssembly()
             + "Jump " + lEnd + "\n"
             + lElse + ":\n"
             + elseBranch.toAssembly()
             + lEnd + ":\n";
    }
}
