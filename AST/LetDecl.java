package AST;

public class LetDecl extends CommandA {
    public String name;

    public LetDecl(String name) {
        this.name = name;
    }

    public String toString() {
        return "let " + name + ";";
    }

    public String toAssembly() {
        return "DclVar " + name + "\n";
    }
}
