package AST;

public class Block extends CommandA {
    public Programme inner;

    public Block(Programme inner) {
        this.inner = inner;
    }

    public String toString() {
        return "{ " + inner.toString() + "}";
    }

    public String toAssembly() {
        return "Local 0\n" + inner.toAssembly() + "Global 0\n";
    }
}
