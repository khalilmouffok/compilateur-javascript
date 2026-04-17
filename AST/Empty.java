package AST;

public class Empty extends CommandA {
    public Empty() {}

    public String toAssembly() {
        return "";
    }

    public String toString() {
        return ";";
    }
}
