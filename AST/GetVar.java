package AST;

public class GetVar extends ExpressionA {
    public String name;

    public GetVar(String name) {
        this.name = name;
    }

    public String toString() {
        return name;
    }

    public String toAssembly() {
        return "GetVar " + name + "\n";
    }
}
