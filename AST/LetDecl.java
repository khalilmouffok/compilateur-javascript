package AST;

import java.util.Collections;
import java.util.List;

public class LetDecl extends CommandA {
    public String name;

    public LetDecl(String name) {
        this.name = name;
    }

    public String toString() {
        return "let " + name + ";";
    }

    public String toAssembly() {
        return "";
    }

    public List<String> collectLetsForScope() {
        return Collections.singletonList(name);
    }
}
