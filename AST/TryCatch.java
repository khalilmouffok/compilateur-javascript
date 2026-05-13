package AST;

public class TryCatch extends CommandA {
    public Programme tryBody;
    public String errIdent;
    public Programme catchBody;

    public TryCatch(Programme tryBody, String errIdent, Programme catchBody) {
        this.tryBody = tryBody;
        this.errIdent = errIdent;
        this.catchBody = catchBody;
    }

    public String toString() {
        return "try { " + tryBody.toString() + "} catch (" + errIdent + ") { " + catchBody.toString() + "}";
    }
}
