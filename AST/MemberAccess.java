package AST;

public class MemberAccess extends ExpressionA {
    public ExpressionA target;
    public String member;

    public MemberAccess(ExpressionA target, String member) {
        this.target = target;
        this.member = member;
    }

    public String toString() {
        return target.toString() + "." + member;
    }

    public String toAssembly() {
        return target.toAssembly() + "GetObj " + member + "\n";
    }
}
