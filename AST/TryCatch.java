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

    private static int counter = 0;

    public String toAssembly() {
        int id = counter++;
        String lCatch = "L_catch_"  + id;
        String lEnd   = "L_endtry_" + id;
        return "Catch " + lCatch + "\n"
             + "Local 0\n"
             + tryBody.toAssembly()
             + "Global 0\n"
             + "Drop\n"
             + "Jump " + lEnd + "\n"
             + lCatch + ":\n"
             + "Local 0\n"
             + "DclVar " + errIdent + "\n"
             + "SetVar " + errIdent + "\n"
             + catchBody.toAssembly()
             + "Global 0\n"
             + lEnd + ":\n";
    }
}
