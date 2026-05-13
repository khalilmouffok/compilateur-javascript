package AST;

public class MemberSet extends CommandA {
    public ExpressionA target;
    public String member;
    public ExpressionA value;

    public MemberSet(ExpressionA target, String member, ExpressionA value) {
        this.target = target;
        this.member = member;
        this.value = value;
    }

    public String toString() {
        return target.toString() + "." + member + " = " + value.toString();
    }

    public String toAssembly() {
        return target.toAssembly()
             + value.toAssembly()
             + "SetObj " + member + "\n"
             + "Drop\n";
    }
}
