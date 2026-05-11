package AST;

import java.util.List;

public class While extends CommandA {
    public ExpressionA condition;
    public CommandA body;
    public While(ExpressionA condition, CommandA body) {
        this.condition = condition;
        this.body = body;
    }

    private static int counter = 0;

    public String toAssembly() {
        int id = counter++;
        String lWhile = "L_while_"    + id;
        String lEnd   = "L_endwhile_" + id;
        return lWhile + ":\n"
             + condition.toAssembly()
             + ExpressionA.castToBool()
             + "ConJmp " + lEnd + "\n"
             + body.toAssembly()
             + "Jump " + lWhile + "\n"
             + lEnd + ":\n";
    }

    public String toString() {
        return "while (" + condition + ") " + body;
    }

    public List<String> collectLetsForScope() {
        return body.collectLetsForScope();
    }
}
