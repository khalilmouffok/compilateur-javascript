package AST;

import java.util.List;

public class Programme extends CommandA {
    public List<CommandA> commandes;

    public Programme(List<CommandA> commandes) {
        this.commandes = commandes;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (CommandA c : commandes) {
            sb.append(c.toString()).append("\n");
        }
        return sb.toString();
    }

    public String toAssembly() {
        StringBuilder sb = new StringBuilder();
        for (CommandA c : commandes) {
            sb.append(c.toAssembly());
            sb.append("Drop\n");
        }
        return sb.toString();
    }
}
