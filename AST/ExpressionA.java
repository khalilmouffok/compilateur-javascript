package AST;

public abstract class ExpressionA extends AST {

    public abstract String toAssembly();

    public boolean isConstant() { return false; }
    public double evalNum() { throw new UnsupportedOperationException(); }
    public boolean evalBool() { throw new UnsupportedOperationException(); }

    public boolean evalAsBool() {
        try { return evalBool(); }
        catch (UnsupportedOperationException e) {
            double n = evalNum();
            return n != 0.0 && !Double.isNaN(n);
        }
    }

    private static int castCounter = 0;

    public static String castToBoolIfNumber() {
        int id = castCounter++;
        String lCast = "L_cast_num2bool_" + id;
        String lSkip = "L_skip_cast_" + id;
        return "TypeOf\n"
             + "Case\n"
             + "Jump " + lSkip + "\n"
             + "Jump " + lCast + "\n"
             + "Jump " + lSkip + "\n"
             + "Jump " + lSkip + "\n"
             + "Jump " + lSkip + "\n"
             + "Jump " + lSkip + "\n"
             + lCast + ":\n"
             + "NbToBe\n"
             + lSkip + ":\n";
    }
}
