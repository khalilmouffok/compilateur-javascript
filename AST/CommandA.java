package AST;

import java.util.Collections;
import java.util.List;

public abstract class CommandA extends AST {

    public abstract String toAssembly();

    public List<String> collectLetsForScope() {
        return Collections.emptyList();
    }
}
