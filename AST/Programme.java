package AST;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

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
        List<String> lets = new ArrayList<>();
        for (CommandA c : commandes) {
            lets.addAll(c.collectLetsForScope());
        }
        Set<String> seen = new HashSet<>();
        for (String n : lets) {
            if (!seen.add(n)) {
                throw new RuntimeException("Duplicate let declaration for '" + n + "' in same scope");
            }
        }
        StringBuilder sb = new StringBuilder();
        for (String n : lets) {
            sb.append("DclVar ").append(n).append("\n");
        }
        for (CommandA c : commandes) {
            sb.append(c.toAssembly());
        }
        return sb.toString();
    }
}
