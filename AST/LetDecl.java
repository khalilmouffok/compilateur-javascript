package AST;

public class LetDecl extends CommandA {
    public String name;

    public LetDecl(String name) {
        this.name = name;
    }

    public String toString() {
        return "let " + name + ";";
    }
}
