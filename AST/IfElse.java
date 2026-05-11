package AST;

import java.util.ArrayList;
import java.util.List;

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
             + ExpressionA.castToBool()
             + "ConJmp " + lElse + "\n"
             + thenBranch.toAssembly()
             + "Jump " + lEnd + "\n"
             + lElse + ":\n"
             + elseBranch.toAssembly()
             + lEnd + ":\n";
    }

    public List<String> collectLetsForScope() {
        List<String> all = new ArrayList<>();
        all.addAll(thenBranch.collectLetsForScope());
        all.addAll(elseBranch.collectLetsForScope());
        return all;
    }
}
